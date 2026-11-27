package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class SaveIsMatchCiRequest implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -5257941746049325201L;

		
	@JsonProperty(value = "costItemList")
	private List<CostItemMatchInfoSaveRequest> costItemList;
	
	@JsonProperty(value = "totalPaAmount")
	private BigDecimal totalPaAmount;

	@JsonProperty(value = "matchingStatus")
	private String matchingStatus;
	
	@JsonProperty(value = "invoiceId")
	private Long invoiceId;
	
	@JsonProperty(value = "deletedMatchCiIds")
	private List<Long> deletedMatchCiIds;
	
	public List<CostItemMatchInfoSaveRequest> getCostItemList() {
		return costItemList;
	}


	public void setCostItemList(List<CostItemMatchInfoSaveRequest> costItemList) {
		this.costItemList = costItemList;
	}


	public BigDecimal getTotalPaAmount() {
		return totalPaAmount;
	}


	public void setTotalPaAmount(BigDecimal totalPaAmount) {
		this.totalPaAmount = totalPaAmount;
	}


	public String getMatchingStatus() {
		return matchingStatus;
	}


	public void setMatchingStatus(String matchingStatus) {
		this.matchingStatus = matchingStatus;
	}


	public Long getInvoiceId() {
		return invoiceId;
	}


	public void setInvoiceId(Long invoiceId) {
		this.invoiceId = invoiceId;
	}


	public List<Long> getDeletedMatchCiIds() {
		return deletedMatchCiIds;
	}


	public void setDeletedMatchCiIds(List<Long> deletedMatchCiIds) {
		this.deletedMatchCiIds = deletedMatchCiIds;
	}

	
}
