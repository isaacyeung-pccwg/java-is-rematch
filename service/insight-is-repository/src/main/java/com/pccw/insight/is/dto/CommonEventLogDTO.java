package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.util.Date;


public class CommonEventLogDTO implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 896696358538212489L;
	private Integer id;
	private String docType;
	private String description;
	private String attachment;
    private String originalFile;
	private Date logDate;

	private String logUser;

	private String action;

	/**
	 * @return the id
	 */
	public Integer getId() {
		return id;
	}

	/**
	 * @param id
	 *            the id to set
	 */
	public void setId(Integer id) {
		this.id = id;
	}

	/**
	 * @return the docType
	 */
	public String getDocType() {
		return docType;
	}
	
	/**
	 * @param docType
	 *            the docType to set
	 */
	public void setDocType(String docType) {
		this.docType = docType;
	}

	/**
	 * @return the description
	 */
	public String getDescription() {
		return description;
	}

	/**
	 * @param description
	 *            the description to set
	 */
	public void setDescription(String description) {
		this.description = description;
	}

	/**
	 * @return the attachment
	 */
	public String getAttachment() {
		return attachment;
	}

	/**
	 * @param attachment
	 *            the attachment to set
	 */
	public void setAttachment(String attachment) {
		this.attachment = attachment;
	}

	/**
	 * @return the logDate
	 */
	public Date getLogDate() {
		return logDate;
	}

	/**
	 * @param logDate
	 *            the logDate to set
	 */
	public void setLogDate(Date logDate) {
		this.logDate = logDate;
	}

	/**
	 * @return the logUser
	 */
	public String getLogUser() {
		return logUser;
	}

	/**
	 * @param logUser
	 *            the logUser to set
	 */
	public void setLogUser(String logUser) {
		this.logUser = logUser;
	}

	/**
	 * @return the action
	 */
	public String getAction() {
		return action;
	}

	/**
	 * @param action
	 *            the action to set
	 */
	public void setAction(String action) {
		this.action = action;
	}

	public String getOriginalFile() {
		return originalFile;
	}

	public void setOriginalFile(String originalFile) {
		this.originalFile = originalFile;
	}
	
}
