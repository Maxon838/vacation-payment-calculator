package org.examples.services;

import org.example.DTO.VacationPaymentRequest;
import org.example.DTO.response.VacationPaymentResponse;
import org.example.exceptions.BadRequestException;
import org.example.services.CalculatingServiceImpl;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CalculatingServiceImplTest {

    private CalculatingServiceImpl calculatingService = new CalculatingServiceImpl();

    @Test
    @DisplayName("Test getPaymentResponse() - get correct payment when given valid VacationPaymentRequest")
    void getPaymentResponse_ValidRequest_ReturnsCorrectPayment() {
        VacationPaymentRequest request = new VacationPaymentRequest("50000","2026-01-15", "2026-02-05"); // 22 дня
        VacationPaymentResponse response = calculatingService.getPaymentResponse(request);

        assertNotNull(response);
        assertEquals("37542,66", response.getVacationPayment());
    }

    @Test
    @DisplayName("Test getPaymentResponse() - get correct payment when given averageSalary with floating DOT")
    void getPaymentResponse_AverageSalaryWithFloatingDot_ReturnsCorrectPayment() {
        VacationPaymentRequest request = new VacationPaymentRequest("115000.23","2026-01-15", "2026-02-05");
        VacationPaymentResponse response = calculatingService.getPaymentResponse(request);

        assertNotNull(response);
        assertEquals("86348,30", response.getVacationPayment());
    }

    @Test
    @DisplayName("Test getPaymentResponse() - get correct payment when given averageSalary with floating COMMA")
    void getPaymentResponse_AverageSalaryWithFloatingComma_ReturnsCorrectPayment() {
        VacationPaymentRequest request = new VacationPaymentRequest("115000,23","2026-01-15", "2026-02-05");
        VacationPaymentResponse response = calculatingService.getPaymentResponse(request);

        assertNotNull(response);
        assertEquals("86348,30", response.getVacationPayment());
    }

    @Test
    @DisplayName("Test getPaymentResponse() - get correct payment when given averageSalary with whitespace")
    void getPaymentResponse_AverageSalaryWithWhiteSpace_ReturnsCorrectPayment() {
        VacationPaymentRequest request = new VacationPaymentRequest("115 000,23","2026-01-15", "2026-02-05");
        VacationPaymentResponse response = calculatingService.getPaymentResponse(request);

        assertNotNull(response);
        assertEquals("86348,30", response.getVacationPayment());
    }

    @Test
    @DisplayName("Test getPaymentResponse() - get correct payment when given averageSalary == 0")
    void getPaymentResponse_AverageSalaryEqualsZero_ReturnsCorrectPayment() {
        VacationPaymentRequest request = new VacationPaymentRequest("0","2026-01-15", "2026-02-05");
        VacationPaymentResponse response = calculatingService.getPaymentResponse(request);

        assertNotNull(response);
        assertEquals("0,00", response.getVacationPayment());
    }

    @Test
    @DisplayName("Test getPaymentResponse() - get correct payment when given averageSalary with leading 0")
    void getPaymentResponse_AverageSalaryWithLeadingZero_ReturnsCorrectPayment() {
        VacationPaymentRequest request = new VacationPaymentRequest("050000","2026-01-15", "2026-02-05");
        VacationPaymentResponse response = calculatingService.getPaymentResponse(request);

        assertNotNull(response);
        assertEquals("37542,66", response.getVacationPayment());
    }

    @Test
    @DisplayName("Test getPaymentResponse() - get correct payment when startDate == endDate")
    void getPaymentResponse_SameStartAndEndDate_OneDay() {
        VacationPaymentRequest request = new VacationPaymentRequest("50000","2026-01-15", "2026-01-15");
        VacationPaymentResponse response = calculatingService.getPaymentResponse(request);

        assertEquals("1706,48", response.getVacationPayment());
    }

    @Test
    @DisplayName("Test getPaymentResponse() - get correct payment when Dates format 'dd.MM.yyyy'")
    void getPaymentResponse_RussianDatesFormat_ReturnsCorrectPayment() {
        VacationPaymentRequest request = new VacationPaymentRequest("50000","15.01.2026", "25.01.2026");
        VacationPaymentResponse response = calculatingService.getPaymentResponse(request);

        assertEquals("18771,33", response.getVacationPayment());
    }

    @Test
    @DisplayName("Test getPaymentResponse() - get correct payment when Dates format 'dd/MM/yyyy'")
    void getPaymentResponse_RussianDatesFormatWithSlash_ReturnsCorrectPayment() {
        VacationPaymentRequest request = new VacationPaymentRequest("50000","15/01/2026", "25/01/2026");
        VacationPaymentResponse response = calculatingService.getPaymentResponse(request);

        assertEquals("18771,33", response.getVacationPayment());
    }

    @Test
    @DisplayName("Test getPaymentResponse() - get correct payment when Dates format 'dd-MM-yyyy'")
    void getPaymentResponse_RussianDatesFormatWithDash_ReturnsCorrectPayment() {
        VacationPaymentRequest request = new VacationPaymentRequest("50000","15-01-2026", "25-01-2026");
        VacationPaymentResponse response = calculatingService.getPaymentResponse(request);

        assertEquals("18771,33", response.getVacationPayment());
    }

    @Test
    @DisplayName("Test getPaymentResponse() - get correct payment when Dates with holidays")
    void getPaymentResponse_VacationWithHolidays_ReturnsCorrectPayment() {
        VacationPaymentRequest request = new VacationPaymentRequest("50000","06.03.2026", "10.03.2026");
        VacationPaymentResponse response = calculatingService.getPaymentResponse(request);

        assertEquals("3412,97", response.getVacationPayment());
    }

    @Test
    @DisplayName("Test getPaymentResponse() - throws an exception when given empty averageSalary")
    void getPaymentResponse_EmptyAverageSalary_ThrowsException() {
        VacationPaymentRequest request = new VacationPaymentRequest("","2026-01-15", "2026-02-05");
        BadRequestException exception = assertThrows(BadRequestException.class, () -> calculatingService.getPaymentResponse(request));

        assertEquals("Значение зарплаты не может быть пустым!", exception.getMessage());
    }

    @Test
    @DisplayName("Test getPaymentResponse() - throws an exception when given blank averageSalary")
    void getPaymentResponse_BlankAverageSalary_ThrowsException() {
        VacationPaymentRequest request = new VacationPaymentRequest(" ","2026-01-15", "2026-02-05");
        BadRequestException exception = assertThrows(BadRequestException.class, () -> calculatingService.getPaymentResponse(request));

        assertEquals("Значение зарплаты не может быть пустым!", exception.getMessage());
    }

    @Test
    @DisplayName("Test getPaymentResponse() - throws an exception when given averageSalary with letters")
    void getPaymentResponse_AverageSalaryWithLetters_ThrowsException() {
        VacationPaymentRequest request = new VacationPaymentRequest("fifty thousand","2026-01-15", "2026-02-05");
        BadRequestException exception = assertThrows(BadRequestException.class, () -> calculatingService.getPaymentResponse(request));

        assertEquals("Значение зарплаты может быть только неотрицательным числом!", exception.getMessage());
    }

    @Test
    @DisplayName("Test getPaymentResponse() - throws an exception when given averageSalary with minus")
    void getPaymentResponse_AverageSalaryWithMinus_ThrowsException() {
        VacationPaymentRequest request = new VacationPaymentRequest("-50000","2026-01-15", "2026-02-05");
        BadRequestException exception = assertThrows(BadRequestException.class, () -> calculatingService.getPaymentResponse(request));

        assertEquals("Значение зарплаты может быть только неотрицательным числом!", exception.getMessage());
    }

    @Test
    @DisplayName("Test getPaymentResponse() - throws an exception when given averageSalary with multiple DOTS")
    void getPaymentResponse_AverageSalaryWithMultipleDots_ThrowsException() {
        VacationPaymentRequest request = new VacationPaymentRequest("50.000.00","2026-01-15", "2026-02-05");
        BadRequestException exception = assertThrows(BadRequestException.class, () -> calculatingService.getPaymentResponse(request));
    }

    @Test
    @DisplayName("Test getPaymentResponse() - throws an exception when given an incorrect dates format")
    void getPaymentResponse_IncorrectDatesFormat_ThrowsException() {
        VacationPaymentRequest request = new VacationPaymentRequest("50000","2026:01:15", "2026-02-05");
        BadRequestException exception = assertThrows(BadRequestException.class, () -> calculatingService.getPaymentResponse(request));

        assertEquals("Неверный формат даты", exception.getMessage());
    }

    @Test
    @DisplayName("Test getPaymentResponse() - throws an exception when given empty date")
    void getPaymentResponse_EmptyDate_ThrowsException() {
        VacationPaymentRequest request = new VacationPaymentRequest("50000","", "2026-02-05");
        BadRequestException exception = assertThrows(BadRequestException.class, () -> calculatingService.getPaymentResponse(request));

        assertEquals("Должны быть указаны обе даты", exception.getMessage());
    }

    @Test
    @DisplayName("Test getPaymentResponse() - throws an exception when given blank date")
    void getPaymentResponse_BlankDate_ThrowsException() {
        VacationPaymentRequest request = new VacationPaymentRequest("50000"," ", "2026-02-05");
        BadRequestException exception = assertThrows(BadRequestException.class, () -> calculatingService.getPaymentResponse(request));

        assertEquals("Должны быть указаны обе даты", exception.getMessage());
    }

    @Test
    @DisplayName("Test getPaymentResponse() - throws an exception when given endDate is before startDate")
    void getPaymentResponse_EndDateIsBeforeStartDate_ThrowsException() {
        VacationPaymentRequest request = new VacationPaymentRequest("50000","2026-02-05", "2026-01-15");
        BadRequestException exception = assertThrows(BadRequestException.class, () -> calculatingService.getPaymentResponse(request));

        assertEquals("Дата окончания не может быть ранее даты начала отпуска!", exception.getMessage());
    }

}
