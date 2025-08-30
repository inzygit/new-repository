package com.financialtracker.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.financialtracker.dto.PaymentDTO;
import com.financialtracker.model.Payment;
import com.financialtracker.service.PaymentService;
import com.financialtracker.util.ResponseUtil;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/payment")
public class PaymentController {
	
	@Autowired
	private PaymentService paymentService;
	
	@PostMapping("/save")
	public Map<String, Object> savePayment(@RequestBody PaymentDTO paymentDTO) {
		Payment payment = paymentService.savePayment(paymentDTO);
		if(payment != null) {
			return ResponseUtil.frameResponse("Payment added successfully", HttpStatus.OK);
		}
		return ResponseUtil.frameResponse(" Fail", HttpStatus.BAD_REQUEST);
	}
	
	@GetMapping("/get")
	public Map<String, Object> getPayments(){
		return ResponseUtil.frameResponse("Payments Retrived Successfully", HttpStatus.OK,paymentService.getAllPayment());
	}

}
