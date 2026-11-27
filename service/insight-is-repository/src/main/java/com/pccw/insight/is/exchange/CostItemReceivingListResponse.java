package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class CostItemReceivingListResponse implements Serializable {

	private static final long serialVersionUID = -2610243253598911415L;
	/**
	 * 
	 */

	@JsonProperty("offset")
	private Integer offset;

	@JsonProperty("limit")
	private Integer limit;

	@JsonProperty("count")
	private Integer count;
	@JsonProperty("total_count")
	private Integer totalCount;
	@JsonProperty("receiving_info_list")
	private List<CostItemReceivingResponse> costItemReceivingList;

	public List<CostItemReceivingResponse> getCostItemReceivingList() {
		return costItemReceivingList;
	}

	public void setCostItemReceivingList(List<CostItemReceivingResponse> costItemReceivingList) {
		this.costItemReceivingList = costItemReceivingList;
	}

	/**
	 * @return the offset
	 */
	public Integer getOffset() {
		return offset;
	}

	/**
	 * @param offset
	 *            the offset to set
	 */
	public void setOffset(Integer offset) {
		this.offset = offset;
	}

	/**
	 * @return the limit
	 */
	public Integer getLimit() {
		return limit;
	}

	/**
	 * @param limit
	 *            the limit to set
	 */
	public void setLimit(Integer limit) {
		this.limit = limit;
	}

	/**
	 * @return the count
	 */
	public Integer getCount() {
		return count;
	}

	/**
	 * @param count
	 *            the count to set
	 */
	public void setCount(Integer count) {
		this.count = count;
	}

	/**
	 * @return the totalCount
	 */
	public Integer getTotalCount() {
		return totalCount;
	}

	/**
	 * @param totalCount
	 *            the totalCount to set
	 */
	public void setTotalCount(Integer totalCount) {
		this.totalCount = totalCount;
	}
}
