package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class CNOriginalReceivingDetailRequest implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -5036012396494373952L;
	
	@JsonProperty("id")
	private Integer id;
	
	@JsonProperty("ci_match_id")
	private Integer ciMatchID;
	
	@JsonProperty("ci_match_receipt_id")
	private Integer ciMatchReceiptID;
	
	@JsonProperty(value = "original_invoice_id")
	private Integer originalInvoiceId;
	
	@JsonProperty(value = "receipt_id")
	private Integer receiptId;
	
	@JsonProperty(value = "cost_item_id")
	private Integer costItemId;
	
	@JsonProperty(value = "receive_date")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd" , timezone = "GMT+8")
	private Date receiveDate;
	
	@JsonProperty(value = "confirm_date")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd" , timezone = "GMT+8")
	private Date confirmDate;
	
	@JsonProperty(value = "date_from")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd" , timezone = "GMT+8")
	private Date dateFrom;
	
	@JsonProperty(value = "date_to")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd" , timezone = "GMT+8")
	private Date dateTo;
	
	@JsonProperty(value = "confirm_flag")
	private Boolean confirmFlag;
	
	@JsonProperty(value = "handshake_flag")
	private Boolean handshakeFlag;
	
	@JsonProperty(value = "epicor_receipt_id")
	private String epicorReceiptId;
	
	@JsonProperty(value = "paid_quautity")
	private Double paidQuautity;
	
	@JsonProperty(value = "credited_quantity")
	private Double creditedQuantity;
	
	@JsonProperty(value = "credited_remaining_quantity")
	private Double creditedRemainingQuantity;
	
	@JsonProperty(value = "create_date")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd" , timezone = "GMT+8")
	private Date createDate;
	
	@JsonProperty(value = "last_update_user")
	private String lastUpdateUser;
	
	@JsonProperty(value = "last_update_user_fullname")
	private String lastUpdateUserFullname;

	public Integer getOriginalInvoiceId() {
		return originalInvoiceId;
	}

	public void setOriginalInvoiceId(Integer originalInvoiceId) {
		this.originalInvoiceId = originalInvoiceId;
	}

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

	public Date getReceiveDate() {
		return receiveDate;
	}

	public void setReceiveDate(Date receiveDate) {
		this.receiveDate = receiveDate;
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

	public Boolean getHandshakeFlag() {
		return handshakeFlag;
	}

	public void setHandshakeFlag(Boolean handshakeFlag) {
		this.handshakeFlag = handshakeFlag;
	}

	public String getEpicorReceiptId() {
		return epicorReceiptId;
	}

	public void setEpicorReceiptId(String epicorReceiptId) {
		this.epicorReceiptId = epicorReceiptId;
	}

	public Double getPaidQuautity() {
		return paidQuautity;
	}

	public void setPaidQuautity(Double paidQuautity) {
		this.paidQuautity = paidQuautity;
	}

	public Double getCreditedQuantity() {
		return creditedQuantity;
	}

	public void setCreditedQuantity(Double creditedQuantity) {
		this.creditedQuantity = creditedQuantity;
	}

	public Double getCreditedRemainingQuantity() {
		return creditedRemainingQuantity;
	}

	public void setCreditedRemainingQuantity(Double creditedRemainingQuantity) {
		this.creditedRemainingQuantity = creditedRemainingQuantity;
	}

	public Date getCreateDate() {
		return createDate;
	}

	public void setCreateDate(Date createDate) {
		this.createDate = createDate;
	}

	public String getLastUpdateUser() {
		return lastUpdateUser;
	}

	public void setLastUpdateUser(String lastUpdateUser) {
		this.lastUpdateUser = lastUpdateUser;
	}

	public String getLastUpdateUserFullname() {
		return lastUpdateUserFullname;
	}

	public void setLastUpdateUserFullname(String lastUpdateUserFullname) {
		this.lastUpdateUserFullname = lastUpdateUserFullname;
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

	public Integer getCiMatchReceiptID() {
		return ciMatchReceiptID;
	}

	public void setCiMatchReceiptID(Integer ciMatchReceiptID) {
		this.ciMatchReceiptID = ciMatchReceiptID;
	}
}
