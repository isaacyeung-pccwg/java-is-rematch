package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class LineItemRequesterListResponse implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -7780363336205779922L;

	
	@JsonProperty("line_item_requester_list")
	private List<LineItemRequesterResponse> lineItemRequesterList;


	public List<LineItemRequesterResponse> getLineItemRequesterList() {
		return lineItemRequesterList;
	}


	public void setLineItemRequesterList(List<LineItemRequesterResponse> lineItemRequesterList) {
		this.lineItemRequesterList = lineItemRequesterList;
	}

}
