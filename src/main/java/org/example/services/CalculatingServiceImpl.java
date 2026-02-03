package org.example.services;

import org.example.DTO.VacationPaymentRequest;
import org.example.DTO.response.VacationPaymentResponse;
import org.example.exceptions.BadRequestException;
import org.springframework.stereotype.Service;

import java.text.DecimalFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;
import java.util.Set;

@Service
public class CalculatingServiceImpl implements CalculatingService {

    private static final String[] formats = {"dd.MM.yyyy", "yyyy-MM-dd", "dd/MM/yyyy", "dd-MM-yyyy"};
    private static final Set<LocalDate> holidays2026Set = Set.of(LocalDate.of(2026, 1, 1),
            LocalDate.of(2026, 1, 2), LocalDate.of(2026, 1, 3),
            LocalDate.of(2026, 1, 4), LocalDate.of(2026, 1, 5),
            LocalDate.of(2026, 1, 6), LocalDate.of(2026, 1, 7),
            LocalDate.of(2026, 1, 8), LocalDate.of(2026,1,9),
            LocalDate.of(2026,1,10), LocalDate.of(2026,1,11),
            LocalDate.of(2026,2,21), LocalDate.of(2026,2,22),
            LocalDate.of(2026,2,23), LocalDate.of(2026,3,7),
            LocalDate.of(2026,3,8), LocalDate.of(2026,3,9),
            LocalDate.of(2026,5,1), LocalDate.of(2026,5,2),
            LocalDate.of(2026,5,3), LocalDate.of(2026,5,9),
            LocalDate.of(2026,5,10), LocalDate.of(2026,5,11),
            LocalDate.of(2026,6,12), LocalDate.of(2026,5,13),
            LocalDate.of(2026,6,14), LocalDate.of(2026,11,4),
            LocalDate.of(2026,12,31));

    @Override
    public VacationPaymentResponse getPaymentResponse(VacationPaymentRequest request) {
        return new VacationPaymentResponse(true, validateRequest(request), null);
    }

    private String validateRequest(VacationPaymentRequest request) {
        String averageSalaryNormalized = request.getAverageSalary().replace(" ", "");
        if (averageSalaryNormalized.isEmpty())
            throw new BadRequestException("Значение зарплаты не может быть пустым!");
        else if (!averageSalaryNormalized.matches("^\\d+([.,]\\d+)?$"))
            throw new BadRequestException("Значение зарплаты может быть только неотрицательным числом!");
        else if (request.getStartDate().isBlank() || request.getEndDate().isBlank())
            throw new BadRequestException("Должны быть указаны обе даты");
        LocalDate start = parseDate(request.getStartDate());
        LocalDate end = parseDate(request.getEndDate());
        if (end.isBefore(start))
            throw new BadRequestException("Дата окончания не может быть ранее даты начала отпуска!");

        return calculatePayment(averageSalaryNormalized, start, end);
    }

    private LocalDate parseDate(String date) {
        for (String format : formats) {
            try {
                return LocalDate.parse(date, DateTimeFormatter.ofPattern(format));
            } catch (DateTimeParseException ex) {
                ex.getMessage();
            }
        }
        throw new BadRequestException("Неверный формат даты");
    }

    private String calculatePayment(String averageSalary, LocalDate start, LocalDate end) {
        String averageSalaryNormalized = averageSalary.replace(',', '.');
        long daysAmount = 0;
        for (LocalDate date = start; !date.isAfter(end); date = date.plusDays(1)) {
            if (!isHoliday(date)) daysAmount++;
        }
        DecimalFormat decimalFormat = new DecimalFormat( "0.00" );

        return decimalFormat.format((Float.valueOf(averageSalaryNormalized)/29.3f)*Long.valueOf(daysAmount));
    }

    private boolean isHoliday(LocalDate date) {
        if (date.getYear() == 2026) return holidays2026Set.contains(date);

        return false;
    }

}
