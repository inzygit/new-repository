package com.financialtracker.dto;

public class DashboardDTO {
	private Long totalAccounts;
	private Long activeAccounts;
	private Long deactiveAccounts;
	private Long totalTranscation;
	private Long totalCredit;
	private Long totalDebit;
	
	public DashboardDTO() {
		// TODO Auto-generated constructor stub
	}

	public DashboardDTO(Long totalAccounts, Long activeAccounts, Long deactiveAccounts, Long totalTranscation,
			 Long totalCredit, Long totalDebit) {
		super();
		this.totalAccounts = totalAccounts;
		this.activeAccounts = activeAccounts;
		this.deactiveAccounts = deactiveAccounts;
		this.totalTranscation = totalTranscation;
		this.totalCredit = totalCredit;
		this.totalDebit = totalDebit;
	}

	public Long getTotalAccounts() {
		return totalAccounts;
	}

	public void setTotalAccounts(Long totalAccounts) {
		this.totalAccounts = totalAccounts;
	}

	public Long getActiveAccounts() {
		return activeAccounts;
	}

	public void setActiveAccounts(Long activeAccounts) {
		this.activeAccounts = activeAccounts;
	}

	public Long getDeactiveAccounts() {
		return deactiveAccounts;
	}

	public void setDeactiveAccounts(Long deactiveAccounts) {
		this.deactiveAccounts = deactiveAccounts;
	}

	public Long getTotalTranscation() {
		return totalTranscation;
	}

	public void setTotalTranscation(Long totalTranscation) {
		this.totalTranscation = totalTranscation;
	}

	public Long getTotalCredit() {
		return totalCredit;
	}

	public void setTotalCredit(Long totalCredit) {
		this.totalCredit = totalCredit;
	}

	public Long getTotalDebit() {
		return totalDebit;
	}

	public void setTotalDebit(Long totalDebit) {
		this.totalDebit = totalDebit;
	}

}
