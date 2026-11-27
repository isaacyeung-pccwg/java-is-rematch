package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class SignedCompanyResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -6149134837454382835L;
	
	@JsonProperty("company_id")
	private Integer companyId;
	
	@JsonProperty("company_name")
	private String companyName;

	@JsonProperty("database_name")
	private String databaseName;

	public Integer getCompanyId() {
		return companyId;
	}

	public void setCompanyId(Integer companyId) {
		this.companyId = companyId;
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public String getDatabaseName() {
		return databaseName;
	}

	public void setDatabaseName(String databaseName) {
		this.databaseName = databaseName;
	}

}
