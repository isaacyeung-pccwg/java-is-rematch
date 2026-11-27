package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.math.BigDecimal;

import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonProperty;

public class CrPurchaseDetailRequest implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 8569186058711636046L;
	@JsonProperty("detail_id")
	private Integer detailId;
	@JsonProperty("charge_id")
	private Integer chargeId;
	@JsonProperty("sr_number")
	private Integer srNumber;
	@JsonProperty("region_code")
	@NotNull
	private String regionCode;
	@JsonProperty("charge_description")
	@NotNull
	private String chargeDescription;
	@JsonProperty("amount")
	@NotNull
	private Double amount;

	public Integer getDetailId() {
		return detailId;
	}

	public void setDetailId(Integer detailId) {
		this.detailId = detailId;
	}

	public Integer getChargeId() {
		return chargeId;
	}

	public void setChargeId(Integer chargeId) {
		this.chargeId = chargeId;
	}

	public Integer getSrNumber() {
		return srNumber;
	}

	public void setSrNumber(Integer srNumber) {
		this.srNumber = srNumber;
	}

	public String getRegionCode() {
		return regionCode;
	}

	public void setRegionCode(String regionCode) {
		this.regionCode = regionCode;
	}

	public String getChargeDescription() {
		return chargeDescription;
	}

	public void setChargeDescription(String chargeDescription) {
		this.chargeDescription = chargeDescription;
	}

	public Double getAmount() {
		return amount;
	}

	public void setAmount(Double amount) {
		this.amount = amount;
	}

}
