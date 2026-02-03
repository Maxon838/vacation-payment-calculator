package org.example.DTO.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class VacationPaymentResponse {

    private boolean result;
    private String vacationPayment;
    private String error;

    public VacationPaymentResponse(boolean result, String error) {
        this.result = result;
        this.error = error;
    }

}
