package com.pccw.insight.is.exchange;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonProperty;

public class CrPurchaseDetailsResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 3661679836373296713L;
	@JsonProperty("purchase_type")
	private String purchaseType;
	@JsonProperty("sub_type")
	private String subType;
	@JsonProperty("charge_type")
	private String chargeType;
	@JsonProperty("region_code")
	private String regionCode;

	@JsonProperty("charge_description")
	private String chargeDescription;
	@JsonProperty("amount")
	private Double amount;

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

	public String getRegionCode() {
		return regionCode;
	}

	public void setRegionCode(String regionCode) {
		this.regionCode = regionCode;
	}

	public Double getAmount() {
		return amount;
	}

	public void setAmount(Double amount) {
		this.amount = amount;
	}

	public String getChargeDescription() {
		return chargeDescription;
	}

	public void setChargeDescription(String chargeDescription) {
		this.chargeDescription = chargeDescription;
	}

}
