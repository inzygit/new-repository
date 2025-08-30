package com.financialtracker.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.financialtracker.dto.PaymentDTO;
import com.financialtracker.model.Payment;
import com.financialtracker.repository.PaymentRepository;

@Service
public class PaymentServiceImpl implements PaymentService {
	
	@Autowired
	public PaymentRepository paymentRepository;

	@Override
	public Payment savePayment(PaymentDTO paymentDTO) {
		Payment payment = new Payment();
		payment.setDate(paymentDTO.getDate());
		payment.setAmount(paymentDTO.getAmount());
		payment.setType(paymentDTO.getType());
		payment.setDescription(paymentDTO.getDescription());
		try {
			return paymentRepository.save(payment);
		} catch (Exception e) {
			System.err.println(e.getMessage());
			return null;
		}
	}

	@Override
	public List<Payment> getAllPayment() {
		return paymentRepository.findAll();
	}

}
