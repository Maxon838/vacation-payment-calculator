package org.example.controllers;

import lombok.RequiredArgsConstructor;
import org.example.DTO.VacationPaymentRequest;
import org.example.DTO.response.VacationPaymentResponse;
import org.example.services.CalculatingService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ApiController {

    private final CalculatingService service;
    private static final Logger log = LoggerFactory.getLogger(ApiController.class);

    @GetMapping("/calculate")
    public VacationPaymentResponse calculate(@RequestParam String averageSalary,
                                             @RequestParam String startDate,
                                             @RequestParam String endDate) {

        log.debug("Получены данные: {}, {}, {}", averageSalary, startDate, endDate);

        return service.getPaymentResponse(new VacationPaymentRequest(averageSalary, startDate, endDate));
    }

}
