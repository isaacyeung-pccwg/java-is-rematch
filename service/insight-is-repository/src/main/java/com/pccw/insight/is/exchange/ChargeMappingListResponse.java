package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ChargeMappingListResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -4284034848092605724L;
	
	
	@JsonProperty("purchase_type")
	private List<PurchaseTypeResponse> purchaseType;


	public List<PurchaseTypeResponse> getPurchaseType() {
		return purchaseType;
	}


	public void setPurchaseType(List<PurchaseTypeResponse> purchaseType) {
		this.purchaseType = purchaseType;
	}

}
