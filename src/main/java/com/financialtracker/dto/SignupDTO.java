package com.financialtracker.dto;

public class SignupDTO {
	private String userName;
	private String mobileNO;
	private String password;

	
	
	public SignupDTO(String userName, String mobileNO, String password) {
		
		this.userName = userName;
		this.mobileNO = mobileNO;
		this.password = password;
	}
	public String getUserName() {
		return userName;
	}

	public String getMobileNO() {
		return mobileNO;
	}

	public String getPassword() {
		return password;
	}

	@Override
	public String toString() {
		return "SignupDTO [userName=" + userName + ", mobileNO=" + mobileNO + ", password=" + password + "]";
	}
	
	

}
