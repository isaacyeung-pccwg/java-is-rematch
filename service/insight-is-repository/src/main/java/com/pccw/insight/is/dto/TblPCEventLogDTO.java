package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.sql.Timestamp;

public class TblPCEventLogDTO implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 6966980129784529240L;
	private int id;
	private String levelInd;
	private int referenceID;
	private Timestamp logDate;
	private String logUser;
	private String docType;
	private String action;
	private String description;
	private String attachment;
	private String originalFile;
	private String filter1;
	private int hidden;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getLevelInd() {
		return levelInd;
	}

	public void setLevelInd(String levelInd) {
		this.levelInd = levelInd;
	}

	public int getReferenceID() {
		return referenceID;
	}

	public void setReferenceID(int referenceID) {
		this.referenceID = referenceID;
	}

	public Timestamp getLogDate() {
		return logDate;
	}

	public void setLogDate(Timestamp logDate) {
		this.logDate = logDate;
	}

	public String getLogUser() {
		return logUser;
	}

	public void setLogUser(String logUser) {
		this.logUser = logUser;
	}

	public String getDocType() {
		return docType;
	}

	public void setDocType(String docType) {
		this.docType = docType;
	}

	public String getAction() {
		return action;
	}

	public void setAction(String action) {
		this.action = action;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getAttachment() {
		return attachment;
	}

	public void setAttachment(String attachment) {
		this.attachment = attachment;
	}

	public String getOriginalFile() {
		return originalFile;
	}

	public void setOriginalFile(String originalFile) {
		this.originalFile = originalFile;
	}

	public String getFilter1() {
		return filter1;
	}

	public void setFilter1(String filter1) {
		this.filter1 = filter1;
	}

	public int getHidden() {
		return hidden;
	}

	public void setHidden(int hidden) {
		this.hidden = hidden;
	}

	@Override
	public String toString() {
		return "TblPCEventLogDTO [id=" + id + ", levelInd=" + levelInd + ", referenceID=" + referenceID + ", logDate="
				+ logDate + ", logUser=" + logUser + ", docType=" + docType + ", action=" + action + ", description="
				+ description + ", attachment=" + attachment + ", originalFile=" + originalFile + ", filter1=" + filter1
				+ ", hidden=" + hidden + "]";
	}
}
