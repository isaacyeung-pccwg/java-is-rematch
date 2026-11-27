package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.Date;
import java.util.Objects;

public class InvoiceLineItemStatusDTO implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1972552103045642586L;

	private String lineStatus;

	private Integer currentStep;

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
	
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((currentStep == null) ? 0 : currentStep.hashCode());
		result = prime * result + ((lineStatus == null) ? 0 : lineStatus.hashCode());
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}
		if (obj == null) {
			return false;
		}
		if (!(obj instanceof InvoiceLineItemStatusDTO)) {
			return false;
		}
		InvoiceLineItemStatusDTO other = (InvoiceLineItemStatusDTO) obj;
		
		// custom null to empty
		if (lineStatus == null) {
			lineStatus = "";
		}
		
		if (other.lineStatus == null) {
			other.lineStatus = "";
		}
		
		if (currentStep == null) {
			if (other.currentStep != null) {
				return false;
			}
		} else if (!currentStep.equals(other.currentStep)) {
			return false;
		}
		if (lineStatus == null) {
			if (other.lineStatus != null) {
				return false;
			}
		} else if (!lineStatus.equals(other.lineStatus)) {
			return false;
		}
		return true;
	}

	@Override
	public String toString() {
		return "InvoiceLineItemStatusDTO [lineStatus=" + lineStatus + ", currentStep=" + currentStep + "]";
	}
	
	

}
