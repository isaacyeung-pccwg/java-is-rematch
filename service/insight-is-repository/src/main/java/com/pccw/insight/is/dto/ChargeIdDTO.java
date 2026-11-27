package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.util.Date;

public class ChargeIdDTO implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1857611308478140250L;
	private Integer chargeID;
	private String purchaseType;
	private String epicorCode;
	private String subType;
	private String chargeType;

	public Integer getChargeID() {
		return chargeID;
	}

	public void setChargeID(Integer chargeID) {
		this.chargeID = chargeID;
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
