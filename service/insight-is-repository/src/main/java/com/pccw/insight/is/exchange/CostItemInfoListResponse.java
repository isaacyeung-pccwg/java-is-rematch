package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class CostItemInfoListResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 5070553783855269561L;

	@JsonProperty("cost_item_list")
	private List<CostItemInfoResponse> ciList;

	public List<CostItemInfoResponse> getCiList() {
		return ciList;
	}

	public void setCiList(List<CostItemInfoResponse> ciList) {
		this.ciList = ciList;
	}

}
