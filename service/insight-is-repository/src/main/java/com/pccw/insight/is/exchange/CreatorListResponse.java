package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class CreatorListResponse implements Serializable{

	
	/**
	 * 
	 */
	private static final long serialVersionUID = 6190666739147916498L;
	
	@JsonProperty("creators")
	private List<UserCommonResponse> creators;

	public List<UserCommonResponse> getCreators() {
		return creators;
	}

	public void setCreators(List<UserCommonResponse> creators) {
		this.creators = creators;
	}
	
}
