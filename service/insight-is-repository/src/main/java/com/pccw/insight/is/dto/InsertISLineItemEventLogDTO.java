package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

public class InsertISLineItemEventLogDTO implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -2132691443600745457L;
	
	private int invoiceLineItemId;
	private String eventType;
	private String eventDetail;
	private String attachmentFilename;
	private String originalFile;
	private String attachmentUploadContent;
	private List<String> emailAddress;
	private int invoiceId;
	private int currentStep;
	private int invoiceLine;
	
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
	public int getInvoiceId() {
		return invoiceId;
	}
	public void setInvoiceId(int invoiceId) {
		this.invoiceId = invoiceId;
	}
	public int getCurrentStep() {
		return currentStep;
	}
	public void setCurrentStep(int currentStep) {
		this.currentStep = currentStep;
	}
	public int getInvoiceLine() {
		return invoiceLine;
	}
	public void setInvoiceLine(int invoiceLine) {
		this.invoiceLine = invoiceLine;
	}
	public String getOriginalFile() {
		return originalFile;
	}
	public void setOriginalFile(String originalFile) {
		this.originalFile = originalFile;
	}
	
}
