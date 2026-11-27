package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class DisputeReasonValidationResponse implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -1272075984466410513L;

	@JsonProperty("id")
	private Integer id;
	
	@JsonProperty("line_no")
	private Integer lineNo;
	
	@JsonProperty("dispute_missing_flag")
	private Boolean disputeMissingFlag;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Integer getLineNo() {
		return lineNo;
	}

	public void setLineNo(Integer lineNo) {
		this.lineNo = lineNo;
	}

	public Boolean getDisputeMissingFlag() {
		return disputeMissingFlag;
	}

	public void setDisputeMissingFlag(Boolean disputeMissingFlag) {
		this.disputeMissingFlag = disputeMissingFlag;
	}
	
}
