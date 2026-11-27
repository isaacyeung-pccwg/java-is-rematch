package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class PrepareVoucherHandshakeResponse implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 3963743813444397925L;
	
	@JsonProperty("invoice_id")
	private Integer invoiceId;
	
	@JsonProperty("current_step")
	private Integer currentStep;
	
	@JsonProperty("database")
	private String database;
	
	@JsonProperty("company_code")
	private String companyCode;
	
	@JsonProperty("signed_company")
	private Integer signedCompany;
	
	@JsonProperty("invoice_date")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd", timezone = "GMT+8")
	private Date invoiceDate;	
	
	@JsonProperty("due_date")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd", timezone = "GMT+8")
	private Date dueDate;
	
	@JsonProperty("invoice_received_date")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd", timezone = "GMT+8")
	private Date invoiceReceivedDate;
	
	@JsonProperty("vendor_code")
	private String vendorCode;
	
	@JsonProperty("pay_to_code")
	private String payToCode;
	
	@JsonProperty("payment_term")
	private String paymentTerm;
	
	@JsonProperty("payment_code")
	private String paymentCode;	
	
	@JsonProperty("currency")
	private String currency;	
	
	@JsonProperty("budget_header_id")
	private Integer budgetHeaderId;	
	
	@JsonProperty("date_applied")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
	private Date dateApplied;
	
	@JsonProperty("invoice_number")
	private String invoiceNumber;
	
	@JsonProperty("invoice_lines")
	private List<InvoiceLinesPrepareHandshakeResponse> invoiceLines;

	public Integer getInvoiceId() {
		return invoiceId;
	}

	public void setInvoiceId(Integer invoiceId) {
		this.invoiceId = invoiceId;
	}

	public String getDatabase() {
		return database;
	}

	public void setDatabase(String database) {
		this.database = database;
	}

	public Integer getSignedCompany() {
		return signedCompany;
	}

	public void setSignedCompany(Integer signedCompany) {
		this.signedCompany = signedCompany;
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

	public Date getInvoiceReceivedDate() {
		return invoiceReceivedDate;
	}

	public void setInvoiceReceivedDate(Date invoiceReceivedDate) {
		this.invoiceReceivedDate = invoiceReceivedDate;
	}

	public String getVendorCode() {
		return vendorCode;
	}

	public void setVendorCode(String vendorCode) {
		this.vendorCode = vendorCode;
	}

	public String getPayToCode() {
		return payToCode;
	}

	public void setPayToCode(String payToCode) {
		this.payToCode = payToCode;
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

	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	public Integer getBudgetHeaderId() {
		return budgetHeaderId;
	}

	public void setBudgetHeaderId(Integer budgetHeaderId) {
		this.budgetHeaderId = budgetHeaderId;
	}

	public Date getDateApplied() {
		return dateApplied;
	}

	public void setDateApplied(Date dateApplied) {
		this.dateApplied = dateApplied;
	}

	public List<InvoiceLinesPrepareHandshakeResponse> getInvoiceLines() {
		return invoiceLines;
	}

	public void setInvoiceLines(List<InvoiceLinesPrepareHandshakeResponse> invoiceLines) {
		this.invoiceLines = invoiceLines;
	}

	public String getInvoiceNumber() {
		return invoiceNumber;
	}

	public void setInvoiceNumber(String invoiceNumber) {
		this.invoiceNumber = invoiceNumber;
	}

	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	public Integer getCurrentStep() {
		return currentStep;
	}

	public void setCurrentStep(Integer currentStep) {
		this.currentStep = currentStep;
	}		
}
