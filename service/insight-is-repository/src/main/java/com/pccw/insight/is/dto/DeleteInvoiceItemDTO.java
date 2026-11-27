package com.pccw.insight.is.dto;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonProperty;

public class DeleteInvoiceItemDTO implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -38837937445472640L;
	
	private String itemType;
	
	private Integer itemId;
	
	public DeleteInvoiceItemDTO() {
		
	}
	
	public DeleteInvoiceItemDTO(String itemType, Integer itemId) {
		this.itemType = itemType;
		this.itemId = itemId;
	}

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
