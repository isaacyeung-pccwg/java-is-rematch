package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.pccw.insight.is.report.bean.InvoiceChargeItem;
import com.pccw.insight.is.report.bean.InvoiceCreditNote;
import com.pccw.insight.is.report.bean.InvoiceEventLog;
import com.pccw.insight.is.report.bean.InvoiceLinkedCreditNote;
import com.pccw.insight.is.report.bean.InvoicePaymentHistory;

public class GenerateInvoicePDFResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -2930283560638849099L;
	
	@JsonProperty("group_name")
	private String groupName;
	
	@JsonProperty("is_id")
	private String isId;
	
	@JsonProperty("version_no")
	private String versionNo;
	
	@JsonProperty("create_date")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss",timezone = "GMT+8")
	private Date createDate;
	
	@JsonProperty("last_update_date")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss",timezone = "GMT+8")
	private Date lastUpdateDate;
	
	@JsonProperty("is_status")
	private String isStatus;
	
	@JsonProperty("payment_processor")
	private String paymentProcessor;
	
	@JsonProperty("payment_type")
	private String paymentType;
	
	@JsonProperty("payment_flag")
	private String paymentFlag;
	
	@JsonProperty("charge_to_company")
	private String chargeToCompany;
	
	@JsonProperty("vendor_name")
	private String vendorName;
	
	@JsonProperty("pay_to_account")
	private String payToAccount;
	
	@JsonProperty("invoice_no")
	private String invoiceNo;
	
	@JsonProperty("invoice_date")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss",timezone = "GMT+8")
	private Date invoiceDate;
	
	@JsonProperty("due_date")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss",timezone = "GMT+8")
	private Date dueDate;
	
	@JsonProperty("currency")
	private String currency;
	
	@JsonProperty("charge_amount")
	private Double chargeAmount;
	
	@JsonProperty("credit_amount")
	private Double creditAmount;
	
	@JsonProperty("invoice_amount")
	private Double invoiceAmount;
	
	@JsonProperty("warning_1")
	private boolean warning1;
	
	@JsonProperty("warning_2")
	private boolean warning2;
	
	@JsonProperty("paid_amount")
	private Double paidAmount;
	
	@JsonProperty("withhold_amount")
	private Double withholdAmount;
	
	@JsonProperty("cn_offset_amount")
	private Double cnOffsetAmount;
	
	@JsonProperty("cn_refund_amount")
	private Double cnRefundAmount;
	
	@JsonProperty("payment_amount")
	private Double paymentAmount;
	
	@JsonProperty("invoice_charge_item")
	private List<InvoiceChargeItemResponse> invoiceChargeItemList;
	
	@JsonProperty("invoice_credit_note")
	private List<InvoiceCreditNoteResponse> invoiceCreditNoteList;
	
	@JsonProperty("invoice_payment_history")
	private List<InvoicePaymentHistoryResponse> invoicePaymentHistoryList;
	
	@JsonProperty("invoice_event_log")
	private List<InvoiceEventLogResponse> invoiceEventLogList;
	
	@JsonProperty("invoice_linked_credit_note")
	private List<InvoiceLinkedCreditNoteResponse> invoiceLinkedCreditNoteList;
	
	public String getGroupName() {
		return groupName;
	}
	public void setGroupName(String groupName) {
		this.groupName = groupName;
	}

	public String getIsId() {
		return isId;
	}
	public void setIsId(String isId) {
		this.isId = isId;
	}
	public String getVersionNo() {
		return versionNo;
	}
	public void setVersionNo(String versionNo) {
		this.versionNo = versionNo;
	}
	public Date getCreateDate() {
		return createDate;
	}
	public void setCreateDate(Date createDate) {
		this.createDate = createDate;
	}
	public Date getLastUpdateDate() {
		return lastUpdateDate;
	}
	public void setLastUpdateDate(Date lastUpdateDate) {
		this.lastUpdateDate = lastUpdateDate;
	}
	public String getIsStatus() {
		return isStatus;
	}
	public void setIsStatus(String isStatus) {
		this.isStatus = isStatus;
	}
	public String getPaymentProcessor() {
		return paymentProcessor;
	}
	public void setPaymentProcessor(String paymentProcessor) {
		this.paymentProcessor = paymentProcessor;
	}
	public String getPaymentType() {
		return paymentType;
	}
	public void setPaymentType(String paymentType) {
		this.paymentType = paymentType;
	}
	public String getPaymentFlag() {
		return paymentFlag;
	}
	public void setPaymentFlag(String paymentFlag) {
		this.paymentFlag = paymentFlag;
	}
	public String getChargeToCompany() {
		return chargeToCompany;
	}
	public void setChargeToCompany(String chargeToCompany) {
		this.chargeToCompany = chargeToCompany;
	}
	public String getVendorName() {
		return vendorName;
	}
	public void setVendorName(String vendorName) {
		this.vendorName = vendorName;
	}
	public String getPayToAccount() {
		return payToAccount;
	}
	public void setPayToAccount(String payToAccount) {
		this.payToAccount = payToAccount;
	}
	public String getInvoiceNo() {
		return invoiceNo;
	}
	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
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
	public String getCurrency() {
		return currency;
	}
	public void setCurrency(String currency) {
		this.currency = currency;
	}
	public Double getChargeAmount() {
		return chargeAmount;
	}
	public void setChargeAmount(Double chargeAmount) {
		this.chargeAmount = chargeAmount;
	}
	public Double getCreditAmount() {
		return creditAmount;
	}
	public void setCreditAmount(Double creditAmount) {
		this.creditAmount = creditAmount;
	}
	public Double getInvoiceAmount() {
		return invoiceAmount;
	}
	public void setInvoiceAmount(Double invoiceAmount) {
		this.invoiceAmount = invoiceAmount;
	}
	public Double getPaidAmount() {
		return paidAmount;
	}
	public void setPaidAmount(Double paidAmount) {
		this.paidAmount = paidAmount;
	}
	public Double getWithholdAmount() {
		return withholdAmount;
	}
	public void setWithholdAmount(Double withholdAmount) {
		this.withholdAmount = withholdAmount;
	}
	public Double getCnOffsetAmount() {
		return cnOffsetAmount;
	}
	public void setCnOffsetAmount(Double cnOffsetAmount) {
		this.cnOffsetAmount = cnOffsetAmount;
	}
	public Double getCnRefundAmount() {
		return cnRefundAmount;
	}
	public void setCnRefundAmount(Double cnRefundAmount) {
		this.cnRefundAmount = cnRefundAmount;
	}
	public Double getPaymentAmount() {
		return paymentAmount;
	}
	public void setPaymentAmount(Double paymentAmount) {
		this.paymentAmount = paymentAmount;
	}
	public List<InvoiceChargeItemResponse> getInvoiceChargeItemList() {
		return invoiceChargeItemList;
	}
	public void setInvoiceChargeItemList(
			List<InvoiceChargeItemResponse> invoiceChargeItemList) {
		this.invoiceChargeItemList = invoiceChargeItemList;
	}
	public List<InvoiceCreditNoteResponse> getInvoiceCreditNoteList() {
		return invoiceCreditNoteList;
	}
	public void setInvoiceCreditNoteList(
			List<InvoiceCreditNoteResponse> invoiceCreditNoteList) {
		this.invoiceCreditNoteList = invoiceCreditNoteList;
	}
	public List<InvoicePaymentHistoryResponse> getInvoicePaymentHistoryList() {
		return invoicePaymentHistoryList;
	}
	public void setInvoicePaymentHistoryList(
			List<InvoicePaymentHistoryResponse> invoicePaymentHistoryList) {
		this.invoicePaymentHistoryList = invoicePaymentHistoryList;
	}
	public List<InvoiceEventLogResponse> getInvoiceEventLogList() {
		return invoiceEventLogList;
	}
	public void setInvoiceEventLogList(List<InvoiceEventLogResponse> invoiceEventLogList) {
		this.invoiceEventLogList = invoiceEventLogList;
	}
	public List<InvoiceLinkedCreditNoteResponse> getInvoiceLinkedCreditNoteList() {
		return invoiceLinkedCreditNoteList;
	}
	public void setInvoiceLinkedCreditNoteList(
			List<InvoiceLinkedCreditNoteResponse> invoiceLinkedCreditNoteList) {
		this.invoiceLinkedCreditNoteList = invoiceLinkedCreditNoteList;
	}
	public boolean isWarning1() {
		return warning1;
	}
	public void setWarning1(boolean warning1) {
		this.warning1 = warning1;
	}
	public boolean isWarning2() {
		return warning2;
	}
	public void setWarning2(boolean warning2) {
		this.warning2 = warning2;
	}
}
