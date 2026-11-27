package com.pccw.insight.is.exchange;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonProperty;

public class DeleteInvoiceItemRequest implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -38837937445472640L;
	
	@JsonProperty("item_type")
	private String itemType;
	
	@JsonProperty("item_id")
	private Integer itemId;

	public String getItemType() {
		return itemType;
	}

	public void setItemType(String itemType) {
		this.itemType = itemType;
	}

	public Integer getItemId() {
		return itemId;
	}

	public void setItemId(Integer itemId) {
		this.itemId = itemId;
	}
	
	

	
}
