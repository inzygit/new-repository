package com.financialtracker.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.financialtracker.dto.ForgotpasswordDTO;
import com.financialtracker.dto.SigninDTO;
import com.financialtracker.dto.UsersDTO;
import com.financialtracker.model.Users;
import com.financialtracker.service.UsersServices;
import com.financialtracker.util.ResponseUtil;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/auth")
public class AuthController {

//	@Autowired
//	private AuthService authService;

	@Autowired
	private UsersServices usersServices;

	@PostMapping("/signin")
	public Map<String, Object> signin(@RequestBody SigninDTO signinDTO) { // request-> it take body content
		System.out.println(signinDTO.toString());
		try {
			usersServices.signinUser(signinDTO);
			return ResponseUtil.frameResponse("Login Successfully", HttpStatus.OK);
		} catch (RuntimeException e) {
			return ResponseUtil.frameResponse("Invalid email or password", HttpStatus.UNAUTHORIZED);
		}
	}

	@PostMapping("/forgot-password")
	public Map<String, Object> forgotPassword(@RequestBody ForgotpasswordDTO forgetpasswordDTO) {
		String result = usersServices.resetPassword(forgetpasswordDTO);

		HttpStatus status = result.equals("Password updated successfully") ? HttpStatus.OK : HttpStatus.BAD_REQUEST;
		return ResponseUtil.frameResponse(result, status);
	}

}
