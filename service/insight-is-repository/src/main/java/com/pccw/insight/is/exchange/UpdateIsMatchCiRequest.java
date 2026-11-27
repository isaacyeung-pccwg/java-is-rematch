package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class UpdateIsMatchCiRequest implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -5257941746049325201L;

	@JsonProperty(value = "matchCiId")
	private Long matchCiId;
	
	@JsonProperty(value = "paAmount")
	private BigDecimal paAmount;
	
	@JsonProperty(value = "paQuantity")
	private BigDecimal paQuantity;

	@JsonProperty(value = "receivingInfoList")
	private List<ReceivingInfoUpdateRequest> receivingInfoList;
	
	public Long getMatchCiId() {
		return matchCiId;
	}

	public void setMatchCiId(Long matchCiId) {
		this.matchCiId = matchCiId;
	}

	public BigDecimal getPaAmount() {
		return paAmount;
	}

	public void setPaAmount(BigDecimal paAmount) {
		this.paAmount = paAmount;
	}

	public BigDecimal getPaQuantity() {
		return paQuantity;
	}

	public void setPaQuantity(BigDecimal paQuantity) {
		this.paQuantity = paQuantity;
	}

	public List<ReceivingInfoUpdateRequest> getReceivingInfoList() {
		return receivingInfoList;
	}

	public void setReceivingInfoList(List<ReceivingInfoUpdateRequest> receivingInfoList) {
		this.receivingInfoList = receivingInfoList;
	}

	
}
