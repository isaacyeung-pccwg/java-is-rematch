package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonProperty;

public class MatchedCostItemInfoDTO implements Serializable {

	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1190166228745936994L;
	
	private Integer id;
	
	private String itemCode;
	
	private String partNum;
	
	private String poNum;
	
	private String reqDetailID;
	
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getItemCode() {
		return itemCode;
	}
	public void setItemCode(String itemCode) {
		this.itemCode = itemCode;
	}
	public String getPartNum() {
		return partNum;
	}
	public void setPartNum(String partNum) {
		this.partNum = partNum;
	}
	public String getPoNum() {
		return poNum;
	}
	public void setPoNum(String poNum) {
		this.poNum = poNum;
	}
	public String getReqDetailID() {
		return reqDetailID;
	}
	public void setReqDetailID(String reqDetailID) {
		this.reqDetailID = reqDetailID;
	}
	
	
	
	
}
