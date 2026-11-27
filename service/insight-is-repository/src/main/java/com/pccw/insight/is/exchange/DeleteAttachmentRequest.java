package com.pccw.insight.is.exchange;

import java.io.Serializable;
import com.fasterxml.jackson.annotation.JsonProperty;

public class DeleteAttachmentRequest implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@JsonProperty("cr_id")
	private int crId;
	@JsonProperty("file_name")
	private String fileName;
	@JsonProperty("att_type")
	private String attachmentType;
	public int getCrId() {
		return crId;
	}
	public void setCrId(int crId) {
		this.crId = crId;
	}
	public String getFileName() {
		return fileName;
	}
	public void setFileName(String fileName) {
		this.fileName = fileName;
	}
	public String getAttachmentType() {
		return attachmentType;
	}
	public void setAttachmentType(String attachmentType) {
		this.attachmentType = attachmentType;
	}
	
}
