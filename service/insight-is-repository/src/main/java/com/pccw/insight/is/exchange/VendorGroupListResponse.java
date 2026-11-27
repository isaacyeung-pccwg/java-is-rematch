package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class VendorGroupListResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -5524858618623589695L;
	/**
	 * 
	 */

	/**
	 * 
	 */

	@JsonProperty("vendor_group_list")
	private List<VendorGroupResponse> vendorGroupList;

	public List<VendorGroupResponse> getVendorGroupList() {
		return vendorGroupList;
	}

	public void setVendorGroupList(List<VendorGroupResponse> vendorGroupList) {
		this.vendorGroupList = vendorGroupList;
	}

}
