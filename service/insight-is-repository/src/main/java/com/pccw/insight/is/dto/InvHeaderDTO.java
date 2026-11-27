package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonProperty;

public class InvHeaderDTO implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -2679376505767946370L;

	private Integer invoiceId;
	
	private String vendorCode;

	private String invoiceNumber;

	private Date receiveDate;

	private Date invoiceDate;

	private Date paymentDueDate;

	private String currency;

	private BigDecimal invoiceAmount;
	
	private InvHeaderSignedCompanyDTO signedCompany;
	
	private String payToCode;
	
	private String paymentCode;
	
	private String paymentFlag;
	
	private String cnVerifier;
	
	private String functionalVerifier;
	
	private String paymentProcessor;
	
	private String voucherProcessor;

	
	
	public Integer getInvoiceId() {
		return invoiceId;
	}

	public void setInvoiceId(Integer invoiceId) {
		this.invoiceId = invoiceId;
	}

	public String getVendorCode() {
		return vendorCode;
	}

	public void setVendorCode(String vendorCode) {
		this.vendorCode = vendorCode;
	}

	public String getInvoiceNumber() {
		return invoiceNumber;
	}

	public void setInvoiceNumber(String invoiceNumber) {
		this.invoiceNumber = invoiceNumber;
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

	public BigDecimal getInvoiceAmount() {
		return invoiceAmount;
	}

	public void setInvoiceAmount(BigDecimal invoiceAmount) {
		this.invoiceAmount = invoiceAmount;
	}

	public InvHeaderSignedCompanyDTO getSignedCompany() {
		return signedCompany;
	}

	public void setSignedCompany(InvHeaderSignedCompanyDTO signedCompany) {
		this.signedCompany = signedCompany;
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

	public String getPaymentFlag() {
		return paymentFlag;
	}

	public void setPaymentFlag(String paymentFlag) {
		this.paymentFlag = paymentFlag;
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

	public String getPaymentProcessor() {
		return paymentProcessor;
	}

	public void setPaymentProcessor(String paymentProcessor) {
		this.paymentProcessor = paymentProcessor;
	}

	public String getVoucherProcessor() {
		return voucherProcessor;
	}

	public void setVoucherProcessor(String voucherProcessor) {
		this.voucherProcessor = voucherProcessor;
	}
	
	
}
