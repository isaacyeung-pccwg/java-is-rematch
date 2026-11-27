package com.pccw.insight.is.exchange;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ChargeTypeResponse implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -6352163156593656489L;

	
	@JsonProperty("charge_id")
	private int chargeId;
	
	@JsonProperty("charge_name")
	private String chargeName;
	
	@JsonProperty("charge_description")
	private String chargeDescription;

	public String getChargeDescription() {
		return chargeDescription;
	}

	public void setChargeDescription(String chargeDescription) {
		this.chargeDescription = chargeDescription;
	}

	public String getChargeName() {
		return chargeName;
	}

	public void setChargeName(String chargeName) {
		this.chargeName = chargeName;
	}

	public int getChargeId() {
		return chargeId;
	}

	public void setChargeId(int chargeId) {
		this.chargeId = chargeId;
	}


}
