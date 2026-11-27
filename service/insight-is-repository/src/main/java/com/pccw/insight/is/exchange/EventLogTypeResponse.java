package com.pccw.insight.is.exchange;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonProperty;

public class EventLogTypeResponse implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -8471409984363943537L;

	@JsonProperty("code")
	private String code;	
	
	@JsonProperty("desc")
	private String desc;

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public String getDesc() {
		return desc;
	}

	public void setDesc(String desc) {
		this.desc = desc;
	}

	
			
}
