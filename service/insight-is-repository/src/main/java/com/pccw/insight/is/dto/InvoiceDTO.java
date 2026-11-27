package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.util.Date;

public class InvoiceDTO implements Serializable{
	
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 5723826382598033137L;
	
	private int id;
    private String username;
//	private int signedCo;
//	private String vendorCode;
//	private String paymentTerm;
//	private String currency;
//	private Double invoiceAmount;
//	private int invCurrentStep;
//	private int nextPaymentSeq;
//	private String createUser;
//	private Date createDate;
//	private String lastUpdUser;
//	private Date lastUpDate;
//	private String chargeCompName;
//	private String nettingFlag;
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
//	public int getSignedCo() {
//		return signedCo;
//	}
//	public void setSignedCo(int signedCo) {
//		this.signedCo = signedCo;
//	}
//	public String getVendorCode() {
//		return vendorCode;
//	}
//	public void setVendorCode(String vendorCode) {
//		this.vendorCode = vendorCode;
//	}
//	public String getPaymentTerm() {
//		return paymentTerm;
//	}
//	public void setPaymentTerm(String paymentTerm) {
//		this.paymentTerm = paymentTerm;
//	}
//	public String getCurrency() {
//		return currency;
//	}
//	public void setCurrency(String currency) {
//		this.currency = currency;
//	}
//	public Double getInvoiceAmount() {
//		return invoiceAmount;
//	}
//	public void setInvoiceAmount(Double invoiceAmount) {
//		this.invoiceAmount = invoiceAmount;
//	}
//	public int getInvCurrentStep() {
//		return invCurrentStep;
//	}
//	public void setInvCurrentStep(int invCurrentStep) {
//		this.invCurrentStep = invCurrentStep;
//	}
//	public int getNextPaymentSeq() {
//		return nextPaymentSeq;
//	}
//	public void setNextPaymentSeq(int nextPaymentSeq) {
//		this.nextPaymentSeq = nextPaymentSeq;
//	}
//	public String getCreateUser() {
//		return createUser;
//	}
//	public void setCreateUser(String createUser) {
//		this.createUser = createUser;
//	}
//	public Date getCreateDate() {
//		return createDate;
//	}
//	public void setCreateDate(Date createDate) {
//		this.createDate = createDate;
//	}
//	public String getLastUpdUser() {
//		return lastUpdUser;
//	}
//	public void setLastUpdUser(String lastUpdUser) {
//		this.lastUpdUser = lastUpdUser;
//	}
//	public Date getLastUpDate() {
//		return lastUpDate;
//	}
//	public void setLastUpDate(Date lastUpDate) {
//		this.lastUpDate = lastUpDate;
//	}
//	public String getChargeCompName() {
//		return chargeCompName;
//	}
//	public void setChargeCompName(String chargeCompName) {
//		this.chargeCompName = chargeCompName;
//	}
//	public String getNettingFlag() {
//		return nettingFlag;
//	}
//	public void setNettingFlag(String nettingFlag) {
//		this.nettingFlag = nettingFlag;
//	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
}
