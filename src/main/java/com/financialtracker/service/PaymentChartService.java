package com.financialtracker.service;

import org.springframework.stereotype.Service;

import com.financialtracker.dto.PaymentChartDTO;
import com.financialtracker.model.Payment;
import com.financialtracker.repository.PaymentRepository;

import java.time.Month;
import java.time.temporal.ChronoField;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class PaymentChartService {
	private final PaymentRepository paymentRepository;

    public PaymentChartService(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    public List<PaymentChartDTO> getMonthlyChart() {
        List<Payment> payments = paymentRepository.findAll();

        return payments.stream()
            .collect(Collectors.groupingBy(
                p -> p.getDate().getMonth(), // Jan, Feb, etc.
                Collectors.summingDouble(Payment::getAmount)
            ))
            .entrySet().stream()
            .map(e -> new PaymentChartDTO(e.getKey().name().substring(0, 3), e.getValue()))
            .sorted(Comparator.comparing(e -> Month.valueOf(e.getLabel().toUpperCase())))
            .collect(Collectors.toList());
    }

    public List<PaymentChartDTO> getWeeklyChart() {
        List<Payment> payments = paymentRepository.findAll();

        return payments.stream()
            .collect(Collectors.groupingBy(
                p -> "Week " + p.getDate().get(ChronoField.ALIGNED_WEEK_OF_MONTH),
                Collectors.summingDouble(Payment::getAmount)
            ))
            .entrySet().stream()
            .map(e -> new PaymentChartDTO(e.getKey(), e.getValue()))
            .sorted(Comparator.comparing(PaymentChartDTO::getLabel))
            .collect(Collectors.toList());
    }

}
