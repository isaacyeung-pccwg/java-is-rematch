package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.List;

import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonProperty;

public class InsertISLineItemEventLogRequest implements Serializable {

	private static final long serialVersionUID = 8989457764343415970L;

	@JsonProperty(value = "invoice_lineItem_id")
	@NotNull
	private int invoiceLineItemId;

	@JsonProperty(value = "event_type")
	@NotNull
	private String eventType;

	@JsonProperty(value = "event_detail")
	private String eventDetail;

	@JsonProperty(value = "attachment_filename")
	private String attachmentFilename;

	@JsonProperty(value = "attachment_upload_content")
	private String attachmentUploadContent;

	@JsonProperty(value = "email_address")
	private List<String> emailAddress;

	public int getInvoiceLineItemId() {
		return invoiceLineItemId;
	}

	public void setInvoiceLineItemId(int invoiceLineItemId) {
		this.invoiceLineItemId = invoiceLineItemId;
	}

	public String getEventType() {
		return eventType;
	}

	public void setEventType(String eventType) {
		this.eventType = eventType;
	}

	public String getEventDetail() {
		return eventDetail;
	}

	public void setEventDetail(String eventDetail) {
		this.eventDetail = eventDetail;
	}

	public String getAttachmentFilename() {
		return attachmentFilename;
	}

	public void setAttachmentFilename(String attachmentFilename) {
		this.attachmentFilename = attachmentFilename;
	}

	public String getAttachmentUploadContent() {
		return attachmentUploadContent;
	}

	public void setAttachmentUploadContent(String attachmentUploadContent) {
		this.attachmentUploadContent = attachmentUploadContent;
	}

	public List<String> getEmailAddress() {
		return emailAddress;
	}

	public void setEmailAddress(List<String> emailAddress) {
		this.emailAddress = emailAddress;
	}
}
