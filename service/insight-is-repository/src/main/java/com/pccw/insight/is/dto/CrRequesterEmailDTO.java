package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.util.Date;

public class CrRequesterEmailDTO implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 2293042212450644988L;

	private String crRefNo;

	private String type;
	private String requester;
	private String email;

	public String getCrRefNo() {
		return crRefNo;
	}

	public void setCrRefNo(String crRefNo) {
		this.crRefNo = crRefNo;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getRequester() {
		return requester;
	}

	public void setRequester(String requester) {
		this.requester = requester;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

}
