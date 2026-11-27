package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class VendorTypeListResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 8578911829714613185L;
	/**
	 * 
	 */

	/**
	 * 
	 */

	/**
	 * 
	 */

	@JsonProperty("vendor_type_list")
	private List<VendorTypeResponse> vendorTypeList;

	public List<VendorTypeResponse> getVendorTypeList() {
		return vendorTypeList;
	}

	public void setVendorTypeList(List<VendorTypeResponse> vendorTypeList) {
		this.vendorTypeList = vendorTypeList;
	}

}
