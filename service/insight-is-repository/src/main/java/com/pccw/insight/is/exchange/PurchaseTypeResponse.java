package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class PurchaseTypeResponse implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -384510633552702422L;
	
	
	@JsonProperty("type_name")
	private String typeName;
	
	@JsonProperty("sub_type")
	private List<SubTypeResponse> subType;


	public String getTypeName() {
		return typeName;
	}

	public void setTypeName(String typeName) {
		this.typeName = typeName;
	}

	public List<SubTypeResponse> getSubType() {
		return subType;
	}

	public void setSubType(List<SubTypeResponse> subType) {
		this.subType = subType;
	}

}
