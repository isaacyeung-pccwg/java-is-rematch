package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class ISVoucherRequest implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 7274242595961125988L;

	@JsonProperty("handshake_type")
	private String handshakeType;

	@JsonProperty("epicor_next_voucher_no")
	private String epicorNextVoucherNo;

	@JsonProperty("epicor_next_dm_no")
	private String epicorNextDmNo;
	
	@JsonProperty("voucher_total_amount")
	private Double voucherTotalAmount;
	
	@JsonProperty("dm_total_amount")
	private Double dmTotalAmount;
	
	@JsonProperty("date_applied")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
	private Date dateApplied;
	
	@JsonProperty("budget_header_id")
	private Integer budgetHeaderId;
	
	@JsonProperty("match_ci_list")
	private List<ISVoucherMatchCiRequest> matchCiList;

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

	public List<ISVoucherMatchCiRequest> getMatchCiList() {
		return matchCiList;
	}

	public void setMatchCiList(List<ISVoucherMatchCiRequest> matchCiList) {
		this.matchCiList = matchCiList;
	}
}
