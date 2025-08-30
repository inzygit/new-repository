package com.financialtracker.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.financialtracker.dto.AccountDTO;
import com.financialtracker.model.Accounts;
import com.financialtracker.repository.AccountRepository;

@Service
public class AccountServiceImpl implements AccountService {

	@Autowired
	public AccountRepository accountRepository;

	@Override
	public Accounts saveAccounts(AccountDTO accountDTO) {
		Accounts accounts = new Accounts();
		accounts.setUserName(accountDTO.getUserName());
		accounts.setAccountName(accountDTO.getAccountName());
		accounts.setId(accountDTO.getId());
		accounts.setBasicAmount(accountDTO.getBasicAmount());
		accounts.setStatus(accountDTO.getStatus());
		accounts.setAccountType(accountDTO.getAccountType());
		try {
			return accountRepository.save(accounts);
		} catch (Exception e) {
			System.err.println(e.getMessage());
			return null;
		}
	}

	@Override
	public List<Accounts> getAllAccounts() {
		return accountRepository.findAll();
	}

}
