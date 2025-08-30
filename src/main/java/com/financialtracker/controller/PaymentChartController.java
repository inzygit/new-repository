package com.financialtracker.controller;

import org.springframework.web.bind.annotation.*;

import com.financialtracker.dto.PaymentChartDTO;
import com.financialtracker.service.PaymentChartService;

import java.util.List;

@RestController
@RequestMapping("/api/payment-chart")
public class PaymentChartController {
	private final PaymentChartService chartService;

    public PaymentChartController(PaymentChartService chartService) {
        this.chartService = chartService;
    }

    @GetMapping("/monthly")
    public List<PaymentChartDTO> getMonthlyChart() {
        return chartService.getMonthlyChart();
    }

    @GetMapping("/weekly")
    public List<PaymentChartDTO> getWeeklyChart() {
        return chartService.getWeeklyChart();
    }


}
