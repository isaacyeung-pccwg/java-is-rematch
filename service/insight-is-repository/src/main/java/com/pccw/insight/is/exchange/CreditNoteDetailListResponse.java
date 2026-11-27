package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class CreditNoteDetailListResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 4498931836812045360L;

	@JsonProperty("offset")
	private Integer offset;

	@JsonProperty("limit")
	private Integer limit;

	@JsonProperty("count")
	private Integer count;
	@JsonProperty("total_count")
	private Integer totalCount;

	@JsonProperty("cn_detail_list")
	private List<CreditNoteDetailResponse> creditNoteList;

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

	/**
	 * @return the creditNoteList
	 */
	public List<CreditNoteDetailResponse> getCreditNoteList() {
		return creditNoteList;
	}

	/**
	 * @param creditNoteList
	 *            the creditNoteList to set
	 */
	public void setCreditNoteList(List<CreditNoteDetailResponse> creditNoteList) {
		this.creditNoteList = creditNoteList;
	}

}
