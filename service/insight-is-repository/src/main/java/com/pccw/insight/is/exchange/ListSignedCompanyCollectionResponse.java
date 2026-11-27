package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.pccw.insight.is.dto.RegisteredCompanyDTO;

public class ListSignedCompanyCollectionResponse implements Serializable {
	
	private static final long serialVersionUID = -2076196898784977851L;
	
	@JsonProperty("signed_company_list")
	private List<RegisteredCompanyDTO> signedCompanyList;

	public List<RegisteredCompanyDTO> getSignedCompanyList() {
		return signedCompanyList;
	}

	public void setSignedCompanyList(List<RegisteredCompanyDTO> signedCompanyList) {
		this.signedCompanyList = signedCompanyList;
	}

}