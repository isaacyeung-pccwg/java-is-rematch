package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

public class InsertISEventLogDTO implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -2132691443600745457L;
	
	private int invoiceId;
	private String eventType;
	private String eventDetail;
	private String attachmentFilename;
	private String originalFile;
	private String attachmentUploadContent;
	private List<String> emailAddress;
	private String filter1;
	
	public int getInvoiceId() {
		return invoiceId;
	}
	public void setInvoiceId(int invoiceId) {
		this.invoiceId = invoiceId;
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
	public String getFilter1() {
		return filter1;
	}
	public void setFilter1(String filter1) {
		this.filter1 = filter1;
	}
	public String getOriginalFile() {
		return originalFile;
	}
	public void setOriginalFile(String originalFile) {
		this.originalFile = originalFile;
	}
	
}
