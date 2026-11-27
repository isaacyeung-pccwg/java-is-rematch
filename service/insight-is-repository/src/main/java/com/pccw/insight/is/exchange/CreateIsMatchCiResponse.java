package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class CreateIsMatchCiResponse implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 415807755700332005L;

	@JsonProperty("rematchableAmt")
	private BigDecimal rematchableAmt;
	
	@JsonProperty("rematchableAmtUsd")
	private BigDecimal rematchableAmtUsd;
	
	@JsonProperty("remainingRematchAmt")
	private BigDecimal remainingRematchAmt;
	
	@JsonProperty("remainingRematchAmtUsd")
	private BigDecimal remainingRematchAmtUsd;
	
	@JsonProperty("line_status_in_db")
	private String lineStatusInDb;
	
	@JsonProperty("errorMsg")
	private String errorMsg;

	
	public String getErrorMsg() {
		return errorMsg;
	}

	public void setErrorMsg(String errorMsg) {
		this.errorMsg = errorMsg;
	}

	public BigDecimal getRematchableAmt() {
		return rematchableAmt;
	}

	public void setRematchableAmt(BigDecimal rematchableAmt) {
		this.rematchableAmt = rematchableAmt;
	}

	public BigDecimal getRematchableAmtUsd() {
		return rematchableAmtUsd;
	}

	public void setRematchableAmtUsd(BigDecimal rematchableAmtUsd) {
		this.rematchableAmtUsd = rematchableAmtUsd;
	}

	public BigDecimal getRemainingRematchAmt() {
		return remainingRematchAmt;
	}

	public void setRemainingRematchAmt(BigDecimal remainingRematchAmt) {
		this.remainingRematchAmt = remainingRematchAmt;
	}

	public BigDecimal getRemainingRematchAmtUsd() {
		return remainingRematchAmtUsd;
	}

	public void setRemainingRematchAmtUsd(BigDecimal remainingRematchAmtUsd) {
		this.remainingRematchAmtUsd = remainingRematchAmtUsd;
	}

	public String getLineStatusInDb() {
		return lineStatusInDb;
	}

	public void setLineStatusInDb(String lineStatusInDb) {
		this.lineStatusInDb = lineStatusInDb;
	}
	
	
	

}
