package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class CnCostItemListResponse implements Serializable {

	private static final long serialVersionUID = -1460310434977820611L;
	
	@JsonProperty("offset")
	private Integer offset;

	@JsonProperty("limit")
	private Integer limit;

	@JsonProperty("count")
	private Integer count;
	
	@JsonProperty("total_count")
	private Integer totalCount;
	
	@JsonProperty("cn_cost_item_list")
	private List<CnCostItemResponse> cnCostItemList;

	public List<CnCostItemResponse> getCnCostItemList() {
		return cnCostItemList;
	}

	public void setCnCostItemList(List<CnCostItemResponse> cnCostItemList) {
		this.cnCostItemList = cnCostItemList;
	}

	public Integer getOffset() {
		return offset;
	}

	public void setOffset(Integer offset) {
		this.offset = offset;
	}

	public Integer getLimit() {
		return limit;
	}

	public void setLimit(Integer limit) {
		this.limit = limit;
	}

	public Integer getCount() {
		return count;
	}

	public void setCount(Integer count) {
		this.count = count;
	}

	public Integer getTotalCount() {
		return totalCount;
	}

	public void setTotalCount(Integer totalCount) {
		this.totalCount = totalCount;
	}

}
