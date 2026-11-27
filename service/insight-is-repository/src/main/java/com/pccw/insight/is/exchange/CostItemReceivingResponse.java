package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class CostItemReceivingResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 4431007469712300229L;
	
	@JsonProperty("id")
	private Integer id;
	
	@JsonProperty("ci_match_id")
	private Integer ciMatchID;
	
	@JsonProperty("ci_match_receipt_id")
	private Integer ciMatchReceiptID;
	
	@JsonProperty("receipt_id")
	private Integer receiptID;
	
	@JsonProperty("cost_item_id")
	private Integer costItemID;
	
	@JsonProperty("receive_date")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd", timezone = "GMT+8")
	private Date receiveDate;

	@JsonProperty("confirm_date")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd", timezone = "GMT+8")
	private Date confirmDate;
	
	@JsonProperty("date_from")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd", timezone = "GMT+8")
	private Date dateFrom;
	
	@JsonProperty("date_to")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd", timezone = "GMT+8")
	private Date dateTo;

	@JsonProperty("quantity")
	private BigDecimal quantity;
	
	@JsonProperty("settled_quantity")
	private BigDecimal settledQuantity;
	
	@JsonProperty("settled_remaining_quantity")
	private BigDecimal settledRemainingQuantity;
	
	@JsonProperty("pay_quantity")
	private BigDecimal payQuantity;

	@JsonProperty("create_date")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
	private Date createDate;
	
	@JsonProperty("create_user")
	private String createUser;
	
	@JsonProperty("last_update_date")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
	private Date lastUpdateDate;
	
	@JsonProperty("last_update_user")
	private String lastUpdateUser;
	
	@JsonProperty("confirm_flag")
	private Integer confirmFlag;
	
	@JsonProperty("handshake_flag")
	private Integer handshakeFlag;
	
	@JsonProperty("epicor_receipt_id")
	private Integer epicorReceiptID;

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

	public BigDecimal getQuantity() {
		return quantity;
	}

	public void setQuantity(BigDecimal quantity) {
		this.quantity = quantity;
	}

	public BigDecimal getSettledQuantity() {
		return settledQuantity;
	}

	public void setSettledQuantity(BigDecimal settledQuantity) {
		this.settledQuantity = settledQuantity;
	}

	public BigDecimal getSettledRemainingQuantity() {
		return settledRemainingQuantity;
	}

	public void setSettledRemainingQuantity(BigDecimal settledRemainingQuantity) {
		this.settledRemainingQuantity = settledRemainingQuantity;
	}

	public BigDecimal getPayQuantity() {
		return payQuantity;
	}

	public void setPayQuantity(BigDecimal payQuantity) {
		this.payQuantity = payQuantity;
	}

	public Date getCreateDate() {
		return createDate;
	}

	public void setCreateDate(Date createDate) {
		this.createDate = createDate;
	}

	public String getCreateUser() {
		return createUser;
	}

	public void setCreateUser(String createUser) {
		this.createUser = createUser;
	}

	public Date getLastUpdateDate() {
		return lastUpdateDate;
	}

	public void setLastUpdateDate(Date lastUpdateDate) {
		this.lastUpdateDate = lastUpdateDate;
	}

	public String getLastUpdateUser() {
		return lastUpdateUser;
	}

	public void setLastUpdateUser(String lastUpdateUser) {
		this.lastUpdateUser = lastUpdateUser;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Integer getCiMatchID() {
		return ciMatchID;
	}

	public void setCiMatchID(Integer ciMatchID) {
		this.ciMatchID = ciMatchID;
	}

	public Integer getReceiptID() {
		return receiptID;
	}

	public void setReceiptID(Integer receiptID) {
		this.receiptID = receiptID;
	}

	public Integer getCostItemID() {
		return costItemID;
	}

	public void setCostItemID(Integer costItemID) {
		this.costItemID = costItemID;
	}

	public Date getReceiveDate() {
		return receiveDate;
	}

	public void setReceiveDate(Date receiveDate) {
		this.receiveDate = receiveDate;
	}

	public Integer getConfirmFlag() {
		return confirmFlag;
	}

	public void setConfirmFlag(Integer confirmFlag) {
		this.confirmFlag = confirmFlag;
	}

	public Integer getHandshakeFlag() {
		return handshakeFlag;
	}

	public void setHandshakeFlag(Integer handshakeFlag) {
		this.handshakeFlag = handshakeFlag;
	}

	public Integer getEpicorReceiptID() {
		return epicorReceiptID;
	}

	public void setEpicorReceiptID(Integer epicorReceiptID) {
		this.epicorReceiptID = epicorReceiptID;
	}

	public Integer getCiMatchReceiptID() {
		return ciMatchReceiptID;
	}

	public void setCiMatchReceiptID(Integer ciMatchReceiptID) {
		this.ciMatchReceiptID = ciMatchReceiptID;
	}
}
