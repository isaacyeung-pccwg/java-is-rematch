package com.pccw.insight.is.dto;

import java.math.BigDecimal;

public class PurchaseDetailDTO {

	private Integer id;
	private Integer chqReqId;

	private Integer chargeId;
	private Integer salesId;
	private String regionCode;
	private String chargeDesc;
	private Double amount;

	public Integer getChqReqId() {
		return chqReqId;
	}

	public void setChqReqId(Integer chqReqId) {
		this.chqReqId = chqReqId;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Integer getChargeId() {
		return chargeId;
	}

	public void setChargeId(Integer chargeId) {
		this.chargeId = chargeId;
	}

	public Integer getSalesId() {
		return salesId;
	}

	public void setSalesId(Integer salesId) {
		this.salesId = salesId;
	}

	public String getRegionCode() {
		return regionCode;
	}

	public void setRegionCode(String regionCode) {
		this.regionCode = regionCode;
	}

	public String getChargeDesc() {
		return chargeDesc;
	}

	public void setChargeDesc(String chargeDesc) {
		this.chargeDesc = chargeDesc;
	}

	public Double getAmount() {
		return amount;
	}

	public void setAmount(Double amount) {
		this.amount = amount;
	}

}
