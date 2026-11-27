package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class ISEventLogResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -8006213724722070491L;

	@JsonProperty("id")
	private Integer id;
	
	@JsonProperty("type")
	private String type;
	
	@JsonProperty("type_desc")
	private String typeDesc;
	
	@JsonProperty("detail")
	private String detail;
	
	@JsonProperty("attachment_filename")
	private String attachmentFilename;
	
	@JsonProperty("original_file")
	private String originalFile;
	
	@JsonProperty("attachment_content")
	private String attachmentContent;
	
	@JsonProperty("create_date")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
	private Date createDate;
	
	@JsonProperty("created_by")
	private String createdBy;
	
	@JsonProperty("created_by_fullname")
	private String createdByFullname;
	
	@JsonProperty("email_address")
	private String[] action;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getTypeDesc() {
		return typeDesc;
	}

	public void setTypeDesc(String typeDesc) {
		this.typeDesc = typeDesc;
	}

	public String getDetail() {
		return detail;
	}

	public void setDetail(String detail) {
		this.detail = detail;
	}

	public String getAttachmentFilename() {
		return attachmentFilename;
	}

	public void setAttachmentFilename(String attachmentFilename) {
		this.attachmentFilename = attachmentFilename;
	}

	public String getAttachmentContent() {
		return attachmentContent;
	}

	public void setAttachmentContent(String attachmentContent) {
		this.attachmentContent = attachmentContent;
	}

	public Date getCreateDate() {
		return createDate;
	}

	public void setCreateDate(Date createDate) {
		this.createDate = createDate;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public String getCreatedByFullname() {
		return createdByFullname;
	}

	public void setCreatedByFullname(String createdByFullname) {
		this.createdByFullname = createdByFullname;
	}

	public String[] getAction() {
		return action;
	}

	public void setAction(String[] action) {
		this.action = action;
	}

	public String getOriginalFile() {
		return originalFile;
	}

	public void setOriginalFile(String originalFile) {
		this.originalFile = originalFile;
	}
	
	
}
