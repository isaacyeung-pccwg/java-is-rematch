package com.pccw.insight.is.exchange;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonProperty;

public class CrStatusResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1515391160805811148L;
	@JsonProperty("status")
	private String status;
	@JsonProperty("count")
	private Integer count;

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Integer getCount() {
		return count;
	}

	public void setCount(Integer count) {
		this.count = count;
	}

}
