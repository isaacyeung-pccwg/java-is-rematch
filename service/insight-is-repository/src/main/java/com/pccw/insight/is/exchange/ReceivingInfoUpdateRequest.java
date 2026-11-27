package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class ReceivingInfoUpdateRequest implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -5257941746049325201L;

	
	@JsonProperty("id")
	private Long id;
	
	@JsonProperty("receiptId")
    private Long receiptId;
	
	@JsonProperty("paQuantity")
	private String paQuantity;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getReceiptId() {
		return receiptId;
	}

	public void setReceiptId(Long receiptId) {
		this.receiptId = receiptId;
	}

	public String getPaQuantity() {
		return paQuantity;
	}

	public void setPaQuantity(String paQuantity) {
		this.paQuantity = paQuantity;
	}
	
	/*
	@JsonProperty("reQuantity")
    private BigDecimal reQuantity;

	@JsonProperty("seQuantity")
    private BigDecimal seQuantity;
	
	@JsonProperty("remainQty")
    private BigDecimal remainQty;
	 
	@JsonProperty("costItemId")
    private Long costItemId;
	*/
	
	
   
	
   
}
