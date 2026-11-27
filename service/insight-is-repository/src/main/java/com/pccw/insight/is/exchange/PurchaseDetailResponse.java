package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonProperty;

public class PurchaseDetailResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -7007503454115025031L;
	@JsonProperty("detail_id")
	private Integer detailId;
	@JsonProperty("charge_id")
	private Integer chargeId;
	@JsonProperty("sales_id")
	private Integer salesId;
	@JsonProperty("region_code")
	private String regionCode;
	@JsonProperty("charge_description")
	private String chargeDescription;
	@JsonProperty("amount")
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
