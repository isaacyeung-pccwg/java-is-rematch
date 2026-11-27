package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class LineItemStatusListResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 2580362020576839970L;

	@JsonProperty("invoice_line_item_status_list")
	private List<LineItemStatusResponse> lineItemStatusList;

	public List<LineItemStatusResponse> getLineItemStatusList() {
		return lineItemStatusList;
	}

	public void setLineItemStatusList(List<LineItemStatusResponse> lineItemStatusList) {
		this.lineItemStatusList = lineItemStatusList;
	}

}
