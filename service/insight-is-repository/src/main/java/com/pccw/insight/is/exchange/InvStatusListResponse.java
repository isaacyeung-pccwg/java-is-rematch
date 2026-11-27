package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class InvStatusListResponse implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 2681482141969103605L;
	
	@JsonProperty("invoice_status_list")
	private List<InvStatusResponse> invStatusList;

	public List<InvStatusResponse> getInvStatusList() {
		return invStatusList;
	}

	public void setInvStatusList(List<InvStatusResponse> invStatusList) {
		this.invStatusList = invStatusList;
	}
	
	

}
