package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonProperty;

public class MatchedCostItemRequest implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 6911913024505329741L;
	
	
	@JsonProperty("cost_item_matching_id")
	@NotNull
	private Integer costItemMatchingId;
	
	@JsonProperty("quantity")
	@NotNull
	private BigDecimal quantity;
	
	@JsonProperty("amount")
	@NotNull
	private BigDecimal amount;

	@JsonProperty("receiving_list")
	private List<MatchedCostItemReceivingRequest> receivingList;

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

	public List<MatchedCostItemReceivingRequest> getReceivingList() {
		return receivingList;
	}

	public void setReceivingList(List<MatchedCostItemReceivingRequest> receivingList) {
		this.receivingList = receivingList;
	}

}
