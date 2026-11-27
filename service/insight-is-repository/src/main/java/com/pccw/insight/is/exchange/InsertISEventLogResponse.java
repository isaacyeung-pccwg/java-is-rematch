package com.pccw.insight.is.exchange;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonProperty;

public class InsertISEventLogResponse implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 8275671411224609344L;

	@JsonProperty(value = "event_log_id")
	private int eventLogId;
	
	@JsonProperty(value = "send_email_result")
	private Boolean sendEmailResult = new Boolean(true);

	public int getEventLogId() {
		return eventLogId;
	}

	public void setEventLogId(int eventLogId) {
		this.eventLogId = eventLogId;
	}

	public Boolean getSendEmailResult() {
		return sendEmailResult;
	}

	public void setSendEmailResult(Boolean sendEmailResult) {
		this.sendEmailResult = sendEmailResult;
	}
	
}
