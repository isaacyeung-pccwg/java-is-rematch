package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class GetAvaliableRequesterResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 4827194048938986595L;
	
	@JsonProperty("requester")
	private List<RequesterResponse> reqList = new ArrayList<RequesterResponse>();

	public List<RequesterResponse> getReqList() {
		return reqList;
	}

	public void setReqList(List<RequesterResponse> reqList) {
		this.reqList = reqList;
	}
	
}
