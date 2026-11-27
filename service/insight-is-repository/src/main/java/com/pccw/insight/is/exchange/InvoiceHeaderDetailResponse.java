package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class InvoiceHeaderDetailResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 4634760231350598661L;

	@JsonProperty("invoice_id")
	private int invoiceId;

	@JsonProperty("invoice_full_id")
	private String invoiceFullId;

	@JsonProperty("status")
	private String status;
	
	@JsonProperty("creator")
	private String creator;
	
	@JsonProperty("cn_verifier")
	private String cnVerifier;
	
	@JsonProperty("func_verifier")
	private String funcVerifier;
	
	@JsonProperty("payment_processor")
	private String paymentProcessor;
	
	@JsonProperty("voucher_processor")
	private String voucherProcessor;
	
	@JsonProperty("creator_fullname")
	private String creatorFullname;
	
	@JsonProperty("cn_verifier_fullname")
	private String cnVerifierFullname;
	
	@JsonProperty("func_verifier_fullname")
	private String funcVerifierFullname;
	
	@JsonProperty("payment_processor_fullname")
	private String paymentProcessorFullname;
	
	@JsonProperty("voucher_processor_fullname")
	private String voucherProcessorFullname;
	
	@JsonProperty("created_by")
	private String createdBy;
	
	@JsonProperty("created_by_fullname")
	private String createdByFullName;
	
	@JsonProperty("created_at")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
	private Date createdAt;
	@JsonProperty("last_updated_by")
	private String lastUpdatedBy;
	@JsonProperty("last_updated_by_fullname")
	private String lastUpdatedByFullName;
	@JsonProperty("last_updated_at")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
	private Date lastUpdatedAt;
	@JsonProperty("signed_co_id")
	private int signedCoId;
	@JsonProperty("vendor_name")
	private String vendorName;
	@JsonProperty("vendor_code")
	private String vendorCode;
	@JsonProperty("vip_vendor_tag")
	private boolean vipVendorTag;
	@JsonProperty("vendor_name_text")
	private String vendorNameText;
	@JsonProperty("pay_to_code")
	private String payToCode;
	@JsonProperty("payment_code")
	private String paymentCode;
	@JsonProperty("invoice_no")
	private String invoiceNo;
	@JsonProperty("normalized_invoice_no")
	private String normalizedInvoiceNo;
	@JsonProperty("invoice_received_date")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
	private Date invoiceReceivedDate;
	@JsonProperty("invoice_date")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
	private Date invoiceDate;
	@JsonProperty("payment_due_date")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
	private Date paymentDueDate;
	@JsonProperty("currency_code")
	private String currencyCode;
	@JsonProperty("invoice_amt")
	private double invoiceAmt;
	@JsonProperty("invoice_amt_usd")
	private double invoiceAmtUsd;
	@JsonProperty("next_payment_seq")
	private int nextPaymentSeq;
	@JsonProperty("invoice_cur_step")
	private int invoiceCurStep;
	@JsonProperty("charge_company_name")
	private String chargeCompanyName;
	@JsonProperty("payment_flag")
	private String paymentFlag;
	@JsonProperty("payment_flag_code")
	private String paymentFlagCode;
	@JsonProperty("currency_desc")
	private String currencyDesc;
	// @JsonProperty("cn_detail_list")
	// private List<CreditNoteDetailResponse> creditNoteList;
	
	@JsonProperty("total_paid_amount")
	private BigDecimal totalPaidAmount;
	
	@JsonProperty("total_payment_amount")
	private BigDecimal totalPaymentAmount;
	
	@JsonProperty("total_cn_offset_amount")
	private BigDecimal totalCnOffsetAmount;
	
	@JsonProperty("total_withhold_amount")
	private BigDecimal totalWithholdAmount;
	
	@JsonProperty("total_charged_tax_amount")
	private Double totalChargedTaxAmount;
	
	@JsonProperty("total_calculated_tax_amount")
	private Double totalCalculatedTaxAmount;
	
	@JsonProperty("default_gl_code")
	private String defaultGlCode;
	
	@JsonProperty("is_after_tax_msg_cutoff")
	private Boolean isAfterTaxMsgCutOff;
	
	@JsonProperty("matched_count")
	private Integer matchedCount;

	/**
	 * @return the invoiceId
	 */
	public int getInvoiceId() {
		return invoiceId;
	}

	/**
	 * @param invoiceId
	 *            the invoiceId to set
	 */
	public void setInvoiceId(int invoiceId) {
		this.invoiceId = invoiceId;
	}

	/**
	 * @return the invoiceFullId
	 */
	public String getInvoiceFullId() {
		return invoiceFullId;
	}

	/**
	 * @param invoiceFullId
	 *            the invoiceFullId to set
	 */
	public void setInvoiceFullId(String invoiceFullId) {
		this.invoiceFullId = invoiceFullId;
	}

	/**
	 * @return the status
	 */
	public String getStatus() {
		return status;
	}

	/**
	 * @param status
	 *            the status to set
	 */
	public void setStatus(String status) {
		this.status = status;
	}

	/**
	 * @return the creator
	 */
	public String getCreator() {
		return creator;
	}

	/**
	 * @param creator
	 *            the creator to set
	 */
	public void setCreator(String creator) {
		this.creator = creator;
	}

	/**
	 * @return the cnVerifier
	 */
	public String getCnVerifier() {
		return cnVerifier;
	}

	/**
	 * @param cnVerifier
	 *            the cnVerifier to set
	 */
	public void setCnVerifier(String cnVerifier) {
		this.cnVerifier = cnVerifier;
	}

	/**
	 * @return the funcVerifier
	 */
	public String getFuncVerifier() {
		return funcVerifier;
	}

	/**
	 * @param funcVerifier
	 *            the funcVerifier to set
	 */
	public void setFuncVerifier(String funcVerifier) {
		this.funcVerifier = funcVerifier;
	}

	/**
	 * @return the paymentProcessor
	 */
	public String getPaymentProcessor() {
		return paymentProcessor;
	}

	/**
	 * @param paymentProcessor
	 *            the paymentProcessor to set
	 */
	public void setPaymentProcessor(String paymentProcessor) {
		this.paymentProcessor = paymentProcessor;
	}

	/**
	 * @return the voucherProcessor
	 */
	public String getVoucherProcessor() {
		return voucherProcessor;
	}

	/**
	 * @param voucherProcessor
	 *            the voucherProcessor to set
	 */
	public void setVoucherProcessor(String voucherProcessor) {
		this.voucherProcessor = voucherProcessor;
	}

	/**
	 * @return the createdBy
	 */
	public String getCreatedBy() {
		return createdBy;
	}

	/**
	 * @param createdBy
	 *            the createdBy to set
	 */
	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	/**
	 * @return the createdByFullName
	 */
	public String getCreatedByFullName() {
		return createdByFullName;
	}

	/**
	 * @param createdByFullName
	 *            the createdByFullName to set
	 */
	public void setCreatedByFullName(String createdByFullName) {
		this.createdByFullName = createdByFullName;
	}

	/**
	 * @return the createdAt
	 */
	public Date getCreatedAt() {
		return createdAt;
	}

	/**
	 * @param createdAt
	 *            the createdAt to set
	 */
	public void setCreatedAt(Date createdAt) {
		this.createdAt = createdAt;
	}

	/**
	 * @return the lastUpdatedBy
	 */
	public String getLastUpdatedBy() {
		return lastUpdatedBy;
	}

	/**
	 * @param lastUpdatedBy
	 *            the lastUpdatedBy to set
	 */
	public void setLastUpdatedBy(String lastUpdatedBy) {
		this.lastUpdatedBy = lastUpdatedBy;
	}

	/**
	 * @return the lastUpdatedByFullName
	 */
	public String getLastUpdatedByFullName() {
		return lastUpdatedByFullName;
	}

	/**
	 * @param lastUpdatedByFullName
	 *            the lastUpdatedByFullName to set
	 */
	public void setLastUpdatedByFullName(String lastUpdatedByFullName) {
		this.lastUpdatedByFullName = lastUpdatedByFullName;
	}

	/**
	 * @return the lastUpdatedAt
	 */
	public Date getLastUpdatedAt() {
		return lastUpdatedAt;
	}

	/**
	 * @param lastUpdatedAt
	 *            the lastUpdatedAt to set
	 */
	public void setLastUpdatedAt(Date lastUpdatedAt) {
		this.lastUpdatedAt = lastUpdatedAt;
	}

	/**
	 * @return the signedCoId
	 */
	public int getSignedCoId() {
		return signedCoId;
	}

	/**
	 * @param signedCoId
	 *            the signedCoId to set
	 */
	public void setSignedCoId(int signedCoId) {
		this.signedCoId = signedCoId;
	}

	/**
	 * @return the vendorName
	 */
	public String getVendorName() {
		return vendorName;
	}

	/**
	 * @param vendorName
	 *            the vendorName to set
	 */
	public void setVendorName(String vendorName) {
		this.vendorName = vendorName;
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
	 * @return the vipVendorTag
	 */
	public boolean isVipVendorTag() {
		return vipVendorTag;
	}

	/**
	 * @param vipVendorTag
	 *            the vipVendorTag to set
	 */
	public void setVipVendorTag(boolean vipVendorTag) {
		this.vipVendorTag = vipVendorTag;
	}

	/**
	 * @return the vendorNameText
	 */
	public String getVendorNameText() {
		return vendorNameText;
	}

	/**
	 * @param vendorNameText
	 *            the vendorNameText to set
	 */
	public void setVendorNameText(String vendorNameText) {
		this.vendorNameText = vendorNameText;
	}

	/**
	 * @return the payToCode
	 */
	public String getPayToCode() {
		return payToCode;
	}

	/**
	 * @param payToCode
	 *            the payToCode to set
	 */
	public void setPayToCode(String payToCode) {
		this.payToCode = payToCode;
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
	 * @return the invoiceNo
	 */
	public String getInvoiceNo() {
		return invoiceNo;
	}

	/**
	 * @param invoiceNo
	 *            the invoiceNo to set
	 */
	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}

	/**
	 * @return the normalizedInvoiceNo
	 */
	public String getNormalizedInvoiceNo() {
		return normalizedInvoiceNo;
	}

	/**
	 * @param normalizedInvoiceNo
	 *            the normalizedInvoiceNo to set
	 */
	public void setNormalizedInvoiceNo(String normalizedInvoiceNo) {
		this.normalizedInvoiceNo = normalizedInvoiceNo;
	}

	/**
	 * @return the invoiceReceivedDate
	 */
	public Date getInvoiceReceivedDate() {
		return invoiceReceivedDate;
	}

	/**
	 * @param invoiceReceivedDate
	 *            the invoiceReceivedDate to set
	 */
	public void setInvoiceReceivedDate(Date invoiceReceivedDate) {
		this.invoiceReceivedDate = invoiceReceivedDate;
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
	 * @return the paymentDueDate
	 */
	public Date getPaymentDueDate() {
		return paymentDueDate;
	}

	/**
	 * @param paymentDueDate
	 *            the paymentDueDate to set
	 */
	public void setPaymentDueDate(Date paymentDueDate) {
		this.paymentDueDate = paymentDueDate;
	}

	/**
	 * @return the currencyCode
	 */
	public String getCurrencyCode() {
		return currencyCode;
	}

	/**
	 * @param currencyCode
	 *            the currencyCode to set
	 */
	public void setCurrencyCode(String currencyCode) {
		this.currencyCode = currencyCode;
	}

	/**
	 * @return the invoiceAmt
	 */
	public double getInvoiceAmt() {
		return invoiceAmt;
	}

	/**
	 * @param invoiceAmt
	 *            the invoiceAmt to set
	 */
	public void setInvoiceAmt(double invoiceAmt) {
		this.invoiceAmt = invoiceAmt;
	}

	/**
	 * @return the invoiceAmtUsd
	 */
	public double getInvoiceAmtUsd() {
		return invoiceAmtUsd;
	}

	/**
	 * @param invoiceAmtUsd
	 *            the invoiceAmtUsd to set
	 */
	public void setInvoiceAmtUsd(double invoiceAmtUsd) {
		this.invoiceAmtUsd = invoiceAmtUsd;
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
	 * @return the invoiceCurStep
	 */
	public int getInvoiceCurStep() {
		return invoiceCurStep;
	}

	/**
	 * @param invoiceCurStep
	 *            the invoiceCurStep to set
	 */
	public void setInvoiceCurStep(int invoiceCurStep) {
		this.invoiceCurStep = invoiceCurStep;
	}

	/**
	 * @return the chargeCompanyName
	 */
	public String getChargeCompanyName() {
		return chargeCompanyName;
	}

	/**
	 * @param chargeCompanyName
	 *            the chargeCompanyName to set
	 */
	public void setChargeCompanyName(String chargeCompanyName) {
		this.chargeCompanyName = chargeCompanyName;
	}

	/**
	 * @return the paymentFlag
	 */
	public String getPaymentFlag() {
		return paymentFlag;
	}

	/**
	 * @param paymentFlag
	 *            the paymentFlag to set
	 */
	public void setPaymentFlag(String paymentFlag) {
		this.paymentFlag = paymentFlag;
	}

	public String getCreatorFullname() {
		return creatorFullname;
	}

	public void setCreatorFullname(String creatorFullname) {
		this.creatorFullname = creatorFullname;
	}

	public String getCnVerifierFullname() {
		return cnVerifierFullname;
	}

	public void setCnVerifierFullname(String cnVerifierFullname) {
		this.cnVerifierFullname = cnVerifierFullname;
	}

	public String getFuncVerifierFullname() {
		return funcVerifierFullname;
	}

	public void setFuncVerifierFullname(String funcVerifierFullname) {
		this.funcVerifierFullname = funcVerifierFullname;
	}

	public String getPaymentProcessorFullname() {
		return paymentProcessorFullname;
	}

	public void setPaymentProcessorFullname(String paymentProcessorFullname) {
		this.paymentProcessorFullname = paymentProcessorFullname;
	}

	public String getVoucherProcessorFullname() {
		return voucherProcessorFullname;
	}

	public void setVoucherProcessorFullname(String voucherProcessorFullname) {
		this.voucherProcessorFullname = voucherProcessorFullname;
	}

	public String getPaymentFlagCode() {
		return paymentFlagCode;
	}

	public void setPaymentFlagCode(String paymentFlagCode) {
		this.paymentFlagCode = paymentFlagCode;
	}

	public String getCurrencyDesc() {
		return currencyDesc;
	}

	public void setCurrencyDesc(String currencyDesc) {
		this.currencyDesc = currencyDesc;
	}

	public BigDecimal getTotalPaidAmount() {
		return totalPaidAmount;
	}

	public void setTotalPaidAmount(BigDecimal totalPaidAmount) {
		this.totalPaidAmount = totalPaidAmount;
	}

	public BigDecimal getTotalPaymentAmount() {
		return totalPaymentAmount;
	}

	public void setTotalPaymentAmount(BigDecimal totalPaymentAmount) {
		this.totalPaymentAmount = totalPaymentAmount;
	}

	public BigDecimal getTotalCnOffsetAmount() {
		return totalCnOffsetAmount;
	}

	public void setTotalCnOffsetAmount(BigDecimal totalCnOffsetAmount) {
		this.totalCnOffsetAmount = totalCnOffsetAmount;
	}

	public BigDecimal getTotalWithholdAmount() {
		return totalWithholdAmount;
	}

	public void setTotalWithholdAmount(BigDecimal totalWithholdAmount) {
		this.totalWithholdAmount = totalWithholdAmount;
	}

	public Double getTotalChargedTaxAmount() {
		return totalChargedTaxAmount;
	}

	public void setTotalChargedTaxAmount(Double totalChargedTaxAmount) {
		this.totalChargedTaxAmount = totalChargedTaxAmount;
	}

	public Double getTotalCalculatedTaxAmount() {
		return totalCalculatedTaxAmount;
	}

	public void setTotalCalculatedTaxAmount(Double totalCalculatedTaxAmount) {
		this.totalCalculatedTaxAmount = totalCalculatedTaxAmount;
	}

	public String getDefaultGlCode() {
		return defaultGlCode;
	}

	public void setDefaultGlCode(String defaultGlCode) {
		this.defaultGlCode = defaultGlCode;
	}

	public Boolean getIsAfterTaxMsgCutOff() {
		return isAfterTaxMsgCutOff;
	}

	public void setIsAfterTaxMsgCutOff(Boolean isAfterTaxMsgCutOff) {
		this.isAfterTaxMsgCutOff = isAfterTaxMsgCutOff;
	}

	public Integer getMatchedCount() {
		return matchedCount;
	}

	public void setMatchedCount(Integer matchedCount) {
		this.matchedCount = matchedCount;
	}

		

	/*
	 * public List<CreditNoteDetailResponse> getCreditNoteList() { return
	 * creditNoteList; }
	 * 
	 * 
	 * public void setCreditNoteList(List<CreditNoteDetailResponse>
	 * creditNoteList) { this.creditNoteList = creditNoteList; }
	 */
     
}
