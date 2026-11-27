package com.pccw.insight.is.exchange;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonProperty;

public class SubmitPaymentRequisitionResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -4641831207414765886L;
	@JsonProperty("id")
	private Integer id;

	public int getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

}
