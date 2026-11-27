package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class ReceivingMatchInfoSrhRequest implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -5257941746049325201L;

	
	@JsonProperty(value = "costItemId")
	private Long costItemId;
	
	@JsonProperty(value = "matchCiId")
	private Long matchCiId;

	public Long getCostItemId() {
		return costItemId;
	}

	public void setCostItemId(Long costItemId) {
		this.costItemId = costItemId;
	}

	public Long getMatchCiId() {
		return matchCiId;
	}

	public void setMatchCiId(Long matchCiId) {
		this.matchCiId = matchCiId;
	}

	
	
}
