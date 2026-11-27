package com.pccw.insight.is.email.util;

import java.io.Serializable;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class EmailContent implements Serializable {

	private static final long serialVersionUID = -9042514449488112241L;

	@JsonProperty(value = "to")
	private String toEmail;
	@JsonProperty(value = "to_list")
	private List<String> toEmailList;
	@JsonProperty(value = "cc_list")
	private List<String> ccEmailList;
	@JsonProperty(value = "from")
	private String fromEmail;
	@JsonProperty(value = "subject")
	private String subject;
	@JsonProperty(value = "content")
	private String content;
	
	public String getToEmail() {
		return toEmail;
	}
	public void setToEmail(String toEmail) {
		this.toEmail = toEmail;
	}
	public String getFromEmail() {
		return fromEmail;
	}
	public void setFromEmail(String fromEmail) {
		this.fromEmail = fromEmail;
	}
	public String getSubject() {
		return subject;
	}
	public void setSubject(String subject) {
		this.subject = subject;
	}
	public String getContent() {
		return content;
	}
	public void setContent(String content) {
		this.content = content;
	}
	public List<String> getToEmailList() {
		return toEmailList;
	}
	public void setToEmailList(List<String> toEmailList) {
		this.toEmailList = toEmailList;
	}
	public List<String> getCcEmailList() {
		return ccEmailList;
	}
	public void setCcEmailList(List<String> ccEmailList) {
		this.ccEmailList = ccEmailList;
	}
}
