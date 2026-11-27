package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class SavelPaymentRequisitionListRequest implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = -4281563253465431542L;
	@JsonProperty("cr_id")
	private Integer crId;
	@JsonProperty("request_date")
	@NotNull
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd", timezone = "GMT+8")
	private Date requestDate;
	@JsonProperty(value = "requester")
	@NotNull
	private String requester;
	@JsonProperty(value = "company")
	@NotNull
	private String company;
	@JsonProperty(value = "urgent_reason")

	private String urgentReason;
	@JsonProperty(value = "local_currency")
	@NotNull
	private String localCurrency;
	@JsonProperty(value = "pay_currency")
	@NotNull
	private String payCurrency;
	@JsonProperty(value = "rate")
	@NotNull
	private Double rate;
	@JsonProperty("payment_detail")
	@NotNull
	private List<PaymentDetailsResponse> paymentDetail;
	@JsonProperty(value = "pay_type")
	@NotNull
	private String payType;
	@JsonProperty(value = "invoice_amount")
	@NotNull
	private Double invoiceAmount;
	@JsonProperty(value = "cheque_amount")
	@NotNull
	private Double chequeAmount;
	@JsonProperty(value = "description")
	@NotNull
	private String description;
	@JsonProperty("vendor_id")
	@NotNull
	private Integer vendorId;
	@JsonProperty(value = "payee")

	private String payee;
	@JsonProperty(value = "invoice_no")
	@NotNull
	private String invoiceNo;
	@JsonProperty("invoice_date")
	@NotNull
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd", timezone = "GMT+8")
	private Date invoiceDate;
	@JsonProperty("offset_detail")

	private List<OffsetDetailRequest> offsetDetail;
	@JsonProperty("payment_method")
	@NotNull
	private Integer paymentMethod;
	@JsonProperty(value = "payment_description")
	@NotNull
	private String paymentDescription;
	@JsonProperty("payment_due_date")
	@NotNull
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd", timezone = "GMT+8")
	private Date paymentDueDate;
	@JsonProperty(value = "supporting_doc")
	@NotNull
	private String supportingDoc;
	@JsonProperty(value = "attachment_link")

	private String attachmentLink;
	@JsonProperty("verifiers")
	@NotNull
	private List<ApproverslRequest> verifiers;
	@JsonProperty("approvers")
	@NotNull
	private List<ApproverslRequest> approvers;
	@JsonProperty(value = "fin_verifier")

	private String finVerifier;
	@JsonProperty(value = "fin_approver")

	private String finApprover;
	@JsonProperty(value = "require_cfo_approval")

	private Boolean requireCfoApproval;
	@JsonProperty(value = "cfo_approver_name")

	private String cfoApproverName;
	@JsonProperty(value = "processor")

	private String processor;
	@JsonProperty(value = "payment_processor")

	private String paymentProcessor;

	public Integer getCrId() {
		return crId;
	}

	public void setCrId(Integer crId) {
		this.crId = crId;
	}

	public Date getRequestDate() {
		return requestDate;
	}

	public void setRequestDate(Date requestDate) {
		this.requestDate = requestDate;
	}

	public String getRequester() {
		return requester;
	}

	public void setRequester(String requester) {
		this.requester = requester;
	}

	public String getCompany() {
		return company;
	}

	public void setCompany(String company) {
		this.company = company;
	}

	public String getUrgentReason() {
		return urgentReason;
	}

	public void setUrgentReason(String urgentReason) {
		this.urgentReason = urgentReason;
	}

	public String getLocalCurrency() {
		return localCurrency;
	}

	public void setLocalCurrency(String localCurrency) {
		this.localCurrency = localCurrency;
	}

	public String getPayCurrency() {
		return payCurrency;
	}

	public void setPayCurrency(String payCurrency) {
		this.payCurrency = payCurrency;
	}

	public Double getRate() {
		return rate;
	}

	public void setRate(Double rate) {
		this.rate = rate;
	}

	public List<PaymentDetailsResponse> getPaymentDetail() {
		return paymentDetail;
	}

	public void setPaymentDetail(List<PaymentDetailsResponse> paymentDetail) {
		this.paymentDetail = paymentDetail;
	}

	public String getPayType() {
		return payType;
	}

	public void setPayType(String payType) {
		this.payType = payType;
	}

	public Double getInvoiceAmount() {
		return invoiceAmount;
	}

	public void setInvoiceAmount(Double invoiceAmount) {
		this.invoiceAmount = invoiceAmount;
	}

	public Double getChequeAmount() {
		return chequeAmount;
	}

	public void setChequeAmount(Double chequeAmount) {
		this.chequeAmount = chequeAmount;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Integer getVendorId() {
		return vendorId;
	}

	public void setVendorId(Integer vendorId) {
		this.vendorId = vendorId;
	}

	public String getPayee() {
		return payee;
	}

	public void setPayee(String payee) {
		this.payee = payee;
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

	public List<OffsetDetailRequest> getOffsetDetail() {
		return offsetDetail;
	}

	public void setOffsetDetail(List<OffsetDetailRequest> offsetDetail) {
		this.offsetDetail = offsetDetail;
	}

	public Integer getPaymentMethod() {
		return paymentMethod;
	}

	public void setPaymentMethod(Integer paymentMethod) {
		this.paymentMethod = paymentMethod;
	}

	public String getPaymentDescription() {
		return paymentDescription;
	}

	public void setPaymentDescription(String paymentDescription) {
		this.paymentDescription = paymentDescription;
	}

	public Date getPaymentDueDate() {
		return paymentDueDate;
	}

	public void setPaymentDueDate(Date paymentDueDate) {
		this.paymentDueDate = paymentDueDate;
	}

	public String getSupportingDoc() {
		return supportingDoc;
	}

	public void setSupportingDoc(String supportingDoc) {
		this.supportingDoc = supportingDoc;
	}

	public String getAttachmentLink() {
		return attachmentLink;
	}

	public void setAttachmentLink(String attachmentLink) {
		this.attachmentLink = attachmentLink;
	}

	public List<ApproverslRequest> getVerifiers() {
		return verifiers;
	}

	public void setVerifiers(List<ApproverslRequest> verifiers) {
		this.verifiers = verifiers;
	}

	public List<ApproverslRequest> getApprovers() {
		return approvers;
	}

	public void setApprovers(List<ApproverslRequest> approvers) {
		this.approvers = approvers;
	}

	public String getFinVerifier() {
		return finVerifier;
	}

	public void setFinVerifier(String finVerifier) {
		this.finVerifier = finVerifier;
	}

	public String getFinApprover() {
		return finApprover;
	}

	public void setFinApprover(String finApprover) {
		this.finApprover = finApprover;
	}

	public Boolean getRequireCfoApproval() {
		return requireCfoApproval;
	}

	public void setRequireCfoApproval(Boolean requireCfoApproval) {
		this.requireCfoApproval = requireCfoApproval;
	}

	public String getCfoApproverName() {
		return cfoApproverName;
	}

	public void setCfoApproverName(String cfoApproverName) {
		this.cfoApproverName = cfoApproverName;
	}

	public String getProcessor() {
		return processor;
	}

	public void setProcessor(String processor) {
		this.processor = processor;
	}

	public String getPaymentProcessor() {
		return paymentProcessor;
	}

	public void setPaymentProcessor(String paymentProcessor) {
		this.paymentProcessor = paymentProcessor;
	}
}
