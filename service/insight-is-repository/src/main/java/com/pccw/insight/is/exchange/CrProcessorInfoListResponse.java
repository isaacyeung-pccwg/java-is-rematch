package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class CrProcessorInfoListResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 5159218239990814542L;
	@JsonProperty("processors")
	private List<CrProcessorInfoResponse> processors;

	public List<CrProcessorInfoResponse> getProcessors() {
		return processors;
	}

	public void setProcessors(List<CrProcessorInfoResponse> processors) {
		this.processors = processors;
	}

}
