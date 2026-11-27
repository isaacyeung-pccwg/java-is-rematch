package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.List;

import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonProperty;

public class LinkCostItemResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -2983610503773330091L;

	@JsonProperty("cost_item_matching_list ")
	private List<CostItemMatchingResponse> costItemMatchingList;

	public List<CostItemMatchingResponse> getCostItemMatchingList() {
		return costItemMatchingList;
	}

	public void setCostItemMatchingList(List<CostItemMatchingResponse> costItemMatchingList) {
		this.costItemMatchingList = costItemMatchingList;
	}

}
