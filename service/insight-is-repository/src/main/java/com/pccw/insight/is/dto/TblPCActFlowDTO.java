package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.math.BigDecimal;

public class TblPCActFlowDTO implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -6701537322655589975L;
	
	private int id;	
	private String levelInd;
	private int referenceID;
	private int sequence;
	private String role;
	private String actionUser;
	private String statusName;
	private BigDecimal amount1;
	private BigDecimal amount2;
	private String filter1;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getLevelInd() {
		return levelInd;
	}
	public void setLevelInd(String levelInd) {
		this.levelInd = levelInd;
	}
	public int getReferenceID() {
		return referenceID;
	}
	public void setReferenceID(int referenceID) {
		this.referenceID = referenceID;
	}
	public int getSequence() {
		return sequence;
	}
	public void setSequence(int sequence) {
		this.sequence = sequence;
	}
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	public String getActionUser() {
		return actionUser;
	}
	public void setActionUser(String actionUser) {
		this.actionUser = actionUser;
	}
	public String getStatusName() {
		return statusName;
	}
	public void setStatusName(String statusName) {
		this.statusName = statusName;
	}
	public BigDecimal getAmount1() {
		return amount1;
	}
	public void setAmount1(BigDecimal amount1) {
		this.amount1 = amount1;
	}
	public BigDecimal getAmount2() {
		return amount2;
	}
	public void setAmount2(BigDecimal amount2) {
		this.amount2 = amount2;
	}
	public String getFilter1() {
		return filter1;
	}
	public void setFilter1(String filter1) {
		this.filter1 = filter1;
	}	
}
