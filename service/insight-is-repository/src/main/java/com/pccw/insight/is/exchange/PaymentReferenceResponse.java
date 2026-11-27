package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.pccw.insight.is.dto.VoucherDetailDTO;

public class PaymentReferenceResponse implements Serializable{

	private static final long serialVersionUID = -6736120213385078822L;

	@JsonProperty("company_name")
	private String companyName;
	@JsonProperty("disbursement_number")
	private String disbNumber;
	@JsonProperty("bank_reference")
	private String bankRef;
	@JsonProperty("payment_reference")
	private String paymentRef;
	@JsonProperty("payment_method")
	private String paymentMethod;
	@JsonProperty("vendor")
	private String vendor;
	@JsonProperty("pay_to_code")
	private String payToCode;
	@JsonProperty("is_id")
	private String isId;
	@JsonProperty("currency")
	private String currency;
	@JsonProperty("disbursement_amount")
	private BigDecimal disbAmount;
	@JsonProperty("remark")
	private String remark;
	@JsonProperty("type")
	private String type;
	@JsonProperty("voucher_list")
	private List<VoucherDetailDTO> voucherDetailList;

	public String getCompanyName() {
		return companyName;
	}
	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}
	public String getDisbNumber() {
		return disbNumber;
	}
	public void setDisbNumber(String disbNumber) {
		this.disbNumber = disbNumber;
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
	public String getVendor() {
		return vendor;
	}
	public void setVendor(String vendor) {
		this.vendor = vendor;
	}
	public String getPayToCode() {
		return payToCode;
	}
	public void setPayToCode(String payToCode) {
		this.payToCode = payToCode;
	}
	public String getIsId() {
		return isId;
	}
	public void setIsId(String isId) {
		this.isId = isId;
	}
	public String getCurrency() {
		return currency;
	}
	public void setCurrency(String currency) {
		this.currency = currency;
	}
	public BigDecimal getDisbAmount() {
		return disbAmount;
	}
	public void setDisbAmount(BigDecimal disbAmount) {
		this.disbAmount = disbAmount;
	}
	
	public String getRemark() {
		return remark;
	}
	public void setRemark(String remark) {
		this.remark = remark;
	}
	public List<VoucherDetailDTO> getVoucherDetailList() {
		return voucherDetailList;
	}
	public void setVoucherDetailList(List<VoucherDetailDTO> voucherDetailList) {
		this.voucherDetailList = voucherDetailList;
	}
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public String getPaymentMethod() {
		return paymentMethod;
	}
	public void setPaymentMethod(String paymentMethod) {
		this.paymentMethod = paymentMethod;
	}
	
}
