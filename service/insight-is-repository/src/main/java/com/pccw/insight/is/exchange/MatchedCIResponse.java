package com.pccw.insight.is.exchange;

import java.io.Serializable;
import com.fasterxml.jackson.annotation.JsonProperty;

public class MatchedCIResponse implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 6492628361618603536L;
	
	@JsonProperty("matched_count")
	private int matchedCount;

	public int getMatchedCount() {
		return matchedCount;
	}

	public void setMatchedCount(int matchedCount) {
		this.matchedCount = matchedCount;
	}
	
}
