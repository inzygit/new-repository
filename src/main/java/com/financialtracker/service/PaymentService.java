package com.financialtracker.service;

import java.util.List;

import com.financialtracker.dto.PaymentDTO;
import com.financialtracker.model.Payment;

public interface PaymentService {
	
	public Payment savePayment(PaymentDTO paymentDTO);
	public List<Payment> getAllPayment();

}
