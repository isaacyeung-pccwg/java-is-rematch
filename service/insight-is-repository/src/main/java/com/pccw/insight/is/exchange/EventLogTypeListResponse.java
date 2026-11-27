package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class EventLogTypeListResponse implements Serializable{

			
	/**
	 * 
	 */
	private static final long serialVersionUID = 3345412593470489949L;
	
	
	@JsonProperty("event_log_type_list")
	private List<EventLogTypeResponse> eventLogTypeList;

	public List<EventLogTypeResponse> getEventLogTypeList() {
		return eventLogTypeList;
	}

	public void setEventLogTypeList(List<EventLogTypeResponse> eventLogTypeList) {
		this.eventLogTypeList = eventLogTypeList;
	}

}
