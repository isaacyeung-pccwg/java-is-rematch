package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class CostItemReceivingInfoResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 2952282855600196722L;
	@JsonProperty("receipt_id")
	private Integer receiptId;
	@JsonProperty("cost_item_id")
	private Integer costItemId;
	@JsonProperty("ci_id")
	private String ciId;
	@JsonProperty("receive_date")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd", timezone = "GMT+8")
	private Date receiveDate;
	@JsonProperty("receipt_quantity")
	private Double receiptQuantity;
	@JsonProperty("confirm_date")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd", timezone = "GMT+8")
	private Date confirmDate;
	@JsonProperty("date_from")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd", timezone = "GMT+8")
	private Date dateFrom;
	@JsonProperty("date_to")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd", timezone = "GMT+8")
	private Date dateTo;

	@JsonProperty("confirm_flag")
	private Boolean confirmFlag;
	@JsonProperty("settled_quantity")
	private Double settledQuantity;
	@JsonProperty("settled_remaining_quantity")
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

	public Date getReceiveDate() {
		return receiveDate;
	}

	public void setReceiveDate(Date receiveDate) {
		this.receiveDate = receiveDate;
	}

	public Double getReceiptQuantity() {
		return receiptQuantity;
	}

	public void setReceiptQuantity(Double receiptQuantity) {
		this.receiptQuantity = receiptQuantity;
	}

	public Date getConfirmDate() {
		return confirmDate;
	}

	public void setConfirmDate(Date confirmDate) {
		this.confirmDate = confirmDate;
	}

	public Date getDateFrom() {
		return dateFrom;
	}

	public void setDateFrom(Date dateFrom) {
		this.dateFrom = dateFrom;
	}

	public Date getDateTo() {
		return dateTo;
	}

	public void setDateTo(Date dateTo) {
		this.dateTo = dateTo;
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
