package com.pccw.insight.is.exchange;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonProperty;

public class UserFuncGrpIDResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 5971248001140621219L;
	
	@JsonProperty("group_id")
	private String groupID;

	public UserFuncGrpIDResponse() {
		super();
		// TODO Auto-generated constructor stub
	}

	public String getGroupID() {
		return groupID;
	}

	public void setGroupID(String groupID) {
		this.groupID = groupID;
	} 
}
