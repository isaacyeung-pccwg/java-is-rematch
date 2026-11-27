package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class MatchedCostItemReceivingRequest implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 6001738005770454762L;
	
	@JsonProperty("id")
	private Integer id;
	
	@JsonProperty("quantity")
	private BigDecimal quantity;


	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public BigDecimal getQuantity() {
		return quantity;
	}

	public void setQuantity(BigDecimal quantity) {
		this.quantity = quantity;
	}
}
