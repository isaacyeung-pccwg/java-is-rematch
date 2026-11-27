package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.util.Date;

public class CrDebtorDTO implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -3238791444464678317L;
	private Integer debtorID;
	private String coName;
	private Integer id;

	public Integer getDebtorID() {
		return debtorID;
	}

	public void setDebtorID(Integer debtorID) {
		this.debtorID = debtorID;
	}

	public String getCoName() {
		return coName;
	}

	public void setCoName(String coName) {
		this.coName = coName;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

}
