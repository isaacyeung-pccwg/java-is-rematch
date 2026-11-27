package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class CostItemMatchingResponse implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = 6123233705154316500L;
	
	@JsonProperty("cost_item_matching_id")
	private Integer costItemMatchingId;

	@JsonProperty("cost_item_id")
	private Integer costItemID;

	public Integer getCostItemMatchingId() {
		return costItemMatchingId;
	}

	public void setCostItemMatchingId(Integer costItemMatchingId) {
		this.costItemMatchingId = costItemMatchingId;
	}

	public Integer getCostItemID() {
		return costItemID;
	}

	public void setCostItemID(Integer costItemID) {
		this.costItemID = costItemID;
	}	
}
