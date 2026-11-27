package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.util.Date;

public class PCEventLogByInvIdDTO implements Serializable{
	

	/**
	 * 
	 */
	private static final long serialVersionUID = -6740329421084759420L;
	
	private Integer id;
    private String levelInd;
    private Integer referenceId;
    private Date logDate;
    private String logUser;
    private String docType;
    private String action;
    private String description;
    
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getLevelInd() {
		return levelInd;
	}
	public void setLevelInd(String levelInd) {
		this.levelInd = levelInd;
	}
	public Integer getReferenceId() {
		return referenceId;
	}
	public void setReferenceId(Integer referenceId) {
		this.referenceId = referenceId;
	}
	public Date getLogDate() {
		return logDate;
	}
	public void setLogDate(Date logDate) {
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
   
}
