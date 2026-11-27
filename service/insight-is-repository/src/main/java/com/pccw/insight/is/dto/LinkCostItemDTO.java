package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.pccw.insight.is.exchange.idRequest;

public class LinkCostItemDTO implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -3651865249186238137L;
	
	@NotNull
	private Integer lineItemId;

	@NotNull
	private List<SelectedIdDTO> costItemList;

	public Integer getLineItemId() {
		return lineItemId;
	}

	public void setLineItemId(Integer lineItemId) {
		this.lineItemId = lineItemId;
	}

	public List<SelectedIdDTO> getCostItemList() {
		return costItemList;
	}

	public void setCostItemList(List<SelectedIdDTO> costItemList) {
		this.costItemList = costItemList;
	}
}
