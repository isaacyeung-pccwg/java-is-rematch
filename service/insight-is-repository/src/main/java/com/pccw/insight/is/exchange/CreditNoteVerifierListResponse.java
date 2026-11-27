package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class CreditNoteVerifierListResponse implements Serializable{

	
	/**
	 * 
	 */
	private static final long serialVersionUID = 6190666739147916498L;
	
	@JsonProperty("credit_note_verifiers")
	private List<UserCommonResponse> creditNoteVerifiers;

	public List<UserCommonResponse> getCreditNoteVerifiers() {
		return creditNoteVerifiers;
	}

	public void setCreditNoteVerifiers(List<UserCommonResponse> creditNoteVerifiers) {
		this.creditNoteVerifiers = creditNoteVerifiers;
	}
	
}
