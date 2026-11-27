package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class CrRequesterListResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -432797888086413997L;

	@JsonProperty("requester")
	private List<CrRequesterResponse> requester;

	public List<CrRequesterResponse> getRequester() {
		return requester;
	}

	public void setRequester(List<CrRequesterResponse> requester) {
		this.requester = requester;
	}

}
