package com.financialtracker.dto;

public class ForgotpasswordDTO {
	private String name;
	private String newPassword;
	private String confirmPassword;
	
	private ForgotpasswordDTO() {
		super();
		// TODO Auto-generated constructor stub
	}

	private ForgotpasswordDTO(String name, String newPassword, String confirmPassword) {
		super();
		this.name = name;
		this.newPassword = newPassword;
		this.confirmPassword = confirmPassword;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getNewPassword() {
		return newPassword;
	}

	public void setNewPassword(String newPassword) {
		this.newPassword = newPassword;
	}

	public String getConfirmPassword() {
		return confirmPassword;
	}

	public void setConfirmPassword(String confirmPassword) {
		this.confirmPassword = confirmPassword;
	}

	@Override
	public String toString() {
		return "FrogotpasswordDTO [userName=" + name + ", newPassword=" + newPassword + ", confirmPassword="
				+ confirmPassword + "]";
	}
	
	

}
