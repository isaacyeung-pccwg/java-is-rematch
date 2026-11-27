package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class UserFuncGrpResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -3701740215284904017L;
	
	@JsonProperty("group_id")
	private String groupID;
	
	@JsonProperty("regions")
	private List<UserFuncGrpRegionResponse> regions;
	
	@JsonProperty("filters")
	private List<UserFuncGrpFilter1Response> filters; 
	
	public UserFuncGrpResponse() {
		super();
		// TODO Auto-generated constructor stub
	}

	public String getGroupID() {
		return groupID;
	}

	public void setGroupID(String groupID) {
		this.groupID = groupID;
	}

	public List<UserFuncGrpRegionResponse> getRegions() {
		return regions;
	}

	public void setRegions(List<UserFuncGrpRegionResponse> regions) {
		this.regions = regions;
	}

	public List<UserFuncGrpFilter1Response> getFilters() {
		return filters;
	}

	public void setFilters(List<UserFuncGrpFilter1Response> filters) {
		this.filters = filters;
	} 
}
