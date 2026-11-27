package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.Date;

public class CostItemReceivingInfoDTO implements Serializable {

	private Integer receiptId;
	private Integer costItemId;
	private String ciId;
	private Timestamp receiveDate;
	private Double reQuantity;
	private Timestamp confirmDate;
	private Timestamp reDateFrom;
	private Timestamp reDateTo;
	private Boolean confirmFlag;
	private Double settledQuantity;
	private Double settledRemainingQuantity;

	public Integer getReceiptId() {
		return receiptId;
	}

	public void setReceiptId(Integer receiptId) {
		this.receiptId = receiptId;
	}

	public Integer getCostItemId() {
		return costItemId;
	}

	public void setCostItemId(Integer costItemId) {
		this.costItemId = costItemId;
	}

	public String getCiId() {
		return ciId;
	}

	public void setCiId(String ciId) {
		this.ciId = ciId;
	}

	public Timestamp getReceiveDate() {
		return receiveDate;
	}

	public void setReceiveDate(Timestamp receiveDate) {
		this.receiveDate = receiveDate;
	}

	public Double getReQuantity() {
		return reQuantity;
	}

	public void setReQuantity(Double reQuantity) {
		this.reQuantity = reQuantity;
	}

	public Timestamp getConfirmDate() {
		return confirmDate;
	}

	public void setConfirmDate(Timestamp confirmDate) {
		this.confirmDate = confirmDate;
	}

	public Timestamp getReDateFrom() {
		return reDateFrom;
	}

	public void setReDateFrom(Timestamp reDateFrom) {
		this.reDateFrom = reDateFrom;
	}

	public Timestamp getReDateTo() {
		return reDateTo;
	}

	public void setReDateTo(Timestamp reDateTo) {
		this.reDateTo = reDateTo;
	}

	public Boolean getConfirmFlag() {
		return confirmFlag;
	}

	public void setConfirmFlag(Boolean confirmFlag) {
		this.confirmFlag = confirmFlag;
	}

	public Double getSettledQuantity() {
		return settledQuantity;
	}

	public void setSettledQuantity(Double settledQuantity) {
		this.settledQuantity = settledQuantity;
	}

	public Double getSettledRemainingQuantity() {
		return settledRemainingQuantity;
	}

	public void setSettledRemainingQuantity(Double settledRemainingQuantity) {
		this.settledRemainingQuantity = settledRemainingQuantity;
	}

}
