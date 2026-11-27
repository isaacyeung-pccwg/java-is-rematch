package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class PayToListResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -920677917178055891L;
	@JsonProperty("offset")
	private Integer offset;

	@JsonProperty("limit")
	private Integer limit;

	@JsonProperty("count")
	private Integer count;
	@JsonProperty("total_count")
	private Integer totalCount;

	@JsonProperty("pay_to_code_list")
	private List<PayToResponse> payToCodeList;

	/**
	 * @return the payToCodeList
	 */
	public List<PayToResponse> getPayToCodeList() {
		return payToCodeList;
	}

	/**
	 * @param payToCodeList
	 *            the payToCodeList to set
	 */
	public void setPayToCodeList(List<PayToResponse> payToCodeList) {
		this.payToCodeList = payToCodeList;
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
