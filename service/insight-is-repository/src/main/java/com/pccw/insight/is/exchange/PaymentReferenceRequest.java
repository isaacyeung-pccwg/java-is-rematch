package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonProperty;

public class PaymentReferenceRequest implements Serializable{

	private static final long serialVersionUID = -1560511162110526231L;

	@JsonProperty("co_dist_number")
	private String companyDistNo;
	@JsonProperty("payment_method")
	private String paymentMethod;
	@JsonProperty("apply_date")
	private String applyDate;
	@JsonProperty("status")
	private String status;
	@JsonProperty("currency")
	private String currency;
	@JsonProperty("dist_amount")
	private BigDecimal distAmount;
	@JsonProperty("is_id")
	private String isId;
	@JsonProperty("bank_ref")
	private String bankRef;
	@JsonProperty("vendor_code")
	private String vendorCode;
	@JsonProperty("payment_ref")
	private String paymentRef;
	@JsonProperty("voucher_number")
	private String voucherNumber;
	@JsonProperty("voucher_amount")
	private String voucherAmount;
	@JsonProperty("voucher_date")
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
