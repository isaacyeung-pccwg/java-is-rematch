package com.pccw.insight.is.exchange;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonProperty;

public class CrDenyResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 9075418861535494023L;

	@JsonProperty(value = "send_email_result")
	private Boolean sendEmailResult = new Boolean(true);

	public Boolean getSendEmailResult() {
		return sendEmailResult;
	}

	public void setSendEmailResult(Boolean sendEmailResult) {
		this.sendEmailResult = sendEmailResult;
	}

}
