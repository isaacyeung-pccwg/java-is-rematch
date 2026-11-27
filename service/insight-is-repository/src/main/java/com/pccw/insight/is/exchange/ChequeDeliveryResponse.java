
package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class ChequeDeliveryResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -5701721578632949625L;
	@JsonProperty("name")
	private String name;
	@JsonProperty("login_name")
	private String loginName;
	@JsonProperty("pmt_reference")
	private String pmtReference;
	@JsonProperty("log")
	private String log;
	@JsonProperty("date")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd", timezone = "GMT+8")

	private Date date;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getLoginName() {
		return loginName;
	}

	public void setLoginName(String loginName) {
		this.loginName = loginName;
	}

	public String getLog() {
		return log;
	}

	public void setLog(String log) {
		this.log = log;
	}

	public Date getDate() {
		return date;
	}

	public void setDate(Date date) {
		this.date = date;
	}

	public String getPmtReference() {
		return pmtReference;
	}

	public void setPmtReference(String pmtReference) {
		this.pmtReference = pmtReference;
	}

}
