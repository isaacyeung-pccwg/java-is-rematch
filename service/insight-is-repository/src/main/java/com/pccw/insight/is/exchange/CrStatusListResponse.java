package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class CrStatusListResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 3904456496865430137L;
	@JsonProperty("status_list")
	private List<CrStatusResponse> statusList;

	public List<CrStatusResponse> getStatusList() {
		return statusList;
	}

	public void setStatusList(List<CrStatusResponse> statusList) {
		this.statusList = statusList;
	}

}
