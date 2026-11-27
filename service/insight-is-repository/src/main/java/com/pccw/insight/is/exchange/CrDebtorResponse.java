package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class CrDebtorResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 6032118912148734090L;

	@JsonProperty("id")
	private Integer id;

	@JsonProperty("company_name")
	private String companyName;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

}
