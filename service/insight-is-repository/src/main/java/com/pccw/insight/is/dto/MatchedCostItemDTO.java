package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.pccw.insight.is.exchange.MatchedCostItemReceivingRequest;
import com.pccw.insight.is.exchange.MatchedCostItemRequest;

public class MatchedCostItemDTO implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = -3475695270252742462L;
	
	private Integer costItemMatchingId;
	
	private BigDecimal quantity;
	
	private BigDecimal amount;

	private List<MatchReceiptDTO> receivingList;

	public Integer getCostItemMatchingId() {
		return costItemMatchingId;
	}

	public void setCostItemMatchingId(Integer costItemMatchingId) {
		this.costItemMatchingId = costItemMatchingId;
	}

	public BigDecimal getQuantity() {
		return quantity;
	}

	public void setQuantity(BigDecimal quantity) {
		this.quantity = quantity;
	}

	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public List<MatchReceiptDTO> getReceivingList() {
		return receivingList;
	}

	public void setReceivingList(List<MatchReceiptDTO> receivingList) {
		this.receivingList = receivingList;
	}


}
