package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class CreateInvoiceRequest implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 8211519282929187837L;

	@JsonProperty("signed_company_id")
	private int signedCompanyId;

	@JsonProperty("vendor_code")
	private String vendorCode;

	@JsonProperty("invoice_no")
	private String invoiceNo;

	@JsonProperty("normalized_invoice_no")
	private String normalizedInvoiceNo;

	@JsonProperty("receive_date")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
	private Date receiveDate;

	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
	@JsonProperty("invoice_date")
	private Date invoiceDate;
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
	@JsonProperty("payment_due_date")
	private Date paymentDueDate;

	@JsonProperty("currency")
	private String currency;

	@JsonProperty("invoice_amt")
	private Double invoiceAmt;

	@JsonProperty("other_signed_company")
	private String otherSignedCompany;

	@JsonProperty("pay_to_code")
	private String payToCode;

	@JsonProperty("payment_code")
	private String paymentCode;

	@JsonProperty("netting_flag")
	private String nettingFlag;

	@JsonProperty("cn_verifier")
	private String cnVerifier;

	@JsonProperty("functional_verifier")
	private String functionalVerifier;

	@JsonProperty("payment_processor")
	private String paymentProcessor;

	@JsonProperty("voucher_processor")
	private String voucherProcessor;
	
	@JsonProperty("event_log_list")
	private List<InsertISEventLogRequest> eventLogList;
	
	@JsonProperty("invoice_status")  
	private String invoiceStatus;    //Added by Alan Ko

	public int getSignedCompanyId() {
		return signedCompanyId;
	}

	public void setSignedCompanyId(int signedCompanyId) {
		this.signedCompanyId = signedCompanyId;
	}

	public String getVendorCode() {
		return vendorCode;
	}

	public void setVendorCode(String vendorCode) {
		this.vendorCode = vendorCode;
	}

	public String getInvoiceNo() {
		return invoiceNo;
	}

	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}

	public String getNormalizedInvoiceNo() {
		return normalizedInvoiceNo;
	}

	public void setNormalizedInvoiceNo(String normalizedInvoiceNo) {
		this.normalizedInvoiceNo = normalizedInvoiceNo;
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

	public Double getInvoiceAmt() {
		return invoiceAmt;
	}

	public void setInvoiceAmt(Double invoiceAmt) {
		this.invoiceAmt = invoiceAmt;
	}

	public String getOtherSignedCompany() {
		return otherSignedCompany;
	}

	public void setOtherSignedCompany(String otherSignedCompany) {
		this.otherSignedCompany = otherSignedCompany;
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

	public String getNettingFlag() {
		return nettingFlag;
	}

	public void setNettingFlag(String nettingFlag) {
		this.nettingFlag = nettingFlag;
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
	
	public List<InsertISEventLogRequest> getEventLogList() {
		return eventLogList;
	}

	public void setEventLogList(List<InsertISEventLogRequest> eventLogList) {
		this.eventLogList = eventLogList;
	}

	public String getInvoiceStatus() {
		return invoiceStatus;
	}

	public void setInvoiceStatus(String invoiceStatus) {
		this.invoiceStatus = invoiceStatus;
	}

	
}
