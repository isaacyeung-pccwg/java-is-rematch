package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class OffsetDetailRequest implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 8251398140638070865L;

	@JsonProperty("offset_amount")

	private Double offsetAmt;

	@JsonProperty("offset_to")
	private String offsetTo;

	public Double getOffsetAmt() {
		return offsetAmt;
	}

	public void setOffsetAmt(Double offsetAmt) {
		this.offsetAmt = offsetAmt;
	}

	public String getOffsetTo() {
		return offsetTo;
	}

	public void setOffsetTo(String offsetTo) {
		this.offsetTo = offsetTo;
	}

}
