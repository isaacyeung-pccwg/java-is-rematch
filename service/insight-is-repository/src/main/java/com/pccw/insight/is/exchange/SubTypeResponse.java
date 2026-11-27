package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class SubTypeResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 5496280639519165419L;
	
	@JsonProperty("sub_type_id")
	private int subtypeId;
	
	@JsonProperty("sub_type_name")
	private String subtypeName;

	@JsonProperty("charge_type")
	private List<ChargeTypeResponse> chargeType;

	public int getSubtypeId() {
		return subtypeId;
	}

	public void setSubtypeId(int subtypeId) {
		this.subtypeId = subtypeId;
	}

	public String getSubtypeName() {
		return subtypeName;
	}

	public void setSubtypeName(String subtypeName) {
		this.subtypeName = subtypeName;
	}

	public List<ChargeTypeResponse> getChargeType() {
		return chargeType;
	}

	public void setChargeType(List<ChargeTypeResponse> chargeType) {
		this.chargeType = chargeType;
	}
}
