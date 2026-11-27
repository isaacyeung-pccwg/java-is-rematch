package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class SignedCompanyDefaultValueListResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 8087617296173449362L;
	@JsonProperty("default_value_list")
	private List<SignedCompanyDefaultValueResponse> defaultValueList;

	public List<SignedCompanyDefaultValueResponse> getDefaultValueList() {
		return defaultValueList;
	}

	public void setDefaultValueList(List<SignedCompanyDefaultValueResponse> defaultValueList) {
		this.defaultValueList = defaultValueList;
	}

}
