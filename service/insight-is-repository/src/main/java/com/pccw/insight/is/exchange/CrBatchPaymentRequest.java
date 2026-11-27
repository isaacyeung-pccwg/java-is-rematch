package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class CrBatchPaymentRequest implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -682041136611718101L;

	@JsonProperty("cr_id")
	private Integer crId;

	@JsonProperty("process_date")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd", timezone = "GMT+8")

	private Date processDate;
	@JsonProperty("reference")
	private String reference;

	public Integer getCrId() {
		return crId;
	}

	public void setCrId(Integer crId) {
		this.crId = crId;
	}

	public Date getProcessDate() {
		return processDate;
	}

	public void setProcessDate(Date processDate) {
		this.processDate = processDate;
	}

	public String getReference() {
		return reference;
	}

	public void setReference(String reference) {
		this.reference = reference;
	}

}
