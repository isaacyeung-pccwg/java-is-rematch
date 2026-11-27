package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class InvoiceLineItemResponse implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -5005029766779607772L;

	@JsonProperty("id")
	private int id;
	
	@JsonProperty("invoice_id")
	private int invoiceID;
	
	@JsonProperty("line_no")
	private int invoiceLine;
	
	@JsonProperty("desc")
	private String description;
	
	@JsonProperty("period_from")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
	private Date periodFrom;
	
	@JsonProperty("period_to")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
	private Date periodTo;
	
	@JsonProperty("charge_qty")
	private BigDecimal chargeQty;
	
	@JsonProperty("vendor_ref")
	private String vendorRef;
	
	@JsonProperty("po_no")	
	private String pONum;
	
	@JsonProperty("invoice_amt")	
	private BigDecimal invAmount;
	
	@JsonProperty("disputed_amt")	
	private BigDecimal disputeAmount;
	
	@JsonProperty("line_status")	
	private String lineStatus;
	
	@JsonProperty("current_step")	
	private int currentStep;
	
	@JsonProperty("pr_requester")	
	private String pRRequester;
	
	@JsonProperty("pr_line_id")	
	private int pRLineID;
	
	@JsonProperty("payment_flag")	
	private String paymentFlag;
	
	@JsonProperty("tax_flag")	
	private int taxFlag;
	
	@JsonProperty("transaction_cost")	
	private String transactionCost;
	
	@JsonProperty("record_type")	
	private String recordType;
	
	@JsonProperty("create_user")	
	private String createUser;
	
	@JsonProperty("create_date")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
	private Date createDate;
	
	@JsonProperty("last_update_user")	
	private String lastUpdUser;
	
	@JsonProperty("last_update_date")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
	private Date lastUpdDate;
	
	@JsonProperty("gl_code")		
	private String gLCode;
	
	@JsonProperty("pr_id")	
	private String pRID;
	
	@JsonProperty("cn_offset_amt")	
	private BigDecimal cNOffSetAmount;
	
	@JsonProperty("voucher_no")		
	private String voucherNo;
	
	@JsonProperty("tax_code")	
	private String itemTaxCode;
	
	@JsonProperty("tax_amt")			
	private BigDecimal itemTaxAmt;
	
	@JsonProperty("paid_amt")
	private BigDecimal paidAmt;
	
	@JsonProperty("payment_amt")
	private BigDecimal paymentAmt;
	
	@JsonProperty("with_hold_amt")
	private BigDecimal withHoldAmt;
	
	@JsonProperty("invoice_amt_usd")
	private BigDecimal invoiceAmtUsd;
	
	@JsonProperty("paid_amt_usd")
	private BigDecimal paidAmtUsd;
	
	@JsonProperty("payment_amt_usd")
	private BigDecimal paymentAmtUsd;
	
	@JsonProperty("with_hold_amt_usd")
	private BigDecimal withHoldAmtUsd;
	
	@JsonProperty("cn_offset_amt_usd")
	private BigDecimal cnOffsetAmtUsd;
	
	@JsonProperty("disputed_amt_usd")
	private BigDecimal disputedAmtUsd;
	
	@JsonProperty("rate")
	private BigDecimal rate;
	
	@JsonProperty("tax_account")
	private String taxAccount;
	
	@JsonProperty("reverse_tax_account")
	private String reverseTaxAccount;
	
	@JsonProperty("non_deduct_account")
	private String nonDeductAccount;
	
	@JsonProperty("reverse_tax_amt")
	private BigDecimal reverseTaxAmt;
	
	@JsonProperty("status")
	private String status;

	@JsonProperty("record_type_desc")	
	private String recordTypeDesc;
	
	@JsonProperty("line_status_in_db")
	private String lineStatusInDb;
	
	@JsonProperty("rematchableAmt")
	private BigDecimal rematchableAmt;
	
	@JsonProperty("rematchableAmtUsd")
	private BigDecimal rematchableAmtUsd;
	
	@JsonProperty("remainingRematchAmt")
	private BigDecimal remainingRematchAmt;
	
	@JsonProperty("remainingRematchAmtUsd")
	private BigDecimal remainingRematchAmtUsd;
	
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
	
	public Date getPeriodFrom() {
		return periodFrom;
	}

	public void setPeriodFrom(Date periodFrom) {
		this.periodFrom = periodFrom;
	}

	public Date getPeriodTo() {
		return periodTo;
	}

	public void setPeriodTo(Date periodTo) {
		this.periodTo = periodTo;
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
	
	public String getPaymentFlag() {
		return paymentFlag;
	}

	public void setPaymentFlag(String paymentFlag) {
		this.paymentFlag = paymentFlag;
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

	public Date getLastUpdDate() {
		return lastUpdDate;
	}

	public void setLastUpdDate(Date lastUpdDate) {
		this.lastUpdDate = lastUpdDate;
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

	public BigDecimal getPaidAmt() {
		return paidAmt;
	}

	public void setPaidAmt(BigDecimal paidAmt) {
		this.paidAmt = paidAmt;
	}

	public BigDecimal getPaymentAmt() {
		return paymentAmt;
	}

	public void setPaymentAmt(BigDecimal paymentAmt) {
		this.paymentAmt = paymentAmt;
	}

	public BigDecimal getWithHoldAmt() {
		return withHoldAmt;
	}

	public void setWithHoldAmt(BigDecimal withHoldAmt) {
		this.withHoldAmt = withHoldAmt;
	}

	public BigDecimal getInvoiceAmtUsd() {
		return invoiceAmtUsd;
	}

	public void setInvoiceAmtUsd(BigDecimal invoiceAmtUsd) {
		this.invoiceAmtUsd = invoiceAmtUsd;
	}

	public BigDecimal getPaidAmtUsd() {
		return paidAmtUsd;
	}

	public void setPaidAmtUsd(BigDecimal paidAmtUsd) {
		this.paidAmtUsd = paidAmtUsd;
	}

	public BigDecimal getPaymentAmtUsd() {
		return paymentAmtUsd;
	}

	public void setPaymentAmtUsd(BigDecimal paymentAmtUsd) {
		this.paymentAmtUsd = paymentAmtUsd;
	}

	public BigDecimal getWithHoldAmtUsd() {
		return withHoldAmtUsd;
	}

	public void setWithHoldAmtUsd(BigDecimal withHoldAmtUsd) {
		this.withHoldAmtUsd = withHoldAmtUsd;
	}

	public BigDecimal getCnOffsetAmtUsd() {
		return cnOffsetAmtUsd;
	}

	public void setCnOffsetAmtUsd(BigDecimal cnOffsetAmtUsd) {
		this.cnOffsetAmtUsd = cnOffsetAmtUsd;
	}

	public BigDecimal getDisputedAmtUsd() {
		return disputedAmtUsd;
	}

	public void setDisputedAmtUsd(BigDecimal disputedAmtUsd) {
		this.disputedAmtUsd = disputedAmtUsd;
	}

	public BigDecimal getRate() {
		return rate;
	}

	public void setRate(BigDecimal rate) {
		this.rate = rate;
	}

	public String getTaxAccount() {
		return taxAccount;
	}

	public void setTaxAccount(String taxAccount) {
		this.taxAccount = taxAccount;
	}

	public String getReverseTaxAccount() {
		return reverseTaxAccount;
	}

	public void setReverseTaxAccount(String reverseTaxAccount) {
		this.reverseTaxAccount = reverseTaxAccount;
	}

	public String getNonDeductAccount() {
		return nonDeductAccount;
	}

	public void setNonDeductAccount(String nonDeductAccount) {
		this.nonDeductAccount = nonDeductAccount;
	}

	public BigDecimal getReverseTaxAmt() {
		return reverseTaxAmt;
	}

	public void setReverseTaxAmt(BigDecimal reverseTaxAmt) {
		this.reverseTaxAmt = reverseTaxAmt;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getRecordTypeDesc() {
		return recordTypeDesc;
	}

	public void setRecordTypeDesc(String recordTypeDesc) {
		this.recordTypeDesc = recordTypeDesc;
	}

	public String getLineStatusInDb() {
		return lineStatusInDb;
	}

	public void setLineStatusInDb(String lineStatusInDb) {
		this.lineStatusInDb = lineStatusInDb;
	}

	public BigDecimal getRematchableAmt() {
		return rematchableAmt;
	}

	public void setRematchableAmt(BigDecimal rematchableAmt) {
		this.rematchableAmt = rematchableAmt;
	}

	public BigDecimal getRematchableAmtUsd() {
		return rematchableAmtUsd;
	}

	public void setRematchableAmtUsd(BigDecimal rematchableAmtUsd) {
		this.rematchableAmtUsd = rematchableAmtUsd;
	}

	public BigDecimal getRemainingRematchAmt() {
		return remainingRematchAmt;
	}

	public void setRemainingRematchAmt(BigDecimal remainingRematchAmt) {
		this.remainingRematchAmt = remainingRematchAmt;
	}

	public String getTransactionCost() {
		return transactionCost;
	}

	public void setTransactionCost(String transactionCost) {
		this.transactionCost = transactionCost;
	}

	public BigDecimal getRemainingRematchAmtUsd() {
		return remainingRematchAmtUsd;
	}

	public void setRemainingRematchAmtUsd(BigDecimal remainingRematchAmtUsd) {
		this.remainingRematchAmtUsd = remainingRematchAmtUsd;
	}

	
}
