package com.financialtracker.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Accounts {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;

	@Column(name="account_name", unique = true,nullable = false)
	private String accountName;
	private String userName;
	private int basicAmount;
	private String status;
	private String accountType;


	public Accounts() {
		super();
		// TODO Auto-generated constructor stub
	}


	private Accounts(long id, String accountName, String userName, int basicAmount, String status, String accountType) {
		super();
		this.id = id;
		this.accountName = accountName;
		this.userName = userName;
		this.basicAmount = basicAmount;
		this.status = status;
		this.accountType = accountType;
	}


	public long getId() {
		return id;
	}


	public void setId(long id) {
		this.id = id;
	}


	public String getAccountName() {
		return accountName;
	}


	public void setAccountName(String accountName) {
		this.accountName = accountName;
	}


	public String getUserName() {
		return userName;
	}


	public void setUserName(String userName) {
		this.userName = userName;
	}


	public int getBasicAmount() {
		return basicAmount;
	}


	public void setBasicAmount(int basicAmount) {
		this.basicAmount = basicAmount;
	}


	public String getStatus() {
		return status;
	}


	public void setStatus(String status) {
		this.status = status;
	}


	public String getAccountType() {
		return accountType;
	}


	public void setAccountType(String accountType) {
		this.accountType = accountType;
	}


	@Override
	public String toString() {
		return "Accounts [id=" + id + ", accountName=" + accountName + ", userName=" + userName + ", basicAmount="
				+ basicAmount + ", status=" + status + ", accountType=" + accountType + "]";
	}


}