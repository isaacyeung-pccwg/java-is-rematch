package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class LineItemStatusResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 112985100532007336L;

	@JsonProperty("status")
	private String status;

	@JsonProperty("line_status")
	private String lineStatus;

	@JsonProperty("current_step")
	private Integer currentStep;

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getLineStatus() {
		return lineStatus;
	}

	public void setLineStatus(String lineStatus) {
		this.lineStatus = lineStatus;
	}

	public Integer getCurrentStep() {
		return currentStep;
	}

	public void setCurrentStep(Integer currentStep) {
		this.currentStep = currentStep;
	}

}
