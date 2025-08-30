package com.financialtracker.dto;


import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;

public class PaymentDTO {
	private long id;
	
	private LocalDate date;
	@JsonFormat(pattern = "yyyy-MM-dd")

	private String type;
	private int amount;
	private String description;
	private PaymentDTO() {
		super();
		// TODO Auto-generated constructor stub
	}
	private PaymentDTO(long id, LocalDate date, String type, int amount, String description) {
		super();
		this.id = id;
		this.date = date;
		this.type = type;
		this.amount = amount;
		this.description = description;
	}
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public LocalDate getDate() {
		return date;
	}
	public void setDate(LocalDate date) {
		this.date = date;
	}
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public int getAmount() {
		return amount;
	}
	public void setAmount(int amount) {
		this.amount = amount;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	
}