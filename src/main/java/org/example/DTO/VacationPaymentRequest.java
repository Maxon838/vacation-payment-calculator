package org.example.DTO;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@AllArgsConstructor
@Getter
@Setter
@ToString
public class VacationPaymentRequest {

    private String averageSalary;
    private String startDate;
    private String endDate;

}
