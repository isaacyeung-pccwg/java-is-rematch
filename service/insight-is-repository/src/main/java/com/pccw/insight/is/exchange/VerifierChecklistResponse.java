package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class VerifierChecklistResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 6695673234628441419L;

	@JsonProperty("checklist_id")
	private Integer checklistId;

	@JsonProperty("description")
	private String description;

	public Integer getChecklistId() {
		return checklistId;
	}

	public void setChecklistId(Integer checklistId) {
		this.checklistId = checklistId;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

}
