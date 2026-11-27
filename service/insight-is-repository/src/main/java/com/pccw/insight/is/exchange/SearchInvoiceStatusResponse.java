package com.pccw.insight.is.exchange;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonProperty;

public class SearchInvoiceStatusResponse implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1154020802643970852L;
	
	@JsonProperty("status")
	private String status;
	
	@JsonProperty("count")
	private String count;

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getCount() {
		return count;
	}

	public void setCount(String count) {
		this.count = count;
	}


}
