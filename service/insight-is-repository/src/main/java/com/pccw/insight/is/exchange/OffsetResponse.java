package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class OffsetResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -1702403485355810528L;

	@JsonProperty("offset_amt")

	private Double offsetAmt;

	@JsonProperty(value = "co_name")
	private String coName;

	public Double getOffsetAmt() {
		return offsetAmt;
	}

	public void setOffsetAmt(Double offsetAmt) {
		this.offsetAmt = offsetAmt;
	}

	public String getCoName() {
		return coName;
	}

	public void setCoName(String coName) {
		this.coName = coName;
	}

}
