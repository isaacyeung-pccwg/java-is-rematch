package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.List;

import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonProperty;

public class LinkCostItemRequest implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -2983610503773330091L;

	@JsonProperty("line_item_id")
	@NotNull
	private Integer lineItemId;

	@JsonProperty("cost_item_list")
	@NotNull
	private List<SelectedIdRequest> costItemList;

	public Integer getLineItemId() {
		return lineItemId;
	}

	public void setLineItemId(Integer lineItemId) {
		this.lineItemId = lineItemId;
	}

	public List<SelectedIdRequest> getCostItemList() {
		return costItemList;
	}

	public void setCostItemList(List<SelectedIdRequest> costItemList) {
		this.costItemList = costItemList;
	}
}
