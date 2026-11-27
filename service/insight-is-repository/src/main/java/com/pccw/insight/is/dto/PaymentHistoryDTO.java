package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.util.Date;

public class PaymentHistoryDTO implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -354759128652593348L;
	
	private String voucherNum;
	private String dmNum;
	private String disbNum;
	private String currency;
	private Double amount;
	private String paymentReference;
	private Date   paymentDate;
	private String bankReference;
	private String createUser;
	private Date createDate;
	private String lastUpdUser;
	private Date lastUpdDate;
	private Double voucherAmount;
		
	public String getVoucherNum() {
		return voucherNum;
	}
	public void setVoucherNum(String voucherNum) {
		this.voucherNum = voucherNum;
	}
	public String getDmNum() {
		return dmNum;
	}
	public void setDmNum(String dmNum) {
		this.dmNum = dmNum;
	}
	public String getDisbNum() {
		return disbNum;
	}
	public void setDisbNum(String disbNum) {
		this.disbNum = disbNum;
	}
	public String getCurrency() {
		return currency;
	}
	public void setCurrency(String currency) {
		this.currency = currency;
	}
	public Double getAmount() {
		return amount;
	}
	public void setAmount(Double amount) {
		this.amount = amount;
	}
	public String getPaymentReference() {
		return paymentReference;
	}
	public void setPaymentReference(String paymentReference) {
		this.paymentReference = paymentReference;
	}
	public Date getPaymentDate() {
		return paymentDate;
	}
	public void setPaymentDate(Date paymentDate) {
		this.paymentDate = paymentDate;
	}
	public String getBankReference() {
		return bankReference;
	}
	public void setBankReference(String bankReference) {
		this.bankReference = bankReference;
	}
	public String getCreateUser() {
		return createUser;
	}
	public void setCreateUser(String createUser) {
		this.createUser = createUser;
	}
	public Date getCreateDate() {
		return createDate;
	}
	public void setCreateDate(Date createDate) {
		this.createDate = createDate;
	}
	public String getLastUpdUser() {
		return lastUpdUser;
	}
	public void setLastUpdUser(String lastUpdUser) {
		this.lastUpdUser = lastUpdUser;
	}
	public Date getLastUpdDate() {
		return lastUpdDate;
	}
	public void setLastUpdDate(Date lastUpdDate) {
		this.lastUpdDate = lastUpdDate;
	}
	public Double getVoucherAmount() {
		return voucherAmount;
	}
	public void setVoucherAmount(Double voucherAmount) {
		this.voucherAmount = voucherAmount;
	}
	
	
}
