package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class FinVerifierResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -7358469142551438722L;
	@JsonProperty("name")
	private String name;
	@JsonProperty("login_name")
	private String loginName;
	@JsonProperty("status")
	private String status;

	@JsonProperty("verified_date")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd", timezone = "GMT+8")

	private Date verifiedDate;
	@JsonProperty("attachment")
	private String attachment;
	@JsonProperty("attachment_link")
	private String attachmentLink;
	@JsonProperty("no_doc_reason")
	private String noDocReason;
	@JsonProperty("comment")
	private String comment;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getLoginName() {
		return loginName;
	}

	public void setLoginName(String loginName) {
		this.loginName = loginName;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Date getVerifiedDate() {
		return verifiedDate;
	}

	public void setVerifiedDate(Date verifiedDate) {
		this.verifiedDate = verifiedDate;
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

	public String getNoDocReason() {
		return noDocReason;
	}

	public void setNoDocReason(String noDocReason) {
		this.noDocReason = noDocReason;
	}

	public String getComment() {
		return comment;
	}

	public void setComment(String comment) {
		this.comment = comment;
	}
}
