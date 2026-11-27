package com.pccw.insight.is.dto;

import java.math.BigDecimal;
import java.sql.Date;

public class AddIsDisbursementDTO {
	
	private int id;
	private int signedCo;
	private String bankRef;
	private String paymentRef;
	private String paymentMethod;
	private String currency;
	private String disbursementNo;
	private BigDecimal amount;
	private Date paymentDate;
	private String userName;
	public int getSignedCo() {
		return signedCo;
	}
	public void setSignedCo(int signedCo) {
		this.signedCo = signedCo;
	}
	public String getBankRef() {
		return bankRef;
	}
	public void setBankRef(String bankRef) {
		this.bankRef = bankRef;
	}
	public String getPaymentRef() {
		return paymentRef;
	}
	public void setPaymentRef(String paymentRef) {
		this.paymentRef = paymentRef;
	}
	public String getPaymentMethod() {
		return paymentMethod;
	}
	public void setPaymentMethod(String paymentMethod) {
		this.paymentMethod = paymentMethod;
	}
	public String getCurrency() {
		return currency;
	}
	public void setCurrency(String currency) {
		this.currency = currency;
	}
	public String getDisbursementNo() {
		return disbursementNo;
	}
	public void setDisbursementNo(String disbursementNo) {
		this.disbursementNo = disbursementNo;
	}
	public Date getPaymentDate() {
		return paymentDate;
	}
	public void setPaymentDate(Date paymentDate) {
		this.paymentDate = paymentDate;
	}
	public BigDecimal getAmount() {
		return amount;
	}
	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
}
