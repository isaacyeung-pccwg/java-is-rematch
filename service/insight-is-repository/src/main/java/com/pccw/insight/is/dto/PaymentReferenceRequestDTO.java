package com.pccw.insight.is.dto;

import java.math.BigDecimal;
import java.sql.Date;


public class PaymentReferenceRequestDTO {


	private String companyDistNo;
	private String paymentMethod;
	private Date applyDate;
	private String status;
	private String currency;
	private BigDecimal distAmount;
	private String isId;
	private String bankRef;
	private String vendorCode;
	private String paymentRef;
	private String voucherNumber;
	private String voucherAmount;
	private String voucherDate;
	public String getCompanyDistNo() {
		return companyDistNo;
	}
	public void setCompanyDistNo(String companyDistNo) {
		this.companyDistNo = companyDistNo;
	}
	public String getPaymentMethod() {
		return paymentMethod;
	}
	public void setPaymentMethod(String paymentMethod) {
		this.paymentMethod = paymentMethod;
	}
	public Date getApplyDate() {
		return applyDate;
	}
	public void setApplyDate(Date applyDate) {
		this.applyDate = applyDate;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getCurrency() {
		return currency;
	}
	public void setCurrency(String currency) {
		this.currency = currency;
	}
	public BigDecimal getDistAmount() {
		return distAmount;
	}
	public void setDistAmount(BigDecimal distAmount) {
		this.distAmount = distAmount;
	}
	public String getIsId() {
		return isId;
	}
	public void setIsId(String isId) {
		this.isId = isId;
	}
	public String getBankRef() {
		return bankRef;
	}
	public void setBankRef(String bankRef) {
		this.bankRef = bankRef;
	}
	public String getVendorCode() {
		return vendorCode;
	}
	public void setVendorCode(String vendorCode) {
		this.vendorCode = vendorCode;
	}
	public String getPaymentRef() {
		return paymentRef;
	}
	public void setPaymentRef(String paymentRef) {
		this.paymentRef = paymentRef;
	}
	public String getVoucherNumber() {
		return voucherNumber;
	}
	public void setVoucherNumber(String voucherNumber) {
		this.voucherNumber = voucherNumber;
	}
	public String getVoucherAmount() {
		return voucherAmount;
	}
	public void setVoucherAmount(String voucherAmount) {
		this.voucherAmount = voucherAmount;
	}
	public String getVoucherDate() {
		return voucherDate;
	}
	public void setVoucherDate(String voucherDate) {
		this.voucherDate = voucherDate;
	}

}
