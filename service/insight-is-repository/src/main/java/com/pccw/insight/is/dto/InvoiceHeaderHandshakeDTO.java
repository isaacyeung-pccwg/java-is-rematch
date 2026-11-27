package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.util.Date;

public class InvoiceHeaderHandshakeDTO implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 5516283921461662310L;
	
	private Integer signedCo;
	private Integer nextPaymentSeq;
	private Date invoiceDate; 
	private Date dueDate; 
	private Date receiveDate; 
	private String vendorCode; 
	private String paytoCode; 
	private String paymentTerm; 
    private String paymentCode; 
	private String invoiceNum;
	private String currency;
	private Integer currentStep;
	
	public Integer getSignedCo() {
		return signedCo;
	}
	public void setSignedCo(Integer signedCo) {
		this.signedCo = signedCo;
	}
	public Integer getNextPaymentSeq() {
		return nextPaymentSeq;
	}
	public void setNextPaymentSeq(Integer nextPaymentSeq) {
		this.nextPaymentSeq = nextPaymentSeq;
	}
	public Date getInvoiceDate() {
		return invoiceDate;
	}
	public void setInvoiceDate(Date invoiceDate) {
		this.invoiceDate = invoiceDate;
	}
	public Date getDueDate() {
		return dueDate;
	}
	public void setDueDate(Date dueDate) {
		this.dueDate = dueDate;
	}
	public Date getReceiveDate() {
		return receiveDate;
	}
	public void setReceiveDate(Date receiveDate) {
		this.receiveDate = receiveDate;
	}
	public String getVendorCode() {
		return vendorCode;
	}
	public void setVendorCode(String vendorCode) {
		this.vendorCode = vendorCode;
	}
	public String getPaytoCode() {
		return paytoCode;
	}
	public void setPaytoCode(String paytoCode) {
		this.paytoCode = paytoCode;
	}
	public String getPaymentTerm() {
		return paymentTerm;
	}
	public void setPaymentTerm(String paymentTerm) {
		this.paymentTerm = paymentTerm;
	}
	public String getPaymentCode() {
		return paymentCode;
	}
	public void setPaymentCode(String paymentCode) {
		this.paymentCode = paymentCode;
	}
	public String getInvoiceNum() {
		return invoiceNum;
	}
	public void setInvoiceNum(String invoiceNum) {
		this.invoiceNum = invoiceNum;
	}
	public String getCurrency() {
		return currency;
	}
	public void setCurrency(String currency) {
		this.currency = currency;
	}
	public Integer getCurrentStep() {
		return currentStep;
	}
	public void setCurrentStep(Integer currentStep) {
		this.currentStep = currentStep;
	}
}
