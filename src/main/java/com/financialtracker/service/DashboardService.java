package com.financialtracker.service;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.financialtracker.dto.DashboardDTO;
import com.financialtracker.repository.AccountRepository;
import com.financialtracker.repository.PaymentRepository;

@Service
public class DashboardService {

    @Autowired
    private AccountRepository accountRepository;
    @Autowired
    private PaymentRepository paymentRepository;

    public DashboardDTO getDashboardData() {
        Long total = accountRepository.getTotalAccounts();
        Long active = accountRepository.getActiveAccounts();
        Long deactive = accountRepository.getDeactiveAccounts();
        Long transactionCount = paymentRepository.getTotalTranscation();
        Long totalcredit = paymentRepository.getTotalCredit();
        Long totaldebit = paymentRepository.getTotalDebit();

        return new DashboardDTO(total, active, deactive,transactionCount,totalcredit, totaldebit);
    }
}
