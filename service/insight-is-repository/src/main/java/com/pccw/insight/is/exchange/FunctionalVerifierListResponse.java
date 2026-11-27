package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class FunctionalVerifierListResponse implements Serializable{

	
	/**
	 * 
	 */
	private static final long serialVersionUID = 6190666739147916498L;
	
	@JsonProperty("functional_verifiers")
	private List<UserCommonResponse> functionalVerifiers;

	public List<UserCommonResponse> getFunctionalVerifiers() {
		return functionalVerifiers;
	}

	public void setFunctionalVerifiers(List<UserCommonResponse> functionalVerifiers) {
		this.functionalVerifiers = functionalVerifiers;
	}

	
	
}
