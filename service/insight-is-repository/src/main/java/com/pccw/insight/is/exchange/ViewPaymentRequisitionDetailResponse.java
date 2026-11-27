package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class ViewPaymentRequisitionDetailResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -4147911858350047548L;
	@JsonProperty("cr_id")
	private Integer crId;

	@JsonProperty("requester_name")
	private String requester;
	@JsonProperty("requester_login_name")
	private String requesterLogin;
	@JsonProperty("req_date")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd", timezone = "GMT+8")

	private Date reqDate;
	@JsonProperty("created_by")
	private String createdBy;
	@JsonProperty("position")
	private String position;
	@JsonProperty("department")
	private String department;
	@JsonProperty("company")
	private String company;
	@JsonProperty("company_code")
	private String companyCode;
	@JsonProperty("urgent_reason")
	private String urgentReason;
	@JsonProperty("local_currency")
	private String localCurrency;
	@JsonProperty("currency")
	private String currency;
	@JsonProperty("rate")
	private Double rate;
	@JsonProperty("purchase_details")
	private List<CrPurchaseDetailsResponse> purchaseDetails;
	@JsonProperty("pay_type")
	private String payType;
	@JsonProperty("invoice_amount")
	private Double invoiceAmount;
	@JsonProperty("cheque_amount")
	private Double chequeAmount;
	@JsonProperty("description")
	private String description;
	@JsonProperty("vendor_name")
	private String vendorName;
	@JsonProperty("vendor_id")
	private Integer vendorId;
	@JsonProperty("payee")
	private String payee;
	@JsonProperty("invoice_no")
	private String invoiceNo;
	@JsonProperty("invoice_no_log")
	private String invoiceNoLog;
	@JsonProperty("invoice_date")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd", timezone = "GMT+8")

	private Date invoiceDate;

	@JsonProperty("offset_details")
	private List<OffsetResponse> offsetDetailsList;
	@JsonProperty("pmt_after_offset")
	private Double pmtAfterOffset;
	@JsonProperty("pay_method")
	private Integer payMethod;
	@JsonProperty("pay_description")
	private String payDescription;
	@JsonProperty("due_date")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd", timezone = "GMT+8")

	private Date dueDate;
	@JsonProperty("attachment")
	private String attachment;
	@JsonProperty("attachment_link")
	private String attachmentLink;
//	@JsonProperty("pmt_reference")
//	private String pmtReference;
	@JsonProperty("checklist_details")
	private List<ChecklistDetailsResponse> checklistDetailsList;
	@JsonProperty("voucher")
	private CrVoucherResponse voucher;
	@JsonProperty("cheque_delivery")
	private ChequeDeliveryResponse chequeDelivery;
	@JsonProperty("verifiers")
	private List<CrVerifierResponse> verifiers;
	@JsonProperty("approvers")
	private List<CrApproverResponse> approvers;
	@JsonProperty("fin_verifier")
	private FinVerifierResponse finVerifier;
	@JsonProperty("fin_approver")
	private FinApproverResponse finApprover;

	@JsonProperty("cfo_approver")
	private CfoApproverResponse cfoApprover;

	@JsonProperty("ceo_approver")
	private CeoApproverResponse ceoApprover;
	@JsonProperty("processor_name")
	private String processorName;
	@JsonProperty("processor_login_name")
	private String processorLoginName;
	@JsonProperty("payment_processor_name")
	private String paymentProcessorName;
	@JsonProperty("payment_processor_login_name")
	private String paymentProcessorLoginName;
	@JsonProperty("process_date")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd", timezone = "GMT+8")

	private Date processDate;
	@JsonProperty("process_status")
	private String processStatus;

	@JsonProperty("form_status")
	private String formStatus;
	@JsonProperty("hold_reason")
	private String holdReason;

	public Integer getCrId() {
		return crId;
	}

	public void setCrId(Integer crId) {
		this.crId = crId;
	}

	public String getRequester() {
		return requester;
	}

	public void setRequester(String requester) {
		this.requester = requester;
	}

	public Date getReqDate() {
		return reqDate;
	}

	public void setReqDate(Date reqDate) {
		this.reqDate = reqDate;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public String getPosition() {
		return position;
	}

	public void setPosition(String position) {
		this.position = position;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public String getCompany() {
		return company;
	}

	public void setCompany(String company) {
		this.company = company;
	}

	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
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

	public Double getRate() {
		return rate;
	}

	public void setRate(Double rate) {
		this.rate = rate;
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

	public String getInvoiceNo() {
		return invoiceNo;
	}

	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}

	public String getInvoiceNoLog() {
		return invoiceNoLog;
	}

	public void setInvoiceNoLog(String invoiceNoLog) {
		this.invoiceNoLog = invoiceNoLog;
	}

	public Date getInvoiceDate() {
		return invoiceDate;
	}

	public void setInvoiceDate(Date invoiceDate) {
		this.invoiceDate = invoiceDate;
	}

	public String getVendorName() {
		return vendorName;
	}

	public void setVendorName(String vendorName) {
		this.vendorName = vendorName;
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

	public List<OffsetResponse> getOffsetDetailsList() {
		return offsetDetailsList;
	}

	public void setOffsetDetailsList(List<OffsetResponse> offsetDetailsList) {
		this.offsetDetailsList = offsetDetailsList;
	}

	public Double getPmtAfterOffset() {
		return pmtAfterOffset;
	}

	public void setPmtAfterOffset(Double pmtAfterOffset) {
		this.pmtAfterOffset = pmtAfterOffset;
	}

	public Integer getPayMethod() {
		return payMethod;
	}

	public void setPayMethod(Integer payMethod) {
		this.payMethod = payMethod;
	}

	public String getPayDescription() {
		return payDescription;
	}

	public void setPayDescription(String payDescription) {
		this.payDescription = payDescription;
	}

	public Date getDueDate() {
		return dueDate;
	}

	public void setDueDate(Date dueDate) {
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

//	public String getPmtReference() {
//		return pmtReference;
//	}
//
//	public void setPmtReference(String pmtReference) {
//		this.pmtReference = pmtReference;
//	}

	public List<ChecklistDetailsResponse> getChecklistDetailsList() {
		return checklistDetailsList;
	}

	public void setChecklistDetailsList(List<ChecklistDetailsResponse> checklistDetailsList) {
		this.checklistDetailsList = checklistDetailsList;
	}

	public String getHoldReason() {
		return holdReason;
	}

	public void setHoldReason(String holdReason) {
		this.holdReason = holdReason;
	}

	public CrVoucherResponse getVoucher() {
		return voucher;
	}

	public void setVoucher(CrVoucherResponse voucher) {
		this.voucher = voucher;
	}

	public ChequeDeliveryResponse getChequeDelivery() {
		return chequeDelivery;
	}

	public void setChequeDelivery(ChequeDeliveryResponse chequeDelivery) {
		this.chequeDelivery = chequeDelivery;
	}

	public List<CrVerifierResponse> getVerifiers() {
		return verifiers;
	}

	public void setVerifiers(List<CrVerifierResponse> verifiers) {
		this.verifiers = verifiers;
	}

	public List<CrApproverResponse> getApprovers() {
		return approvers;
	}

	public void setApprovers(List<CrApproverResponse> approvers) {
		this.approvers = approvers;
	}

	public FinVerifierResponse getFinVerifier() {
		return finVerifier;
	}

	public void setFinVerifier(FinVerifierResponse finVerifier) {
		this.finVerifier = finVerifier;
	}

	public FinApproverResponse getFinApprover() {
		return finApprover;
	}

	public void setFinApprover(FinApproverResponse finApprover) {
		this.finApprover = finApprover;
	}

	public CfoApproverResponse getCfoApprover() {
		return cfoApprover;
	}

	public void setCfoApprover(CfoApproverResponse cfoApprover) {
		this.cfoApprover = cfoApprover;
	}

	public CeoApproverResponse getCeoApprover() {
		return ceoApprover;
	}

	public void setCeoApprover(CeoApproverResponse ceoApprover) {
		this.ceoApprover = ceoApprover;
	}

	public String getProcessorName() {
		return processorName;
	}

	public void setProcessorName(String processorName) {
		this.processorName = processorName;
	}

	public String getProcessorLoginName() {
		return processorLoginName;
	}

	public void setProcessorLoginName(String processorLoginName) {
		this.processorLoginName = processorLoginName;
	}

	public String getPaymentProcessorName() {
		return paymentProcessorName;
	}

	public void setPaymentProcessorName(String paymentProcessorName) {
		this.paymentProcessorName = paymentProcessorName;
	}

	public String getPaymentProcessorLoginName() {
		return paymentProcessorLoginName;
	}

	public void setPaymentProcessorLoginName(String paymentProcessorLoginName) {
		this.paymentProcessorLoginName = paymentProcessorLoginName;
	}

	public String getProcessStatus() {
		return processStatus;
	}

	public void setProcessStatus(String processStatus) {
		this.processStatus = processStatus;
	}

	public Date getProcessDate() {
		return processDate;
	}

	public void setProcessDate(Date processDate) {
		this.processDate = processDate;
	}

	public String getFormStatus() {
		return formStatus;
	}

	public void setFormStatus(String formStatus) {
		this.formStatus = formStatus;
	}

	public List<CrPurchaseDetailsResponse> getPurchaseDetails() {
		return purchaseDetails;
	}

	public void setPurchaseDetails(List<CrPurchaseDetailsResponse> purchaseDetails) {
		this.purchaseDetails = purchaseDetails;
	}

	public String getLocalCurrency() {
		return localCurrency;
	}

	public void setLocalCurrency(String localCurrency) {
		this.localCurrency = localCurrency;
	}

	public String getRequesterLogin() {
		return requesterLogin;
	}

	public void setRequesterLogin(String requesterLogin) {
		this.requesterLogin = requesterLogin;
	}

}
