package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class DisbursementNumberListDTO implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 5912374786126351220L;


	
	@JsonProperty("disbursement_number")
	private String disbursementNumber;
	
	@JsonProperty("database")
	private String database;

	public String getDisbursementNumber() {
		return disbursementNumber;
	}

	public void setDisbursementNumber(String disbursementNumber) {
		this.disbursementNumber = disbursementNumber;
	}

	public String getDatabase() {
		return database;
	}

	public void setDatabase(String database) {
		this.database = database;
	}
	


	
	
	



}
