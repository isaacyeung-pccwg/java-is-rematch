package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class LineItemCNOrgInvInfoListResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -2076196898334977851L;

	@JsonProperty("offset")
	private int offset;

	@JsonProperty("limit")
	private int limit;

	@JsonProperty("count")
	private int count;
	
	@JsonProperty("total_count")
	private int totalCount;
	
	@JsonProperty("cn_org_inv_list")
	private List<LineItemCNOrgInvInfoResponse> cnOrgInvList;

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

	public List<LineItemCNOrgInvInfoResponse> getCnOrgInvList() {
		return cnOrgInvList;
	}

	public void setCnOrgInvList(List<LineItemCNOrgInvInfoResponse> cnOrgInvList) {
		this.cnOrgInvList = cnOrgInvList;
	}
	
}
