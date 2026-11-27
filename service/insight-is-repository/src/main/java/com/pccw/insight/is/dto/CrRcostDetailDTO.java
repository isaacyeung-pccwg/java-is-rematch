package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.util.Date;

public class CrRcostDetailDTO implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -3071367817422297045L;
	private Integer payAll;
	private Integer ptnrPayLogID;

	private Double amount;

	public Integer getPayAll() {
		return payAll;
	}

	public void setPayAll(Integer payAll) {
		this.payAll = payAll;
	}

	public Integer getPtnrPayLogID() {
		return ptnrPayLogID;
	}

	public void setPtnrPayLogID(Integer ptnrPayLogID) {
		this.ptnrPayLogID = ptnrPayLogID;
	}

	public Double getAmount() {
		return amount;
	}

	public void setAmount(Double amount) {
		this.amount = amount;
	}

}
