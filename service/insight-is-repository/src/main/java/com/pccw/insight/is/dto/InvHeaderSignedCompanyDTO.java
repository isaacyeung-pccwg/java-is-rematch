package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class InvHeaderSignedCompanyDTO implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -6149134837454382835L;
	
	private String id;
	
	private String name;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	
}
