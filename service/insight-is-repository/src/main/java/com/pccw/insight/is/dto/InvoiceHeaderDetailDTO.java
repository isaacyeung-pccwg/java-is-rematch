package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.util.Date;

public class InvoiceHeaderDetailDTO implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -1298992502274726687L;
	private Integer id;
	private Integer signedCo;
	private String vendorCode;
	private String invoiceNum;
	private String normalizedInvoiceNum;
	private Date receiveDate;
	private Date invoiceDate;
	private Date dueDate;

	private String currency;
	private double invoiceAmount;
	private String invoiceStatus;
	private int nextPaymentSeq;
	private String createUser;
	private Date createDate;
	private String lastUpdUser;
	private Date lastUpdDate;
	private Integer invCurrentStep;
	private String paytoCode;
	private String paymentCode;
	private String chargeCompName;
	private String nettingFlag;
	private String paymentTerm;
	
	private String newInvoiceStatus;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	/**
	 * @return the signedCo
	 */
	public Integer getSignedCo() {
		return signedCo;
	}

	/**
	 * @param signedCo
	 *            the signedCo to set
	 */
	public void setSignedCo(Integer signedCo) {
		this.signedCo = signedCo;
	}

	/**
	 * @return the vendorCode
	 */
	public String getVendorCode() {
		return vendorCode;
	}

	/**
	 * @param vendorCode
	 *            the vendorCode to set
	 */
	public void setVendorCode(String vendorCode) {
		this.vendorCode = vendorCode;
	}

	/**
	 * @return the invoiceNum
	 */
	public String getInvoiceNum() {
		return invoiceNum;
	}

	/**
	 * @param invoiceNum
	 *            the invoiceNum to set
	 */
	public void setInvoiceNum(String invoiceNum) {
		this.invoiceNum = invoiceNum;
	}

	/**
	 * @return the normalizedInvoiceNum
	 */
	public String getNormalizedInvoiceNum() {
		return normalizedInvoiceNum;
	}

	/**
	 * @param normalizedInvoiceNum
	 *            the normalizedInvoiceNum to set
	 */
	public void setNormalizedInvoiceNum(String normalizedInvoiceNum) {
		this.normalizedInvoiceNum = normalizedInvoiceNum;
	}

	/**
	 * @return the receiveDate
	 */
	public Date getReceiveDate() {
		return receiveDate;
	}

	/**
	 * @param receiveDate
	 *            the receiveDate to set
	 */
	public void setReceiveDate(Date receiveDate) {
		this.receiveDate = receiveDate;
	}

	/**
	 * @return the invoiceDate
	 */
	public Date getInvoiceDate() {
		return invoiceDate;
	}

	/**
	 * @param invoiceDate
	 *            the invoiceDate to set
	 */
	public void setInvoiceDate(Date invoiceDate) {
		this.invoiceDate = invoiceDate;
	}

	/**
	 * @return the dueDate
	 */
	public Date getDueDate() {
		return dueDate;
	}

	/**
	 * @param dueDate
	 *            the dueDate to set
	 */
	public void setDueDate(Date dueDate) {
		this.dueDate = dueDate;
	}

	/**
	 * @return the currency
	 */
	public String getCurrency() {
		return currency;
	}

	/**
	 * @param currency
	 *            the currency to set
	 */
	public void setCurrency(String currency) {
		this.currency = currency;
	}

	/**
	 * @return the invoiceAmount
	 */
	public double getInvoiceAmount() {
		return invoiceAmount;
	}

	/**
	 * @param invoiceAmount
	 *            the invoiceAmount to set
	 */
	public void setInvoiceAmount(double invoiceAmount) {
		this.invoiceAmount = invoiceAmount;
	}

	/**
	 * @return the invoiceStatus
	 */
	public String getInvoiceStatus() {
		return invoiceStatus;
	}

	/**
	 * @param invoiceStatus
	 *            the invoiceStatus to set
	 */
	public void setInvoiceStatus(String invoiceStatus) {
		this.invoiceStatus = invoiceStatus;
	}

	/**
	 * @return the nextPaymentSeq
	 */
	public int getNextPaymentSeq() {
		return nextPaymentSeq;
	}

	/**
	 * @param nextPaymentSeq
	 *            the nextPaymentSeq to set
	 */
	public void setNextPaymentSeq(int nextPaymentSeq) {
		this.nextPaymentSeq = nextPaymentSeq;
	}

	/**
	 * @return the createUser
	 */
	public String getCreateUser() {
		return createUser;
	}

	/**
	 * @param createUser
	 *            the createUser to set
	 */
	public void setCreateUser(String createUser) {
		this.createUser = createUser;
	}

	/**
	 * @return the createDate
	 */
	public Date getCreateDate() {
		return createDate;
	}

	/**
	 * @param createDate
	 *            the createDate to set
	 */
	public void setCreateDate(Date createDate) {
		this.createDate = createDate;
	}

	/**
	 * @return the lastUpdUser
	 */
	public String getLastUpdUser() {
		return lastUpdUser;
	}

	/**
	 * @param lastUpdUser
	 *            the lastUpdUser to set
	 */
	public void setLastUpdUser(String lastUpdUser) {
		this.lastUpdUser = lastUpdUser;
	}

	/**
	 * @return the lastUpdDate
	 */
	public Date getLastUpdDate() {
		return lastUpdDate;
	}

	/**
	 * @param lastUpdDate
	 *            the lastUpdDate to set
	 */
	public void setLastUpdDate(Date lastUpdDate) {
		this.lastUpdDate = lastUpdDate;
	}

	/**
	 * @return the invCurrentStep
	 */
	public Integer getInvCurrentStep() {
		return invCurrentStep;
	}

	/**
	 * @param invCurrentStep
	 *            the invCurrentStep to set
	 */
	public void setInvCurrentStep(Integer invCurrentStep) {
		this.invCurrentStep = invCurrentStep;
	}

	/**
	 * @return the paytoCode
	 */
	public String getPaytoCode() {
		return paytoCode;
	}

	/**
	 * @param paytoCode
	 *            the paytoCode to set
	 */
	public void setPaytoCode(String paytoCode) {
		this.paytoCode = paytoCode;
	}

	/**
	 * @return the paymentCode
	 */
	public String getPaymentCode() {
		return paymentCode;
	}

	/**
	 * @param paymentCode
	 *            the paymentCode to set
	 */
	public void setPaymentCode(String paymentCode) {
		this.paymentCode = paymentCode;
	}

	/**
	 * @return the chargeCompName
	 */
	public String getChargeCompName() {
		return chargeCompName;
	}

	/**
	 * @param chargeCompName
	 *            the chargeCompName to set
	 */
	public void setChargeCompName(String chargeCompName) {
		this.chargeCompName = chargeCompName;
	}

	/**
	 * @return the nettingFlag
	 */
	public String getNettingFlag() {
		return nettingFlag;
	}

	/**
	 * @param nettingFlag
	 *            the nettingFlag to set
	 */
	public void setNettingFlag(String nettingFlag) {
		this.nettingFlag = nettingFlag;
	}

	/**
	 * @return the paymentTerm
	 */
	public String getPaymentTerm() {
		return paymentTerm;
	}

	/**
	 * @param paymentTerm
	 *            the paymentTerm to set
	 */
	public void setPaymentTerm(String paymentTerm) {
		this.paymentTerm = paymentTerm;
	}

	public String getNewInvoiceStatus() {
		return newInvoiceStatus;
	}

	public void setNewInvoiceStatus(String newInvoiceStatus) {
		this.newInvoiceStatus = newInvoiceStatus;
	}

	@Override
	public String toString() {
		return "InvoiceHeaderDetailDTO [id=" + id + ", signedCo=" + signedCo + ", vendorCode=" + vendorCode
				+ ", invoiceNum=" + invoiceNum + ", normalizedInvoiceNum=" + normalizedInvoiceNum + ", receiveDate="
				+ receiveDate + ", invoiceDate=" + invoiceDate + ", dueDate=" + dueDate + ", currency=" + currency
				+ ", invoiceAmount=" + invoiceAmount + ", invoiceStatus=" + invoiceStatus + ", nextPaymentSeq="
				+ nextPaymentSeq + ", createUser=" + createUser + ", createDate=" + createDate + ", lastUpdUser="
				+ lastUpdUser + ", lastUpdDate=" + lastUpdDate + ", invCurrentStep=" + invCurrentStep + ", paytoCode="
				+ paytoCode + ", paymentCode=" + paymentCode + ", chargeCompName=" + chargeCompName + ", nettingFlag="
				+ nettingFlag + ", paymentTerm=" + paymentTerm + ", newInvoiceStatus=" + newInvoiceStatus + "]";
	}

}
