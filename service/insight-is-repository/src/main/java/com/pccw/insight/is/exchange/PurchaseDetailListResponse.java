package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class PurchaseDetailListResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -819439115176533245L;
	@JsonProperty(value = "cr_detail")
	private List<PurchaseDetailResponse> crDetail;

	public List<PurchaseDetailResponse> getCrDetail() {
		return crDetail;
	}

	public void setCrDetail(List<PurchaseDetailResponse> crDetail) {
		this.crDetail = crDetail;
	}

}
