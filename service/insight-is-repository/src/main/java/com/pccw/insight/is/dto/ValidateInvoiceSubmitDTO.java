package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.Date;

public class ValidateInvoiceSubmitDTO implements Serializable, Comparable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -452102597369942066L;

	private Integer lineItemId;
	private Integer lineItemCurStep;
	private String lineItemStatus;

	public Integer getLineItemId() {
		return lineItemId;
	}

	public void setLineItemId(Integer lineItemId) {
		this.lineItemId = lineItemId;
	}

	public Integer getLineItemCurStep() {
		return lineItemCurStep;
	}

	public void setLineItemCurStep(Integer lineItemCurStep) {
		this.lineItemCurStep = lineItemCurStep;
	}

	public String getLineItemStatus() {
		return lineItemStatus;
	}

	public void setLineItemStatus(String lineItemStatus) {
		this.lineItemStatus = lineItemStatus;
	}

	@Override
	public int compareTo(Object o) {
		// TODO Auto-generated method stub
		return 0;
	}

}
