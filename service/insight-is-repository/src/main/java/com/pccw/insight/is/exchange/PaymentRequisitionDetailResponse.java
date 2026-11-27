package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class PaymentRequisitionDetailResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -1591848678194597131L;
	@JsonProperty("id")
	private Integer id;
	@JsonProperty("cr_ref")
	private String crRef;
	@JsonProperty("requester_info")
	private List<RequesterInfoResponse> requesterInfoList;
	@JsonProperty("approver")
	private List<ApproverResponse> approverList;
	@JsonProperty("fin_approver")
	private String financeApprover;
	@JsonProperty("cfo_approver")
	private String cfoApprover;
	@JsonProperty("ceo_approver")
	private String ceoApprover;
	@JsonProperty("verifier")
	private List<VerifierResponse> verifierList;
	@JsonProperty("fin_verifier")
	private String financeVerifier;
	@JsonProperty("processor")
	private List<ProcessorResponse> processorList;
	@JsonProperty("created_by")
	private String createdBy;
	@JsonProperty("requester")
	private String requester;
	@JsonProperty("request_date")
	private String requestDate;
	@JsonProperty("company_entity")
	private String companyEntity;
	@JsonProperty("region_code")
	private String regionCode;
	@JsonProperty("urgent_reason")
	private String urgentReason;
	@JsonProperty("currency")
	private String currency;
	@JsonProperty("pay_type")
	private String payType;
	@JsonProperty("invoice_no")
	private int invoiceNo;
	@JsonProperty("invoice_date")
	private String invoiceDate;
	@JsonProperty("invoice_amount")
	private Double invoiceAmount;
	@JsonProperty("cheque_amount")
	private Double chequeAmount;
	@JsonProperty("description")
	private String description;
	@JsonProperty("vendor_id")
	private int vendorId;
	@JsonProperty("payee")
	private String payee;
	@JsonProperty("pay_method")
	private String payMethod;
	@JsonProperty("pay_description")
	private String payDescription;
	@JsonProperty("due_date")
	private String dueDate;
	@JsonProperty("attachment")
	private String attachment;
	@JsonProperty("attachment_link")
	private String attachmentLink;
	@JsonProperty("hold_reason")
	private String holdReason;
	@JsonProperty("payment_details")
	private List<PaymentDetailsResponse> paymentDetailsList;
	@JsonProperty("total_amount")
	private Double totalAmount;
	@JsonProperty("offset_details")
	private List<OffsetDetailsResponse> offsetDetailsList;
	
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getCrRef() {
		return crRef;
	}
	public void setCrRef(String crRef) {
		this.crRef = crRef;
	}
	public List<RequesterInfoResponse> getRequesterInfoList() {
		return requesterInfoList;
	}
	public void setRequesterInfoList(List<RequesterInfoResponse> requesterInfoList) {
		this.requesterInfoList = requesterInfoList;
	}
	public List<ApproverResponse> getApproverList() {
		return approverList;
	}
	public void setApproverList(List<ApproverResponse> approverList) {
		this.approverList = approverList;
	}
	public String getFinanceApprover() {
		return financeApprover;
	}
	public void setFinanceApprover(String financeApprover) {
		this.financeApprover = financeApprover;
	}
	public String getCfoApprover() {
		return cfoApprover;
	}
	public void setCfoApprover(String cfoApprover) {
		this.cfoApprover = cfoApprover;
	}
	public String getCeoApprover() {
		return ceoApprover;
	}
	public void setCeoApprover(String ceoApprover) {
		this.ceoApprover = ceoApprover;
	}
	public List<VerifierResponse> getVerifierList() {
		return verifierList;
	}
	public void setVerifierList(List<VerifierResponse> verifierList) {
		this.verifierList = verifierList;
	}
	public String getFinanceVerifier() {
		return financeVerifier;
	}
	public void setFinanceVerifier(String financeVerifier) {
		this.financeVerifier = financeVerifier;
	}
	public List<ProcessorResponse> getProcessorList() {
		return processorList;
	}
	public void setProcessorList(List<ProcessorResponse> processorList) {
		this.processorList = processorList;
	}
	public String getCreatedBy() {
		return createdBy;
	}
	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}
	public String getRequester() {
		return requester;
	}
	public void setRequester(String requester) {
		this.requester = requester;
	}
	public String getRequestDate() {
		return requestDate;
	}
	public void setRequestDate(String requestDate) {
		this.requestDate = requestDate;
	}
	public String getCompanyEntity() {
		return companyEntity;
	}
	public void setCompanyEntity(String companyEntity) {
		this.companyEntity = companyEntity;
	}
	public String getRegionCode() {
		return regionCode;
	}
	public void setRegionCode(String regionCode) {
		this.regionCode = regionCode;
	}
	public String getUrgentReason() {
		return urgentReason;
	}
	public void setUrgentReason(String urgentReason) {
		this.urgentReason = urgentReason;
	}
	public String getCurrency() {
		return currency;
	}
	public void setCurrency(String currency) {
		this.currency = currency;
	}
	public String getPayType() {
		return payType;
	}
	public void setPayType(String payType) {
		this.payType = payType;
	}
	public int getInvoiceNo() {
		return invoiceNo;
	}
	public void setInvoiceNo(int invoiceNo) {
		this.invoiceNo = invoiceNo;
	}
	public String getInvoiceDate() {
		return invoiceDate;
	}
	public void setInvoiceDate(String invoiceDate) {
		this.invoiceDate = invoiceDate;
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
	public int getVendorId() {
		return vendorId;
	}
	public void setVendorId(int vendorId) {
		this.vendorId = vendorId;
	}
	public String getPayee() {
		return payee;
	}
	public void setPayee(String payee) {
		this.payee = payee;
	}
	public String getPayMethod() {
		return payMethod;
	}
	public void setPayMethod(String payMethod) {
		this.payMethod = payMethod;
	}
	public String getPayDescription() {
		return payDescription;
	}
	public void setPayDescription(String payDescription) {
		this.payDescription = payDescription;
	}
	public String getDueDate() {
		return dueDate;
	}
	public void setDueDate(String dueDate) {
		this.dueDate = dueDate;
	}
	public String getAttachment() {
		return attachment;
	}
	public void setAttachment(String attachment) {
		this.attachment = attachment;
	}
	public String getAttachmentLink() {
		return attachmentLink;
	}
	public void setAttachmentLink(String attachmentLink) {
		this.attachmentLink = attachmentLink;
	}
	public String getHoldReason() {
		return holdReason;
	}
	public void setHoldReason(String holdReason) {
		this.holdReason = holdReason;
	}
	public List<PaymentDetailsResponse> getPaymentDetailsList() {
		return paymentDetailsList;
	}
	public void setPaymentDetailsList(List<PaymentDetailsResponse> paymentDetailsList) {
		this.paymentDetailsList = paymentDetailsList;
	}
	public Double getTotalAmount() {
		return totalAmount;
	}
	public void setTotalAmount(Double totalAmount) {
		this.totalAmount = totalAmount;
	}
	public List<OffsetDetailsResponse> getOffsetDetailsList() {
		return offsetDetailsList;
	}
	public void setOffsetDetailsList(List<OffsetDetailsResponse> offsetDetailsList) {
		this.offsetDetailsList = offsetDetailsList;
	}
	
}
