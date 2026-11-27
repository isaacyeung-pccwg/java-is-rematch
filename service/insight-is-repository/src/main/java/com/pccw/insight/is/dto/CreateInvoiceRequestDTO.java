package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.util.Date;

public class CreateInvoiceRequestDTO implements Serializable{
	
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 5723826382598033137L;
	
	
	private int signedCompanyId;
	private String vendorCode;
	private String invoiceNo;
	private String normalizedInvoiceNo;
	private Date receiveDate;
	private Date invoiceDate;
	private Date paymentDueDate;
	private String currency;
	private Double invoiceAmt;
	private String otherSignedCompany;
	private String payToCode;
	private String paymentCode;
	private String nettingFlag;
	private String cnVerifier;
	private String functionalVerifier;
	private String paymentProcesor;
	private String voucherProcessor;
	private String username;
	private String invoiceStatus; //Added by Alan Ko
	
	public int getSignedCompanyId() {
		return signedCompanyId;
	}
	public void setSignedCompanyId(int signedCompanyId) {
		this.signedCompanyId = signedCompanyId;
	}
	public String getVendorCode() {
		return vendorCode;
	}
	public void setVendorCode(String vendorCode) {
		this.vendorCode = vendorCode;
	}
	public String getInvoiceNo() {
		return invoiceNo;
	}
	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}
	public String getNormalizedInvoiceNo() {
		return normalizedInvoiceNo;
	}
	public void setNormalizedInvoiceNo(String normalizedInvoiceNo) {
		this.normalizedInvoiceNo = normalizedInvoiceNo;
	}
	public Date getReceiveDate() {
		return receiveDate;
	}
	public void setReceiveDate(Date receiveDate) {
		this.receiveDate = receiveDate;
	}
	public Date getInvoiceDate() {
		return invoiceDate;
	}
	public void setInvoiceDate(Date invoiceDate) {
		this.invoiceDate = invoiceDate;
	}
	public Date getPaymentDueDate() {
		return paymentDueDate;
	}
	public void setPaymentDueDate(Date paymentDueDate) {
		this.paymentDueDate = paymentDueDate;
	}
	public String getCurrency() {
		return currency;
	}
	public void setCurrency(String currency) {
		this.currency = currency;
	}
	public Double getInvoiceAmt() {
		return invoiceAmt;
	}
	public void setInvoiceAmt(Double invoiceAmt) {
		this.invoiceAmt = invoiceAmt;
	}
	public String getOtherSignedCompany() {
		return otherSignedCompany;
	}
	public void setOtherSignedCompany(String otherSignedCompany) {
		this.otherSignedCompany = otherSignedCompany;
	}
	public String getPayToCode() {
		return payToCode;
	}
	public void setPayToCode(String payToCode) {
		this.payToCode = payToCode;
	}
	public String getPaymentCode() {
		return paymentCode;
	}
	public void setPaymentCode(String paymentCode) {
		this.paymentCode = paymentCode;
	}
	public String getNettingFlag() {
		return nettingFlag;
	}
	public void setNettingFlag(String nettingFlag) {
		this.nettingFlag = nettingFlag;
	}
	public String getCnVerifier() {
		return cnVerifier;
	}
	public void setCnVerifier(String cnVerifier) {
		this.cnVerifier = cnVerifier;
	}
	public String getFunctionalVerifier() {
		return functionalVerifier;
	}
	public void setFunctionalVerifier(String functionalVerifier) {
		this.functionalVerifier = functionalVerifier;
	}
	public String getPaymentProcesor() {
		return paymentProcesor;
	}
	public void setPaymentProcesor(String paymentProcesor) {
		this.paymentProcesor = paymentProcesor;
	}
	public String getVoucherProcessor() {
		return voucherProcessor;
	}
	public void setVoucherProcessor(String voucherProcessor) {
		this.voucherProcessor = voucherProcessor;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getInvoiceStatus() {
		return invoiceStatus;
	}
	public void setInvoiceStatus(String invoiceStatus) {
		this.invoiceStatus = invoiceStatus;
	}
	
}
