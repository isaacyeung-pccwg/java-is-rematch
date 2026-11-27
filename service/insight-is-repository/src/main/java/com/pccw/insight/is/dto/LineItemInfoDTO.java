package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.util.Date;

public class LineItemInfoDTO implements Serializable {
  
	/**
	 * 
	 */
	private static final long serialVersionUID = -7770406741749449801L;
	
	private Integer Id;
	private Integer currentStep;
	private String lineStatus;
	
	public Integer getId() {
		return Id;
	}
	public void setId(Integer id) {
		Id = id;
	}
	public Integer getCurrentStep() {
		return currentStep;
	}
	public void setCurrentStep(Integer currentStep) {
		this.currentStep = currentStep;
	}
	public String getLineStatus() {
		return lineStatus;
	}
	public void setLineStatus(String lineStatus) {
		this.lineStatus = lineStatus;
	}
		
}
