package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class SignedCompanyListResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -6149134837454382835L;
	
	@JsonProperty("signed_company")
	private List<SignedCompanyResponse> signedCompanyList;

	public List<SignedCompanyResponse> getSignedCompanyList() {
		return signedCompanyList;
	}

	public void setSignedCompanyList(List<SignedCompanyResponse> signedCompanyList) {
		this.signedCompanyList = signedCompanyList;
	}
	
	public void addSignedCompnay(SignedCompanyResponse signedCompanyResponse) {
		if (this.signedCompanyList == null) {
			this.signedCompanyList = new ArrayList<SignedCompanyResponse>();
		}
		
		this.signedCompanyList.add(signedCompanyResponse);
	}
}
