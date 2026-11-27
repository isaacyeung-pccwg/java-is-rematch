package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

public class InvoiceInfoRevisedDTO implements Serializable{
	
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 4958583706184908898L;

	private Integer signedCo;
	private String vendorCode;
	private String invoiceNum;
	private String normalizedInvoiceNum;
	private Date receiveDate;
	private Date invoiceDate;
	private Date dueDate;
	private String paymentTerm;
	private String currency;
	private BigDecimal invoiceAmount;
	private String invoiceStatus;
	private Integer invCurrentStep;
	private Integer nextPaymentSeq;
	private String createUser;
	private Date createDate;
	private String lastUpdUser;
	private Date lastUpDate;
	private String payToCode;
	private String paymentCode;
	private String chargeCompName;
	private String nettingFlag;
	
	public Integer getSignedCo() {
		return signedCo;
	}
	public void setSignedCo(Integer signedCo) {
		this.signedCo = signedCo;
	}
	public String getVendorCode() {
		return vendorCode;
	}
	public void setVendorCode(String vendorCode) {
		this.vendorCode = vendorCode;
	}
	public String getInvoiceNum() {
		return invoiceNum;
	}
	public void setInvoiceNum(String invoiceNum) {
		this.invoiceNum = invoiceNum;
	}
	public String getNormalizedInvoiceNum() {
		return normalizedInvoiceNum;
	}
	public void setNormalizedInvoiceNum(String normalizedInvoiceNum) {
		this.normalizedInvoiceNum = normalizedInvoiceNum;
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
	public Date getDueDate() {
		return dueDate;
	}
	public void setDueDate(Date dueDate) {
		this.dueDate = dueDate;
	}
	public String getPaymentTerm() {
		return paymentTerm;
	}
	public void setPaymentTerm(String paymentTerm) {
		this.paymentTerm = paymentTerm;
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
	public String getInvoiceStatus() {
		return invoiceStatus;
	}
	public void setInvoiceStatus(String invoiceStatus) {
		this.invoiceStatus = invoiceStatus;
	}
	public Integer getInvCurrentStep() {
		return invCurrentStep;
	}
	public void setInvCurrentStep(Integer invCurrentStep) {
		this.invCurrentStep = invCurrentStep;
	}
	public Integer getNextPaymentSeq() {
		return nextPaymentSeq;
	}
	public void setNextPaymentSeq(Integer nextPaymentSeq) {
		this.nextPaymentSeq = nextPaymentSeq;
	}
	public String getCreateUser() {
		return createUser;
	}
	public void setCreateUser(String createUser) {
		this.createUser = createUser;
	}
	public Date getCreateDate() {
		return createDate;
	}
	public void setCreateDate(Date createDate) {
		this.createDate = createDate;
	}
	public String getLastUpdUser() {
		return lastUpdUser;
	}
	public void setLastUpdUser(String lastUpdUser) {
		this.lastUpdUser = lastUpdUser;
	}
	public Date getLastUpDate() {
		return lastUpDate;
	}
	public void setLastUpDate(Date lastUpDate) {
		this.lastUpDate = lastUpDate;
	}
	public String getPayTocode() {
		return payToCode;
	}
	public void setPayTocode(String payTocode) {
		this.payToCode = payTocode;
	}
	public String getPaymentCode() {
		return paymentCode;
	}
	public void setPaymentCode(String paymentCode) {
		this.paymentCode = paymentCode;
	}
	public String getChargeCompName() {
		return chargeCompName;
	}
	public void setChargeCompName(String chargeCompName) {
		this.chargeCompName = chargeCompName;
	}
	public String getNettingFlag() {
		return nettingFlag;
	}
	public void setNettingFlag(String nettingFlag) {
		this.nettingFlag = nettingFlag;
	}
		   	
}
