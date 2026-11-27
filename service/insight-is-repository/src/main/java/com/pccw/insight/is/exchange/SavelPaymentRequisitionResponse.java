package com.pccw.insight.is.exchange;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonProperty;

public class SavelPaymentRequisitionResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 7059629943541229006L;
	@JsonProperty("cr_id")
	private Integer crId;

	public Integer getCrId() {
		return crId;
	}

	public void setCrId(Integer crId) {
		this.crId = crId;
	}

}
