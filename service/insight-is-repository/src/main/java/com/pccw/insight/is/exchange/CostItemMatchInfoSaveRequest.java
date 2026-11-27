package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class CostItemMatchInfoSaveRequest implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -5257941746049325201L;

	@JsonProperty(value = "matchCiId")
	private Long matchCiId;
	
	@JsonProperty(value = "id")  //cost item id
	private String id;
	
	@JsonProperty(value = "invLineId")
	private Long invLineId;
	
	@JsonProperty(value = "paAmount")
	private BigDecimal paAmount;
	
	@JsonProperty(value = "paAmountUsd")
	private BigDecimal paAmountUsd;
	
	@JsonProperty(value = "paQuantity")
	private BigDecimal paQuantity;
	
	@JsonProperty(value = "glCode")
	private String glCode;
	
	@JsonProperty(value = "voucherId")
	private Long voucherId;
	
	@JsonProperty(value = "receivingInfoList")
	private List<ReceivingInfoUpdateRequest> receivingInfoList;

	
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

	public Long getMatchCiId() {
		return matchCiId;
	}

	public void setMatchCiId(Long matchCiId) {
		this.matchCiId = matchCiId;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public BigDecimal getPaAmountUsd() {
		return paAmountUsd;
	}

	public void setPaAmountUsd(BigDecimal paAmountUsd) {
		this.paAmountUsd = paAmountUsd;
	}

	public Long getVoucherId() {
		return voucherId;
	}

	public void setVoucherId(Long voucherId) {
		this.voucherId = voucherId;
	}

	
	
    
}
