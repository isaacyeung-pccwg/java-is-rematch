package com.pccw.insight.is.exchange;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonProperty;

public class UserFuncGrpFilter1Response implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 8909658873709240284L; 
	
	@JsonProperty("filter1")
	private String filter1; 
	
	public UserFuncGrpFilter1Response() {
		super();
		// TODO Auto-generated constructor stub
	} 

	public UserFuncGrpFilter1Response(String filter1) {
		super();
		this.filter1 = filter1;
	}



	public String getFilter1() {
		return filter1;
	}

	public void setFilter1(String filter1) {
		this.filter1 = filter1;
	}
}
