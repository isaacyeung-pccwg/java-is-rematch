package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class StatusDTO implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -6149134837454382835L;
	
	private String status;

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}
}
