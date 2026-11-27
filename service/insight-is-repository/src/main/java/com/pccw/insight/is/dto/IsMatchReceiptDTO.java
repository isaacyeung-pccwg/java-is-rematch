package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.pccw.insight.is.exchange.ReceivingInfoUpdateRequest;

public class IsMatchReceiptDTO implements Serializable {

	private static final long serialVersionUID = 8907264816221729350L;

	
	private String username;

	private Long id;
    private Long receiptId;
	private Long matchCiId;
    private String paQuantity;
	
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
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
	public Long getMatchCiId() {
		return matchCiId;
	}
	public void setMatchCiId(Long matchCiId) {
		this.matchCiId = matchCiId;
	}
	
	
	
}