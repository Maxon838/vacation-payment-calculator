package org.example.services;

import org.example.DTO.VacationPaymentRequest;
import org.example.DTO.response.VacationPaymentResponse;

public interface CalculatingService {
    VacationPaymentResponse getPaymentResponse(VacationPaymentRequest request);
}
