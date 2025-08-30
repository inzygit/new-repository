package com.financialtracker.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.financialtracker.dto.AccountDTO;
import com.financialtracker.model.Accounts;
import com.financialtracker.service.AccountService;
import com.financialtracker.util.ResponseUtil;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/account")
public class AccountController {
	@Autowired
	private AccountService accountService;
	
	@PostMapping("/save")
	public Map<String, Object> saveAccount(@RequestBody AccountDTO accountDTO) {
		Accounts accounts = accountService.saveAccounts(accountDTO);
		if(accounts != null) {
			return ResponseUtil.frameResponse("Account added successfully", HttpStatus.OK);
		}
		return ResponseUtil.frameResponse(" Fail", HttpStatus.BAD_REQUEST);
	
	} 
	
	@GetMapping("/get")
	public Map<String, Object> getAccounts(){
		return ResponseUtil.frameResponse("Accounts Retrived Successfully", HttpStatus.OK,accountService.getAllAccounts());
	}
	

}
