package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;

public class TblPCReqDetailDTO implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = -3633870378291532057L;
	private int id;	
	private int reqID;
	private int lineNum;
	private String description;
	private BigDecimal unitCost;
	private BigDecimal quantity;
	private Timestamp startDate;
	private Timestamp endDate;
	private Timestamp vendorDate;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public int getReqID() {
		return reqID;
	}
	public void setReqID(int reqID) {
		this.reqID = reqID;
	}
	public int getLineNum() {
		return lineNum;
	}
	public void setLineNum(int lineNum) {
		this.lineNum = lineNum;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public BigDecimal getUnitCost() {
		return unitCost;
	}
	public void setUnitCost(BigDecimal unitCost) {
		this.unitCost = unitCost;
	}
	public BigDecimal getQuantity() {
		return quantity;
	}
	public void setQuantity(BigDecimal quantity) {
		this.quantity = quantity;
	}
	public Timestamp getStartDate() {
		return startDate;
	}
	public void setStartDate(Timestamp startDate) {
		this.startDate = startDate;
	}
	public Timestamp getEndDate() {
		return endDate;
	}
	public void setEndDate(Timestamp endDate) {
		this.endDate = endDate;
	}
	public Timestamp getVendorDate() {
		return vendorDate;
	}
	public void setVendorDate(Timestamp vendorDate) {
		this.vendorDate = vendorDate;
	}
}
