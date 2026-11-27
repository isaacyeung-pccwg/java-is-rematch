package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

import com.pccw.insight.is.exchange.CostItemMatchInfoSaveRequest;

public class SaveIsMatchCiDTO implements Serializable {

	private static final long serialVersionUID = 8907264816221729350L;

	private String username;
	private List<CostItemMatchInfoSaveRequest> costItemList;
	private BigDecimal totalPaAmount;
	private String matchingStatus;
	private Long invoiceId;
	private List<Long> deletedMatchCiIds;
	
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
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