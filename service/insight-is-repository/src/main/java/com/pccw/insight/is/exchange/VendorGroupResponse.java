package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class VendorGroupResponse implements Serializable {

	/**
	 * 
	 */

	/**
	 * 
	 */

	/**
	 * 
	 */
	private static final long serialVersionUID = -7227764246422747645L;

	/**
	 * 
	 */

	@JsonProperty("vendor_group_name")
	private String vendorGroupName;

	@JsonProperty("vendor_group_id")
	private String vendorGroupId;

	public String getVendorGroupName() {
		return vendorGroupName;
	}

	public void setVendorGroupName(String vendorGroupName) {
		this.vendorGroupName = vendorGroupName;
	}

	public String getVendorGroupId() {
		return vendorGroupId;
	}

	public void setVendorGroupId(String vendorGroupId) {
		this.vendorGroupId = vendorGroupId;
	}

}
