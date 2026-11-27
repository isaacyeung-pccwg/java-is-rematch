package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class SignedCompanyRequest implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 6838671292543827771L;

	@JsonProperty("name")
	private String name;
	
	@JsonProperty("id")
	private String id;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	

}
