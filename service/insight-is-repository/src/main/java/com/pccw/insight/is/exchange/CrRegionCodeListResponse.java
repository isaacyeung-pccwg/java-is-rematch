package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class CrRegionCodeListResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 5726667033429080897L;
	@JsonProperty("region_codes")
	private List<CrRegionCodeResponse> regionCodes;

	public List<CrRegionCodeResponse> getRegionCodes() {
		return regionCodes;
	}

	public void setRegionCodes(List<CrRegionCodeResponse> regionCodes) {
		this.regionCodes = regionCodes;
	}

}
