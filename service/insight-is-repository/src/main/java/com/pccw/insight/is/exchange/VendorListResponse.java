package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class VendorListResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -5839328821560822729L;
	
	@JsonProperty("offset")
	private Integer offset;
	
	@JsonProperty("limit")
	private Integer limit;
	
	@JsonProperty("count")
	private Integer count;
	
	@JsonProperty("total_count")
	private Integer totalCnt;
	
	@JsonProperty("vendor_list")
	private List<VendorResponse> vendorList;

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

	public Integer getTotalCnt() {
		return totalCnt;
	}

	public void setTotalCnt(Integer totalCnt) {
		this.totalCnt = totalCnt;
	}

	public List<VendorResponse> getVendorList() {
		return vendorList;
	}

	public void setVendorList(List<VendorResponse> vendorList) {
		this.vendorList = vendorList;
	}

}
