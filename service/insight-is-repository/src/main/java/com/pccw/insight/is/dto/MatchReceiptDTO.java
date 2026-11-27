package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.Calendar;

public class MatchReceiptDTO implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 5391234321616535626L;
	
	
	private int id;
	private Integer ciMatchId;
	private Integer receiptId;
	private BigDecimal matchQty;
	private String createUser;
	private Timestamp createDate;
	private String lastUpdUser;
	private Timestamp lastUpdDate;

	public int getId() {
		return id;
	}
	
	public void setId(int id) {
		this.id = id;
	}

	public Integer getCiMatchId() {
		return ciMatchId;
	}

	public void setCiMatchId(Integer ciMatchId) {
		this.ciMatchId = ciMatchId;
	}

	public Integer getReceiptId() {
		return receiptId;
	}

	public void setReceiptId(Integer receiptId) {
		this.receiptId = receiptId;
	}

	public BigDecimal getMatchQty() {
		return matchQty;
	}

	public void setMatchQty(BigDecimal matchQty) {
		this.matchQty = matchQty;
	}

	public String getCreateUser() {
		return createUser;
	}

	public void setCreateUser(String createUser) {
		this.createUser = createUser;
	}

	public Timestamp getCreateDate() {
		return createDate;
	}

	public void setCreateDate(Timestamp createDate) {
		this.createDate = createDate;
	}

	public String getLastUpdUser() {
		return lastUpdUser;
	}

	public void setLastUpdUser(String lastUpdUser) {
		this.lastUpdUser = lastUpdUser;
	}

	public Timestamp getLastUpdDate() {
		return lastUpdDate;
	}

	public void setLastUpdDate(Timestamp lastUpdDate) {
		this.lastUpdDate = lastUpdDate;
	}
	
	
}
