package com.pccw.insight.is.exchange;

import java.io.Serializable;
import com.fasterxml.jackson.annotation.JsonProperty;


public class UnholdDisbursementRequest implements Serializable{


	/**
	 * 
	 */
	private static final long serialVersionUID = -7755843096658982364L;
	@JsonProperty("posted")
	private Boolean posted;
	@JsonProperty("disbursement_number")
	private String disbNo;
	@JsonProperty("database")
	private String database;
	public Boolean getPosted() {
		return posted;
	}
	public void setPosted(Boolean posted) {
		this.posted = posted;
	}
	public String getDisbNo() {
		return disbNo;
	}
	public void setDisbNo(String disbNo) {
		this.disbNo = disbNo;
	}
	public String getDatabase() {
		return database;
	}
	public void setDatabase(String database) {
		this.database = database;
	}
	
}
