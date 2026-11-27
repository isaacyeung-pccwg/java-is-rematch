package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class CreateLineItemListResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 7923718313403180539L;
	@JsonProperty("line_item_list")
	private List<CreateLineItemResponse> lineItemList;

	/**
	 * @return the lineItemList
	 */
	public List<CreateLineItemResponse> getLineItemList() {
		return lineItemList;
	}

	/**
	 * @param lineItemList
	 *            the lineItemList to set
	 */
	public void setLineItemList(List<CreateLineItemResponse> lineItemList) {
		this.lineItemList = lineItemList;
	}

}
