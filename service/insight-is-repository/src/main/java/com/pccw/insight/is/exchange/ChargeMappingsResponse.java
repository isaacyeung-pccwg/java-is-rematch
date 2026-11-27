package com.pccw.insight.is.exchange;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ChargeMappingsResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 5029686521810817938L;
	@JsonProperty("purchase_type")
	private String purchaseType;
	@JsonProperty("sub_type")
	private String subType;
	@JsonProperty("charge_type")
	private String chargeType;
	@JsonProperty("epicor_code")
	private String epicorCode;
	@JsonProperty("sub_region")
	private String subRegion;
	@JsonProperty("charge_description")
	private String chargeDescription;

	public String getPurchaseType() {
		return purchaseType;
	}

	public void setPurchaseType(String purchaseType) {
		this.purchaseType = purchaseType;
	}

	public String getSubType() {
		return subType;
	}

	public void setSubType(String subType) {
		this.subType = subType;
	}

	public String getChargeType() {
		return chargeType;
	}

	public void setChargeType(String chargeType) {
		this.chargeType = chargeType;
	}

	public String getEpicorCode() {
		return epicorCode;
	}

	public void setEpicorCode(String epicorCode) {
		this.epicorCode = epicorCode;
	}

	public String getSubRegion() {
		return subRegion;
	}

	public void setSubRegion(String subRegion) {
		this.subRegion = subRegion;
	}

	public String getChargeDescription() {
		return chargeDescription;
	}

	public void setChargeDescription(String chargeDescription) {
		this.chargeDescription = chargeDescription;
	}

}
