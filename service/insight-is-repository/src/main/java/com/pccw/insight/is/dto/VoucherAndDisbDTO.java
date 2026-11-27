package com.pccw.insight.is.dto;

import java.math.BigDecimal;
import java.util.Date;

public class VoucherAndDisbDTO {
	
	private Date paymentDate;
	private String paymentReference;
	private String bankReference;
	private String disbNum;
	private String paymentMethod;
	private String disbCurr; 
	private BigDecimal disbAmt; 
	private BigDecimal payVouAmt; 
	private String voucherNum; 
	private String voucherCurr;
	private BigDecimal voucherAmount; 
	private String dMNum;
	private BigDecimal dMAmt;
	public Date getPaymentDate() {
		return paymentDate;
	}
	public void setPaymentDate(Date paymentDate) {
		this.paymentDate = paymentDate;
	}
	public String getPaymentReference() {
		return paymentReference;
	}
	public void setPaymentReference(String paymentReference) {
		this.paymentReference = paymentReference;
	}
	public String getBankReference() {
		return bankReference;
	}
	public void setBankReference(String bankReference) {
		this.bankReference = bankReference;
	}
	public String getDisbNum() {
		return disbNum;
	}
	public void setDisbNum(String disbNum) {
		this.disbNum = disbNum;
	}
	public String getPaymentMethod() {
		return paymentMethod;
	}
	public void setPaymentMethod(String paymentMethod) {
		this.paymentMethod = paymentMethod;
	}
	public String getDisbCurr() {
		return disbCurr;
	}
	public void setDisbCurr(String disbCurr) {
		this.disbCurr = disbCurr;
	}
	public BigDecimal getDisbAmt() {
		return disbAmt;
	}
	public void setDisbAmt(BigDecimal disbAmt) {
		this.disbAmt = disbAmt;
	}
	public BigDecimal getPayVouAmt() {
		return payVouAmt;
	}
	public void setPayVouAmt(BigDecimal payVouAmt) {
		this.payVouAmt = payVouAmt;
	}
	public String getVoucherNum() {
		return voucherNum;
	}
	public void setVoucherNum(String voucherNum) {
		this.voucherNum = voucherNum;
	}
	public String getVoucherCurr() {
		return voucherCurr;
	}
	public void setVoucherCurr(String voucherCurr) {
		this.voucherCurr = voucherCurr;
	}
	public BigDecimal getVoucherAmount() {
		return voucherAmount;
	}
	public void setVoucherAmount(BigDecimal voucherAmount) {
		this.voucherAmount = voucherAmount;
	}
	public String getdMNum() {
		return dMNum;
	}
	public void setdMNum(String dMNum) {
		this.dMNum = dMNum;
	}
	public BigDecimal getdMAmt() {
		return dMAmt;
	}
	public void setdMAmt(BigDecimal dMAmt) {
		this.dMAmt = dMAmt;
	}	

	
}