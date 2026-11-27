package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class CrVerifierInfoListResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -287089882636234296L;
	@JsonProperty("verifier")
	private List<CrVerifierInfoResponse> verifier;

	public List<CrVerifierInfoResponse> getVerifier() {
		return verifier;
	}

	public void setVerifier(List<CrVerifierInfoResponse> verifier) {
		this.verifier = verifier;
	}

}
