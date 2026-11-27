package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class UpdateInvoiceHeaderRequest implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -4386495402625270867L;

	@JsonProperty("invoice_id")
	@NotNull
	private Integer invoiceId;
	
	@JsonProperty("vendor_code")
	private String vendorCode;

	@JsonProperty("invoice_no")
	@NotNull
	private String invoiceNumber;

	@JsonProperty("receive_date")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
	private Date receiveDate;

	@JsonProperty("invoice_date")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
	private Date invoiceDate;

	@JsonProperty("payment_due_date")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
	private Date paymentDueDate;

	@JsonProperty("currency")
	private String currency;

	@JsonProperty("invoice_amount")
	private BigDecimal invoiceAmount;
	
	@JsonProperty("signed_company")
	private SignedCompanyRequest signedCompany;
	
	@JsonProperty("pay_to_code")
	private String payToCode;
	
	@JsonProperty("payment_code")
	private String paymentCode;
	
	@JsonProperty("payment_flag")
	@NotNull
	private String paymentFlag;
	
	@JsonProperty("cn_verifier")
	@NotNull
	private String cnVerifier;
	
	@JsonProperty("functional_verifier")
	@NotNull
	private String functionalVerifier;
	
	@JsonProperty("payment_processor")
	@NotNull
	private String paymentProcessor;
	
	@JsonProperty("voucher_processor")
	@NotNull
	private String voucherProcessor;
	

	public Integer getInvoiceId() {
		return invoiceId;
	}

	public void setInvoiceId(Integer invoiceId) {
		this.invoiceId = invoiceId;
	}

	public String getVendorCode() {
		return vendorCode;
	}

	public void setVendorCode(String vendorCode) {
		this.vendorCode = vendorCode;
	}

	public String getInvoiceNumber() {
		return invoiceNumber;
	}

	public void setInvoiceNumber(String invoiceNumber) {
		this.invoiceNumber = invoiceNumber;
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

	public BigDecimal getInvoiceAmount() {
		return invoiceAmount;
	}

	public void setInvoiceAmount(BigDecimal invoiceAmount) {
		this.invoiceAmount = invoiceAmount;
	}

	public SignedCompanyRequest getSignedCompany() {
		return signedCompany;
	}

	public void setSignedCompany(SignedCompanyRequest signedCompany) {
		this.signedCompany = signedCompany;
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

	public String getPaymentFlag() {
		return paymentFlag;
	}

	public void setPaymentFlag(String paymentFlag) {
		this.paymentFlag = paymentFlag;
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

}
