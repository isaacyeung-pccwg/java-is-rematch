package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.util.List;

import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.pccw.insight.is.exchange.MatchedCostItemRequest;

public class BatchUpdateCostItemDTO implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = -3475695270252742462L;
	
	private Integer lineItemId;
	
	private List<MatchedCostItemDTO> costItemList;

	public Integer getLineItemId() {
		return lineItemId;
	}

	public void setLineItemId(Integer lineItemId) {
		this.lineItemId = lineItemId;
	}

	public List<MatchedCostItemDTO> getCostItemList() {
		return costItemList;
	}

	public void setCostItemList(List<MatchedCostItemDTO> costItemList) {
		this.costItemList = costItemList;
	}

}
