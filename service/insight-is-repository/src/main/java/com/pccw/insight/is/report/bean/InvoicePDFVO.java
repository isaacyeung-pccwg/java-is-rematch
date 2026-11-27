package com.pccw.insight.is.report.bean;

import java.util.Date;
import java.util.List;

public class InvoicePDFVO {
	private String groupName;
	private String isId;
	private String versionNo;
	
	private Date createDate;
	private Date lastUpdateDate;
	private String isStatus;
	private String paymentProcessor;
	private String paymentType;
	private String paymentFlag;
	
	private String chargeToCompany;
	private String vendorName;
	private String payToAccount;
	
	private String invoiceNo;
	private Date invoiceDate;
	private Date dueDate;
	private String currency;
	private Double chargeAmount;
	private Double creditAmount;
	private Double invoiceAmount;
	private boolean warning1;
	private boolean warning2;
	private Double paidAmount;
	private Double withholdAmount;
	private Double cnOffsetAmount;
	private Double cnRefundAmount;
	private Double paymentAmount;
	private List<InvoiceChargeItem> invoiceChargeItemList;
	private List<InvoiceCreditNote> invoiceCreditNoteList;
	private List<InvoicePaymentHistory> invoicePaymentHistoryList;
	private List<InvoiceEventLog> invoiceEventLogList;
	private List<InvoiceLinkedCreditNote> invoiceLinkedCreditNoteList;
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
	public List<InvoiceChargeItem> getInvoiceChargeItemList() {
		return invoiceChargeItemList;
	}
	public void setInvoiceChargeItemList(
			List<InvoiceChargeItem> invoiceChargeItemList) {
		this.invoiceChargeItemList = invoiceChargeItemList;
	}
	public List<InvoiceCreditNote> getInvoiceCreditNoteList() {
		return invoiceCreditNoteList;
	}
	public void setInvoiceCreditNoteList(
			List<InvoiceCreditNote> invoiceCreditNoteList) {
		this.invoiceCreditNoteList = invoiceCreditNoteList;
	}
	public List<InvoicePaymentHistory> getInvoicePaymentHistoryList() {
		return invoicePaymentHistoryList;
	}
	public void setInvoicePaymentHistoryList(
			List<InvoicePaymentHistory> invoicePaymentHistoryList) {
		this.invoicePaymentHistoryList = invoicePaymentHistoryList;
	}
	public List<InvoiceEventLog> getInvoiceEventLogList() {
		return invoiceEventLogList;
	}
	public void setInvoiceEventLogList(List<InvoiceEventLog> invoiceEventLogList) {
		this.invoiceEventLogList = invoiceEventLogList;
	}
	public List<InvoiceLinkedCreditNote> getInvoiceLinkedCreditNoteList() {
		return invoiceLinkedCreditNoteList;
	}
	public void setInvoiceLinkedCreditNoteList(
			List<InvoiceLinkedCreditNote> invoiceLinkedCreditNoteList) {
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
