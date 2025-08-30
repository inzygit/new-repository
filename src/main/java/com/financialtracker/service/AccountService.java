package com.financialtracker.service;

import java.util.List;

import com.financialtracker.dto.AccountDTO;
import com.financialtracker.model.Accounts;



public interface AccountService {
	
	public Accounts saveAccounts(AccountDTO accountDTO);
	public List<Accounts> getAllAccounts();

}
