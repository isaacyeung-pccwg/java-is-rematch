package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.sql.Date;

import com.fasterxml.jackson.annotation.JsonProperty;

public class PaymentReferenceList implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 591231526351220L;

	
	@JsonProperty("co_dist_number")
	private String coDistNumber;
	
	@JsonProperty("payment_method")
	private String paymentMethod;
	
	@JsonProperty("apply_date")
	private String applyDate;
	
	@JsonProperty("status")
	private String status;	
	
	@JsonProperty("currency")
	private String currency;
	
	@JsonProperty("disbursement_amount")
	private Double disbursementAmount;
	
	@JsonProperty("is_id")
	private String isId;
	
	@JsonProperty("bank_reference")
	private String bankReference;
	
	@JsonProperty("vendor_code")
	private String vendorCode;
	
	@JsonProperty("payment_reference")
	private String paymentReference;
	
	@JsonProperty("voucher_number")
	private String voucherNumber;
	
	@JsonProperty("voucher_amount")
	private Double voucherAmount;
	
	@JsonProperty("voucher_date")
	private String voucherDate;



	public String getPaymentMethod() {
		return paymentMethod;
	}

	public void setPaymentMethod(String paymentMethod) {
		this.paymentMethod = paymentMethod;
	}

	public String getApplyDate() {
		return applyDate;
	}

	public void setApplyDate(String applyDate) {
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

	public Double getDisbursementAmount() {
		return disbursementAmount;
	}

	public void setDisbursementAmount(Double disbursementAmount) {
		this.disbursementAmount = disbursementAmount;
	}

	public String getIsId() {
		return isId;
	}

	public void setIsId(String isId) {
		this.isId = isId;
	}

	public String getBankReference() {
		return bankReference;
	}

	public void setBankReference(String bankReference) {
		this.bankReference = bankReference;
	}

	public String getVendorCode() {
		return vendorCode;
	}

	public void setVendorCode(String vendorCode) {
		this.vendorCode = vendorCode;
	}

	public String getPaymentReference() {
		return paymentReference;
	}

	public void setPaymentReference(String paymentReference) {
		this.paymentReference = paymentReference;
	}

	public String getVoucherNumber() {
		return voucherNumber;
	}

	public void setVoucherNumber(String voucherNumber) {
		this.voucherNumber = voucherNumber;
	}

	public Double getVoucherAmount() {
		return voucherAmount;
	}

	public void setVoucherAmount(Double voucherAmount) {
		this.voucherAmount = voucherAmount;
	}

	public String getVoucherDate() {
		return voucherDate;
	}

	public void setVoucherDate(String voucherDate) {
		this.voucherDate = voucherDate;
	}

	public String getCoDistNumber() {
		return coDistNumber;
	}

	public void setCoDistNumber(String coDistNumber) {
		this.coDistNumber = coDistNumber;
	}


	
	
	



}
