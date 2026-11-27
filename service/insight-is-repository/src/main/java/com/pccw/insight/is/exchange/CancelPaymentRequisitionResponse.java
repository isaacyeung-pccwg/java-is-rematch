package com.pccw.insight.is.exchange;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonProperty;

public class CancelPaymentRequisitionResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -3962463298115978791L;
	@JsonProperty("id")
	private Integer id;

	public int getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

}
