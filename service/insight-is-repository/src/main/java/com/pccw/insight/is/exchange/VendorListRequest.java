package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.List;

import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonProperty;

public class VendorListRequest implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -2983610503773330091L;

	@JsonProperty(value = "epicor_vendor_code")
	private String epicorVendorCode;

	@JsonProperty(value = "vendor_group_id")
	private Integer vendorGroupId;

	@JsonProperty(value = "vendor_type")
	private List<String> vendorType;

	@JsonProperty(value = "vendor_name")
	private String vendorName;

	@JsonProperty(value = "vendor_addr")
	private String vendorAddr;

	@JsonProperty(value = "limit")
	private Integer limit;

	@JsonProperty(value = "offset")
	private Integer offset;

	@JsonProperty(value = "sort_by")
	private String sortBy;

	@JsonProperty(value = "sort_sequence")
	private String sortSequence;

	@JsonProperty(value = "inclusive")
	private Boolean inclusive;
	
	public String getEpicorVendorCode() {
		return epicorVendorCode;
	}

	public void setEpicorVendorCode(String epicorVendorCode) {
		this.epicorVendorCode = epicorVendorCode;
	}

	public Integer getVendorGroupId() {
		return vendorGroupId;
	}

	public void setVendorGroupId(Integer vendorGroupId) {
		this.vendorGroupId = vendorGroupId;
	}

	public List<String> getVendorType() {
		return vendorType;
	}

	public void setVendorType(List<String> vendorType) {
		this.vendorType = vendorType;
	}

	public String getVendorName() {
		return vendorName;
	}

	public void setVendorName(String vendorName) {
		this.vendorName = vendorName;
	}

	public String getVendorAddr() {
		return vendorAddr;
	}

	public void setVendorAddr(String vendorAddr) {
		this.vendorAddr = vendorAddr;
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

	public Integer getOffset() {
		return offset;
	}

	public void setOffset(Integer offset) {
		this.offset = offset;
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

	public Boolean getInclusive() {
		return inclusive;
	}

	public void setInclusive(Boolean inclusive) {
		this.inclusive = inclusive;
	}

}
