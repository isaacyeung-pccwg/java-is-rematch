package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class VendorDefaultValueListResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 8832179492561331008L;

	@JsonProperty("vip_vendor")
	private Boolean vipVendor;

	@JsonProperty("default_isv")
	private String defaultIsv;

	public Boolean getVipVendor() {
		return vipVendor;
	}

	public void setVipVendor(Boolean vipVendor) {
		this.vipVendor = vipVendor;
	}

	public String getDefaultIsv() {
		return defaultIsv;
	}

	public void setDefaultIsv(String defaultIsv) {
		this.defaultIsv = defaultIsv;
	}

}
