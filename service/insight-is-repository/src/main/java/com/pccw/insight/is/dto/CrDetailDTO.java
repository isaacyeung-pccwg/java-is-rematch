package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.util.Date;

public class CrDetailDTO implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 4686043357891915538L;
	private Integer chqReqId;
	private String customer;
	private String customerName;
	private Integer circuitId;
	private String circuitPrefix;
	private Double amount;

	public Integer getChqReqId() {
		return chqReqId;
	}

	public void setChqReqId(Integer chqReqId) {
		this.chqReqId = chqReqId;
	}

	public String getCustomer() {
		return customer;
	}

	public void setCustomer(String customer) {
		this.customer = customer;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public Integer getCircuitId() {
		return circuitId;
	}

	public void setCircuitId(Integer circuitId) {
		this.circuitId = circuitId;
	}

	public String getCircuitPrefix() {
		return circuitPrefix;
	}

	public void setCircuitPrefix(String circuitPrefix) {
		this.circuitPrefix = circuitPrefix;
	}

	public Double getAmount() {
		return amount;
	}

	public void setAmount(Double amount) {
		this.amount = amount;
	}
	
}
