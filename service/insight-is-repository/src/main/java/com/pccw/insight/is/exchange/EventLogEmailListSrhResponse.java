package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class EventLogEmailListSrhResponse implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1154020804343970852L;
	
	@JsonProperty("total_count")
	private Integer totalCount;
	
	@JsonProperty("count")
	private Integer count;
	
	@JsonProperty("limit")
	private Integer limit;
	
	@JsonProperty("offset")
	private Integer offset;
	
	@JsonProperty("email_list")
	private List<EventLogEmailSrhResponse> srhList;

	public Integer getTotalCount() {
		return totalCount;
	}
	public void setTotalCount(Integer totalCount) {
		this.totalCount = totalCount;
	}
	
	public Integer getCount() {
		return count;
	}
	public void setCount(Integer count) {
		this.count = count;
	}
	
	public Integer getLimit() {
		return limit;
	}
	
	public void setLimit(Integer limit) {
		this.limit = limit;
	}

	public Integer getOffset() {
		return offset;
	}
	
	public void setOffset(Integer offset) {
		this.offset = offset;
	}
	public List<EventLogEmailSrhResponse> getSrhList() {
		return srhList;
	}
	public void setSrhList(List<EventLogEmailSrhResponse> srhList) {
		this.srhList = srhList;
	}
	
	
}