package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.Date;

public class InvoiceLineItemDTO implements Serializable{
			
	/**
	 * 
	 */
	private static final long serialVersionUID = 4594497655357131699L;
	
	private int id;
	private int invoiceID;
	private int invoiceLine;
	private String description;
	private Timestamp periodFrom;
	private Timestamp periodTo;
	private BigDecimal chargeQty;
	private String vendorRef;
	private String pONum;
	private BigDecimal invAmount;
	private BigDecimal disputeAmount;
	private BigDecimal rematchableAmt;
	private String lineStatus;
	private int currentStep;
	private String pRRequester;
	private int pRLineID;
	private String nettingFlag;
	private int taxFlag;
	private String transactionCost;
	private String recordType;
	private String createUser;
	private Timestamp createDate;
	private String lastUpdUser;
	private Timestamp lastUpdDate;	
	private String gLCode;
	private String pRID;
	private BigDecimal cNOffSetAmount;	
	private String voucherNo;
	private String itemTaxCode;		
	private BigDecimal itemTaxAmt;
	private int totalCount;
	
	private int newCurrentStep;
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public int getInvoiceID() {
		return invoiceID;
	}
	public void setInvoiceID(int invoiceID) {
		this.invoiceID = invoiceID;
	}
	public int getInvoiceLine() {
		return invoiceLine;
	}
	public void setInvoiceLine(int invoiceLine) {
		this.invoiceLine = invoiceLine;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}

	public String getVendorRef() {
		return vendorRef;
	}
	public void setVendorRef(String vendorRef) {
		this.vendorRef = vendorRef;
	}
	public String getpONum() {
		return pONum;
	}
	public void setpONum(String pONum) {
		this.pONum = pONum;
	}

	public String getLineStatus() {
		return lineStatus;
	}
	public void setLineStatus(String lineStatus) {
		this.lineStatus = lineStatus;
	}
	public int getCurrentStep() {
		return currentStep;
	}
	public void setCurrentStep(int currentStep) {
		this.currentStep = currentStep;
	}
	public String getpRRequester() {
		return pRRequester;
	}
	public void setpRRequester(String pRRequester) {
		this.pRRequester = pRRequester;
	}
	public int getpRLineID() {
		return pRLineID;
	}
	public void setpRLineID(int pRLineID) {
		this.pRLineID = pRLineID;
	}
	public String getNettingFlag() {
		return nettingFlag;
	}
	public void setNettingFlag(String nettingFlag) {
		this.nettingFlag = nettingFlag;
	}
	public int getTaxFlag() {
		return taxFlag;
	}
	public void setTaxFlag(int taxFlag) {
		this.taxFlag = taxFlag;
	}
	public String getRecordType() {
		return recordType;
	}
	public void setRecordType(String recordType) {
		this.recordType = recordType;
	}
	public String getCreateUser() {
		return createUser;
	}
	public void setCreateUser(String createUser) {
		this.createUser = createUser;
	}
	public Timestamp getCreateDate() {
		return createDate;
	}
	public void setCreateDate(Timestamp createDate) {
		this.createDate = createDate;
	}
	public String getLastUpdUser() {
		return lastUpdUser;
	}
	public void setLastUpdUser(String lastUpdUser) {
		this.lastUpdUser = lastUpdUser;
	}
	public String getgLCode() {
		return gLCode;
	}
	public void setgLCode(String gLCode) {
		this.gLCode = gLCode;
	}
	
	public String getpRID() {
		return pRID;
	}
	public void setpRID(String pRID) {
		this.pRID = pRID;
	}
	public String getVoucherNo() {
		return voucherNo;
	}
	public void setVoucherNo(String voucherNo) {
		this.voucherNo = voucherNo;
	}
	public String getItemTaxCode() {
		return itemTaxCode;
	}
	public void setItemTaxCode(String itemTaxCode) {
		this.itemTaxCode = itemTaxCode;
	}

	public Timestamp getPeriodFrom() {
		return periodFrom;
	}
	public void setPeriodFrom(Timestamp periodFrom) {
		this.periodFrom = periodFrom;
	}
	public Timestamp getPeriodTo() {
		return periodTo;
	}
	public void setPeriodTo(Timestamp periodTo) {
		this.periodTo = periodTo;
	}
	public Timestamp getLastUpdDate() {
		return lastUpdDate;
	}
	public void setLastUpdDate(Timestamp lastUpdDate) {
		this.lastUpdDate = lastUpdDate;
	}
	public BigDecimal getInvAmount() {
		return invAmount;
	}
	public void setInvAmount(BigDecimal invAmount) {
		this.invAmount = invAmount;
	}
	public BigDecimal getDisputeAmount() {
		return disputeAmount;
	}
	public void setDisputeAmount(BigDecimal disputeAmount) {
		this.disputeAmount = disputeAmount;
	}
	public BigDecimal getcNOffSetAmount() {
		return cNOffSetAmount;
	}
	public void setcNOffSetAmount(BigDecimal cNOffSetAmount) {
		this.cNOffSetAmount = cNOffSetAmount;
	}
	public BigDecimal getItemTaxAmt() {
		return itemTaxAmt;
	}
	public void setItemTaxAmt(BigDecimal itemTaxAmt) {
		this.itemTaxAmt = itemTaxAmt;
	}
	public BigDecimal getChargeQty() {
		return chargeQty;
	}
	public void setChargeQty(BigDecimal chargeQty) {
		this.chargeQty = chargeQty;
	}
	public int getTotalCount() {
		return totalCount;
	}
	public void setTotalCount(int totalCount) {
		this.totalCount = totalCount;
	}
	public int getNewCurrentStep() {
		return newCurrentStep;
	}
	public void setNewCurrentStep(int newCurrentStep) {
		this.newCurrentStep = newCurrentStep;
	}
	public BigDecimal getRematchableAmt() {
		return rematchableAmt;
	}
	public void setRematchableAmt(BigDecimal rematchableAmt) {
		this.rematchableAmt = rematchableAmt;
	}
	public String getTransactionCost() {
		return transactionCost;
	}
	public void setTransactionCost(String transactionCost) {
		this.transactionCost = transactionCost;
	}	
	
	
}
