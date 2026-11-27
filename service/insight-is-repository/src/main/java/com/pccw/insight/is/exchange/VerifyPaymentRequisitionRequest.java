package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class VerifyPaymentRequisitionRequest implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1565777527237982496L;

	@JsonProperty("cr_id")
	private int crId;
	@JsonProperty("currency")
	private String currency;
	@JsonProperty("rate")
	private Double rate;
	@JsonProperty("cheque_amount")
	private Double chequeAmount;
	@JsonProperty("offset_detail")
	private List<OffsetDetailRequest> offsetDetailList;
	@JsonProperty("payment_method")
	private int paymentMethod;
	@JsonProperty("payment_description")
	private String paymentDescription;
	@JsonProperty("payment_after_offset")
	private Double paymentAfterOffset;
	@JsonProperty("supporting_doc_name")
	private String supportDocName;
	@JsonProperty("supporting_doc")
	private String supportDoc;
	@JsonProperty("no_doc_reason")
	private String noDocReason;
	@JsonProperty("attachment_link")
	private String attachmentLink;
	@JsonProperty("Options")
	private List<OptionsRequest> optionList;
	@JsonProperty("verifier_comment")
	private String verifierComment;
	@JsonProperty("approvers")
	private List<ApproverRequest> approverList;
	@JsonProperty("require_cfo_approval")
	private Boolean requiredCfoApproval;
	@JsonProperty("cfo_approver")
	private String cfoApprover;
	@JsonProperty("ceo_approver")
	private String ceoApprover;
	
	
	public int getCrId() {
		return crId;
	}
	public void setCrId(int crId) {
		this.crId = crId;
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
	public List<OffsetDetailRequest> getOffsetDetailList() {
		return offsetDetailList;
	}
	public void setOffsetDetailList(List<OffsetDetailRequest> offsetDetailList) {
		this.offsetDetailList = offsetDetailList;
	}
	public Double getChequeAmount() {
		return chequeAmount;
	}
	public void setChequeAmount(Double chequeAmount) {
		this.chequeAmount = chequeAmount;
	}
	public int getPaymentMethod() {
		return paymentMethod;
	}
	public void setPaymentMethod(int paymentMethod) {
		this.paymentMethod = paymentMethod;
	}
	public String getPaymentDescription() {
		return paymentDescription;
	}
	public void setPaymentDescription(String paymentDescription) {
		this.paymentDescription = paymentDescription;
	}
	public String getSupportDoc() {
		return supportDoc;
	}
	public void setSupportDoc(String supportDoc) {
		this.supportDoc = supportDoc;
	}
	public String getAttachmentLink() {
		return attachmentLink;
	}
	public void setAttachmentLink(String attachmentLink) {
		this.attachmentLink = attachmentLink;
	}
	public List<OptionsRequest> getOptionList() {
		return optionList;
	}
	public void setOptionList(List<OptionsRequest> optionList) {
		this.optionList = optionList;
	}
	public String getVerifierComment() {
		return verifierComment;
	}
	public void setVerifierComment(String verifierComment) {
		this.verifierComment = verifierComment;
	}
	public List<ApproverRequest> getApproverList() {
		return approverList;
	}
	public void setApproverList(List<ApproverRequest> approverList) {
		this.approverList = approverList;
	}
	public Boolean getRequiredCfoApproval() {
		return requiredCfoApproval;
	}
	public void setRequiredCfoApproval(Boolean requiredCfoApproval) {
		this.requiredCfoApproval = requiredCfoApproval;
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
	public String getSupportDocName() {
		return supportDocName;
	}
	public void setSupportDocName(String supportDocName) {
		this.supportDocName = supportDocName;
	}
	public String getNoDocReason() {
		return noDocReason;
	}
	public void setNoDocReason(String noDocReason) {
		this.noDocReason = noDocReason;
	}
	public Double getPaymentAfterOffset() {
		return paymentAfterOffset;
	}
	public void setPaymentAfterOffset(Double paymentAfterOffset) {
		this.paymentAfterOffset = paymentAfterOffset;
	}
}
