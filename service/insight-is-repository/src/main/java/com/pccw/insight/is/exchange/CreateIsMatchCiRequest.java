package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class CreateIsMatchCiRequest implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -5257941746049325201L;

		
	@JsonProperty(value = "costItemId")
	private String costItemId;
	
	@JsonProperty(value = "invLineId")
	private Long invLineId;
	
	@JsonProperty(value = "paAmount")
	private BigDecimal paAmount;
	
	@JsonProperty(value = "paQuantity")
	private BigDecimal paQuantity;
	
	@JsonProperty(value = "glCode")
	private String glCode;
	
	@JsonProperty(value = "receivingInfoList")
	private List<ReceivingInfoUpdateRequest> receivingInfoList;

	public String getCostItemId() {
		return costItemId;
	}

	public void setCostItemId(String costItemId) {
		this.costItemId = costItemId;
	}

	public Long getInvLineId() {
		return invLineId;
	}

	public void setInvLineId(Long invLineId) {
		this.invLineId = invLineId;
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

	public String getGlCode() {
		return glCode;
	}

	public void setGlCode(String glCode) {
		this.glCode = glCode;
	}

	public List<ReceivingInfoUpdateRequest> getReceivingInfoList() {
		return receivingInfoList;
	}

	public void setReceivingInfoList(List<ReceivingInfoUpdateRequest> receivingInfoList) {
		this.receivingInfoList = receivingInfoList;
	}
	
	
}
