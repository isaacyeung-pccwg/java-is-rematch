package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class InsertISEventLogListRequest implements Serializable {
	
	private static final long serialVersionUID = 8989357764343412970L;
	
	@JsonProperty("event_log_list")
	private List<InsertISEventLogRequest> eventLogList;

	public List<InsertISEventLogRequest> getEventLogList() {
		return eventLogList;
	}

	public void setEventLogList(List<InsertISEventLogRequest> eventLogList) {
		this.eventLogList = eventLogList;
	}

}
