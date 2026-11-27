package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class RegisterInvoiceRequest implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = -942758413181614821L;

	@JsonProperty(value = "signed_company_id")
	@NotNull
	private Integer signedCompanyId;

	@JsonProperty(value = "vendor_code")
	@NotNull
	private String vendorCode;

	@JsonProperty(value = "invoice_no")
	@NotNull
	private String invoiceNumber;

	@JsonProperty("invoice_receive_date")
	@NotNull
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd", timezone = "GMT+8")
	private Date invoiceReceiveDate;

	@JsonProperty("invoice_date")
	@NotNull
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd", timezone = "GMT+8")
	private Date invoiceDate;

	@JsonProperty("payment_due_date")
	@NotNull
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd", timezone = "GMT+8")
	private Date paymentDueDate;

	@JsonProperty("currency")
	@NotNull
	private String currency;

	@JsonProperty("invoice_amt")
	@NotNull
	private BigDecimal invoiceAmt;

	@JsonProperty(value = "invoice_attachment_filename")
	private String fileName;

	@JsonProperty(value = "invoice_attachment_file_content")
	private String file;

	public Integer getSignedCompanyId() {
		return signedCompanyId;
	}

	public void setSignedCompanyId(Integer signedCompanyId) {
		this.signedCompanyId = signedCompanyId;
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

	public Date getInvoiceReceiveDate() {
		return invoiceReceiveDate;
	}

	public void setInvoiceReceiveDate(Date invoiceReceiveDate) {
		this.invoiceReceiveDate = invoiceReceiveDate;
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

	public BigDecimal getInvoiceAmt() {
		return invoiceAmt;
	}

	public void setInvoiceAmt(BigDecimal invoiceAmt) {
		this.invoiceAmt = invoiceAmt;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public String getFile() {
		return file;
	}

	public void setFile(String file) {
		this.file = file;
	}
}
