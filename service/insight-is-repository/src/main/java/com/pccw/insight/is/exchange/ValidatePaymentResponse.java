package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ValidatePaymentResponse implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -9142429193984891025L;
	

	@JsonProperty("company_name")
	private String companyName;
	
	@JsonProperty("disbursement_number")
	private String disbursementNumber;
	
	@JsonProperty("type")
	private String type;	
	
	@JsonProperty("bank_reference")
	private String bankReference;
	
	@JsonProperty("payment_reference")
	private String paymentReference;
	
	@JsonProperty("vendor")
	private String vendor;
	
	@JsonProperty("pay_to_code")
	private String payToCode;
	
	@JsonProperty("is_id")
	private String isId;
	
	@JsonProperty("currency")
	private String currency;
	
	@JsonProperty("disbursement_amount")
	private Double disbursementAmount;

	@JsonProperty("voucher_list")
	private List<PaymentVoucherList> paymentVoucherList;

	@JsonProperty("remark")
	private String remark;



	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public String getDisbursementNumber() {
		return disbursementNumber;
	}

	public void setDisbursementNumber(String disbursementNumber) {
		this.disbursementNumber = disbursementNumber;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getBankReference() {
		return bankReference;
	}

	public void setBankReference(String bankReference) {
		this.bankReference = bankReference;
	}

	public String getPaymentReference() {
		return paymentReference;
	}

	public void setPaymentReference(String paymentReference) {
		this.paymentReference = paymentReference;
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

	public Double getDisbursementAmount() {
		return disbursementAmount;
	}

	public void setDisbursementAmount(Double disbursementAmount) {
		this.disbursementAmount = disbursementAmount;
	}


	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

	public List<PaymentVoucherList> getPaymentVoucherList() {
		return paymentVoucherList;
	}

	public void setPaymentVoucherList(List<PaymentVoucherList> paymentVoucherList) {
		this.paymentVoucherList = paymentVoucherList;
	}

	

}
