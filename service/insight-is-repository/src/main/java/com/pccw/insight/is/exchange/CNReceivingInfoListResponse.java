package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class CNReceivingInfoListResponse implements Serializable{

	private static final long serialVersionUID = 442600632344222432L;

	@JsonProperty("offset")
	private Integer offset;

	@JsonProperty("limit")
	private Integer limit;

	@JsonProperty("count")
	private Integer count;
	
	@JsonProperty("total_count")
	private Integer totalCount;
	
	@JsonProperty("receiving_info_list")
	private List<CNReceivingInfoResponse> receivingInfoList;

	public List<CNReceivingInfoResponse> getReceivingInfoList() {
		return receivingInfoList;
	}
	
	public void setReceivingInfoList(List<CNReceivingInfoResponse> receivingInfoList) {
		this.receivingInfoList = receivingInfoList;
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
