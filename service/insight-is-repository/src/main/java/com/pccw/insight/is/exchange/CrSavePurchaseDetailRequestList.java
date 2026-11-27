package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonProperty;

public class CrSavePurchaseDetailRequestList implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 2886020718872594809L;
	@JsonProperty(value = "cr_id")
	@NotNull
	private Integer crId;
	@JsonProperty(value = "role_user")
	@NotNull
	private String roleUser;
	@JsonProperty(value = "co_entity")
	@NotNull
	private String coEntity;
	
	@JsonProperty(value = "purchase_details")
	@NotNull
	private List<CrPurchaseDetailRequest> purchaseDetails;

	public Integer getCrId() {
		return crId;
	}

	public void setCrId(Integer crId) {
		this.crId = crId;
	}

	public String getRoleUser() {
		return roleUser;
	}

	public void setRoleUser(String roleUser) {
		this.roleUser = roleUser;
	}

	public String getCoEntity() {
		return coEntity;
	}

	public void setCoEntity(String coEntity) {
		this.coEntity = coEntity;
	}

	public List<CrPurchaseDetailRequest> getPurchaseDetails() {
		return purchaseDetails;
	}

	public void setPurchaseDetails(List<CrPurchaseDetailRequest> purchaseDetails) {
		this.purchaseDetails = purchaseDetails;
	}

	
}
