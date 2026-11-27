package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class VerifierChecklistListResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -2763553556554655862L;
	@JsonProperty("checklist")
	private List<VerifierChecklistResponse> checklist;

	public List<VerifierChecklistResponse> getChecklist() {
		return checklist;
	}

	public void setChecklist(List<VerifierChecklistResponse> checklist) {
		this.checklist = checklist;
	}

}
