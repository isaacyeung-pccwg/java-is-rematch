package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ListPaymentRequisitionResponse implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -1859553548087697715L;

	@JsonProperty("cr_list")
	private List<CRListResponse> crList = new ArrayList<CRListResponse>();
	@JsonProperty("offset")
	private int offset;
	@JsonProperty("limit")
	private int limit;
	@JsonProperty("count")
	private int count;
	@JsonProperty("total_count")
	private int totalCount;
	public List<CRListResponse> getCrList() {
		return crList;
	}
	public void setCrList(List<CRListResponse> crList) {
		this.crList = crList;
	}
	public int getOffset() {
		return offset;
	}
	public void setOffset(int offset) {
		this.offset = offset;
	}
	public int getLimit() {
		return limit;
	}
	public void setLimit(int limit) {
		this.limit = limit;
	}
	public int getCount() {
		return count;
	}
	public void setCount(int count) {
		this.count = count;
	}
	public int getTotalCount() {
		return totalCount;
	}
	public void setTotalCount(int totalCount) {
		this.totalCount = totalCount;
	}
	
	
}
