package com.pccw.insight.is.exchange;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ChargeIdReferrenceResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 6762798653162140973L;

	@JsonProperty("charge_id")
	private Integer chargeId;

	@JsonProperty("purchase_type")
	private String purchaseType;

	@JsonProperty("epicor_code")
	private String epicorCode;
	@JsonProperty("sub_type")
	private String subType;
	@JsonProperty("charge_type")
	private String chargeType;

	public Integer getChargeId() {
		return chargeId;
	}

	public void setChargeId(Integer chargeId) {
		this.chargeId = chargeId;
	}

	public String getPurchaseType() {
		return purchaseType;
	}

	public void setPurchaseType(String purchaseType) {
		this.purchaseType = purchaseType;
	}

	public String getEpicorCode() {
		return epicorCode;
	}

	public void setEpicorCode(String epicorCode) {
		this.epicorCode = epicorCode;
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

}
