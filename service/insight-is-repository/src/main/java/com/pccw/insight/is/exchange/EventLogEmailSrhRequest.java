package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class EventLogEmailSrhRequest implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -5257941746049325201L;

	@JsonProperty(value = "offset")
	private Integer offset;

	@JsonProperty(value = "limit")
	private Integer limit;

	@JsonProperty(value = "sort_by")
	private String sortBy;

	@JsonProperty(value = "sort_sequence")
	private String sortSequence;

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

	public String getSortBy() {
		return sortBy;
	}

	public void setSortBy(String sortBy) {
		this.sortBy = sortBy;
	}

	public String getSortSequence() {
		return sortSequence;
	}

	public void setSortSequence(String sortSequence) {
		this.sortSequence = sortSequence;
	}
	

	
}
