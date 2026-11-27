package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ChargeIdReferrenceListResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -6105634776881653736L;
	@JsonProperty("charge_id_list")
	private List<ChargeIdReferrenceResponse> chargeIdList;

	public List<ChargeIdReferrenceResponse> getChargeIdList() {
		return chargeIdList;
	}

	public void setChargeIdList(List<ChargeIdReferrenceResponse> chargeIdList) {
		this.chargeIdList = chargeIdList;
	}

}
