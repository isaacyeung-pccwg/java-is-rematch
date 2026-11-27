package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonProperty;

public class AttachLinkResponse implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = -6104505823869106720L;
	@JsonProperty("cr_id")
	private String crId;
	@JsonProperty("vendor")
	private String vendor;
	@JsonProperty("file_name")
	private String fileName;

	public String getCrId() {
		return crId;
	}

	public void setCrId(String crId) {
		this.crId = crId;
	}

	public String getVendor() {
		return vendor;
	}

	public void setVendor(String vendor) {
		this.vendor = vendor;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

}
