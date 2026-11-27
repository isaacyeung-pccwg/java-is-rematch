package com.pccw.insight.is.dto;

import java.math.BigDecimal;
import java.util.List;

public class PaymentReferenceResponseDTO {

	private String companyName;
	private String disbNumber;
	private String bankRef;
	private String paymentRef;
	private String paymentMethod;
	private String paymentCode;
	private String vendor;
	private String payToCode;
	private String isId;
	private String currency;
	private BigDecimal disbAmount;
	private String remark;
	private String type;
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
	public String getPaymentMethod() {
		return paymentMethod;
	}
	public void setPaymentMethod(String paymentMethod) {
		this.paymentMethod = paymentMethod;
	}
	public String getPaymentCode() {
		return paymentCode;
	}
	public void setPaymentCode(String paymentCode) {
		this.paymentCode = paymentCode;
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
	
}
