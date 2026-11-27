package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

public class ISVoucherDTO implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 7274242595961125988L;

	private String handshakeType;

	private String epicorNextVoucherNo;

	private String epicorNextDmNo;
	
	private Double voucherTotalAmount;
	
	private Double dmTotalAmount;
	
	private Date dateApplied;
	
	private Integer budgetHeaderId;
	
	private List<ISVoucherMatchCiDTO> matchCiList;

	public String getHandshakeType() {
		return handshakeType;
	}

	public void setHandshakeType(String handshakeType) {
		this.handshakeType = handshakeType;
	}

	public String getEpicorNextVoucherNo() {
		return epicorNextVoucherNo;
	}

	public void setEpicorNextVoucherNo(String epicorNextVoucherNo) {
		this.epicorNextVoucherNo = epicorNextVoucherNo;
	}

	public String getEpicorNextDmNo() {
		return epicorNextDmNo;
	}

	public void setEpicorNextDmNo(String epicorNextDmNo) {
		this.epicorNextDmNo = epicorNextDmNo;
	}

	public Double getVoucherTotalAmount() {
		return voucherTotalAmount;
	}

	public void setVoucherTotalAmount(Double voucherTotalAmount) {
		this.voucherTotalAmount = voucherTotalAmount;
	}

	public Double getDmTotalAmount() {
		return dmTotalAmount;
	}

	public void setDmTotalAmount(Double dmTotalAmount) {
		this.dmTotalAmount = dmTotalAmount;
	}

	public Date getDateApplied() {
		return dateApplied;
	}

	public void setDateApplied(Date dateApplied) {
		this.dateApplied = dateApplied;
	}

	public Integer getBudgetHeaderId() {
		return budgetHeaderId;
	}

	public void setBudgetHeaderId(Integer budgetHeaderId) {
		this.budgetHeaderId = budgetHeaderId;
	}

	public List<ISVoucherMatchCiDTO> getMatchCiList() {
		return matchCiList;
	}

	public void setMatchCiList(List<ISVoucherMatchCiDTO> matchCiList) {
		this.matchCiList = matchCiList;
	}
	
	
}
