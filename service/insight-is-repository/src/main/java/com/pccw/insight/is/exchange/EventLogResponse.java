package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.Date;



import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class EventLogResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1124010043049813580L;
	@JsonProperty("event_id")
	private Integer eventId;
	
	@JsonProperty("ref_id")
	private Integer refId;

	@JsonProperty("event_name")
	private String eventName;

	@JsonProperty("event_type")
	private String eventType;

	@JsonProperty("event_detail")
	private String eventDetail;

	@JsonProperty("original_file")
	private String originalFile;
	
	@JsonProperty("file_attachment_name")
	private String fileAttachmenName;

	@JsonProperty("create_date")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
	private Date createDate;

	@JsonProperty("create_user")
	private String createUser;

	@JsonProperty("email_address")
	private String emailAddress;

	public Integer getEventId() {
		return eventId;
	}

	public void setEventId(Integer eventId) {
		this.eventId = eventId;
	}

	public Integer getRefId() {
		return refId;
	}

	public void setRefId(Integer refId) {
		this.refId = refId;
	}

	public String getEventName() {
		return eventName;
	}

	public void setEventName(String eventName) {
		this.eventName = eventName;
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

	public String getFileAttachmenName() {
		return fileAttachmenName;
	}

	public void setFileAttachmenName(String fileAttachmenName) {
		this.fileAttachmenName = fileAttachmenName;
	}

	public Date getCreateDate() {
		return createDate;
	}

	public void setCreateDate(Date createDate) {
		this.createDate = createDate;
	}

	public String getCreateUser() {
		return createUser;
	}

	public void setCreateUser(String createUser) {
		this.createUser = createUser;
	}

	public String getEmailAddress() {
		return emailAddress;
	}

	public void setEmailAddress(String emailAddress) {
		this.emailAddress = emailAddress;
	}

	public String getOriginalFile() {
		return originalFile;
	}

	public void setOriginalFile(String originalFile) {
		this.originalFile = originalFile;
	}
	
}
