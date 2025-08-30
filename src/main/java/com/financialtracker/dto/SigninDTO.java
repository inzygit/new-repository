package com.financialtracker.dto;

public class SigninDTO {
	private String name;
	private String password;
	public SigninDTO() {
		super();
		// TODO Auto-generated constructor stub
	}
	public SigninDTO(String name, String password) {
		super();
		this.name = name;
		this.password = password;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	@Override
	public String toString() {
		return "SigninDTO [userName=" + name + ", password=" + password + "]";
	}
	
	

}
