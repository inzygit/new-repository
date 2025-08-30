package com.financialtracker.service;

import java.util.List;

import com.financialtracker.dto.ForgotpasswordDTO;
import com.financialtracker.dto.SigninDTO;
import com.financialtracker.dto.UsersDTO;
import com.financialtracker.model.Users;

public interface UsersServices {
	public Users saveUser(UsersDTO usersDTO);
	
	public List<Users> getAllusers();
	
	public boolean deleteProduct(Long id);
	
	String resetPassword(ForgotpasswordDTO forgotDto);
	
	void signinUser(SigninDTO signinDTO);

}
