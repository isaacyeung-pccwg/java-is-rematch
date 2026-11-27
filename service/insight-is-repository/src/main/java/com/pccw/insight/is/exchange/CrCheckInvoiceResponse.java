package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class CrCheckInvoiceResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -7331037260244821121L;
	@JsonProperty("found")
	private Boolean found;

	public Boolean getFound() {
		return found;
	}

	public void setFound(Boolean found) {
		this.found = found;
	}

}
