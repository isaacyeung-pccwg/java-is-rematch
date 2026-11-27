package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class VendorTypeResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 8156333503019665365L;

	/**
	 * 
	 */

	/**
	 * 
	 */

	@JsonProperty("vendor_type_name")
	private String vendorTypeName;

	@JsonProperty("vendor_type_code")
	private String vendorTypeCode;

	public String getVendorTypeName() {
		return vendorTypeName;
	}

	public void setVendorTypeName(String vendorTypeName) {
		this.vendorTypeName = vendorTypeName;
	}

	public String getVendorTypeCode() {
		return vendorTypeCode;
	}

	public void setVendorTypeCode(String vendorTypeCode) {
		this.vendorTypeCode = vendorTypeCode;
	}

}
