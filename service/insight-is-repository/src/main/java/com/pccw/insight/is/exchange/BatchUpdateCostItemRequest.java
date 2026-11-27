package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.List;

import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonProperty;

public class BatchUpdateCostItemRequest implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 674409801589450167L;
	
	@JsonProperty(value = "line_item_id")
	@NotNull
	private Integer lineItemId;
	
	@JsonProperty(value = "cost_item_list")
	@NotNull
	private List<MatchedCostItemRequest> costItemList;

	public Integer getLineItemId() {
		return lineItemId;
	}

	public void setLineItemId(Integer lineItemId) {
		this.lineItemId = lineItemId;
	}

	public List<MatchedCostItemRequest> getCostItemList() {
		return costItemList;
	}

	public void setCostItemList(List<MatchedCostItemRequest> costItemList) {
		this.costItemList = costItemList;
	}

	
}