package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.util.Date;

public class UserCrPrivilegesDTO implements Serializable {

	
	/**
	 * 
	 */
	private static final long serialVersionUID = -6228912289273205900L;
	private Integer id;
	private Boolean creator;
	private Boolean requester;
	private Boolean verifier;
	private Boolean finVerifier;
	private Boolean user;
	private Boolean approver;
	private Boolean finApprover;
	private Boolean cfoApprover;
	private Boolean ceoApprover;
	private Boolean processor;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Boolean getVerifier() {
		return verifier;
	}

	public void setVerifier(Boolean verifier) {
		this.verifier = verifier;
	}

	public Boolean getFinVerifier() {
		return finVerifier;
	}

	public void setFinVerifier(Boolean finVerifier) {
		this.finVerifier = finVerifier;
	}

	public Boolean getUser() {
		return user;
	}

	public void setUser(Boolean user) {
		this.user = user;
	}

	public Boolean getApprover() {
		return approver;
	}

	public void setApprover(Boolean approver) {
		this.approver = approver;
	}

	public Boolean getFinApprover() {
		return finApprover;
	}

	public void setFinApprover(Boolean finApprover) {
		this.finApprover = finApprover;
	}

	public Boolean getCfoApprover() {
		return cfoApprover;
	}

	public void setCfoApprover(Boolean cfoApprover) {
		this.cfoApprover = cfoApprover;
	}

	public Boolean getCeoApprover() {
		return ceoApprover;
	}

	public void setCeoApprover(Boolean ceoApprover) {
		this.ceoApprover = ceoApprover;
	}

	public Boolean getProcessor() {
		return processor;
	}

	public void setProcessor(Boolean processor) {
		this.processor = processor;
	}

	public Boolean getCreator() {
		return creator;
	}

	public void setCreator(Boolean creator) {
		this.creator = creator;
	}

	public Boolean getRequester() {
		return requester;
	}

	public void setRequester(Boolean requester) {
		this.requester = requester;
	}
}
