package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class CNReceivingInfoResponse implements Serializable{

	private static final long serialVersionUID = 7481605904520340300L;
	
	@JsonProperty("id")
	private Integer id;
	
	@JsonProperty("ci_match_id")
	private Integer ciMatchID;
	
	@JsonProperty("ci_match_receipt_id")
	private Integer ciMatchReceiptID;
	
	@JsonProperty("receipt_id")
	private Integer receiptID;
	
	@JsonProperty(value = "confirm_date")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd" , timezone = "GMT+8")
	private Date confirmDate;
	
	@JsonProperty(value = "date_from")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd" , timezone = "GMT+8")
	private Date dateFrom;

	@JsonProperty(value = "date_to")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd" , timezone = "GMT+8")
	private Date dateTo;
	
	@JsonProperty(value = "paid_quantity")
	private Double paidQuantity;
	
	@JsonProperty(value = "credited_quantity")
	private Double creditedQuantity;
	
	@JsonProperty(value = "creditied_remaining_quantity")
	private Double creditiedRemainingQuantity;
	
	@JsonProperty(value = "credit_quantity")
	private Double creditQuantity;
	
	@JsonProperty(value = "create_user")
	private String createUser;
	
	@JsonProperty(value = "create_user_fullname")
	private String createUserFullname;
	
	@JsonProperty(value = "create_date")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss" , timezone = "GMT+8")
	private Timestamp createDate;
	
	@JsonProperty(value = "last_update_user")
	private String lastUpdateUser;
	
	@JsonProperty(value = "last_update_user_fullname")
	private String lastUpdateUserFullname;
	
	@JsonProperty(value = "last_update_date")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss" , timezone = "GMT+8")
	private Timestamp lastUpdateDate;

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

	public Double getPaidQuantity() {
		return paidQuantity;
	}

	public void setPaidQuantity(Double paidQuantity) {
		this.paidQuantity = paidQuantity;
	}

	public Double getCreditedQuantity() {
		return creditedQuantity;
	}

	public void setCreditedQuantity(Double creditedQuantity) {
		this.creditedQuantity = creditedQuantity;
	}

	public Double getCreditiedRemainingQuantity() {
		return creditiedRemainingQuantity;
	}

	public void setCreditiedRemainingQuantity(Double creditiedRemainingQuantity) {
		this.creditiedRemainingQuantity = creditiedRemainingQuantity;
	}

	public Double getCreditQuantity() {
		return creditQuantity;
	}

	public void setCreditQuantity(Double creditQuantity) {
		this.creditQuantity = creditQuantity;
	}

	public String getCreateUser() {
		return createUser;
	}

	public void setCreateUser(String createUser) {
		this.createUser = createUser;
	}

	public String getCreateUserFullname() {
		return createUserFullname;
	}

	public void setCreateUserFullname(String createUserFullname) {
		this.createUserFullname = createUserFullname;
	}

	public Timestamp getCreateDate() {
		return createDate;
	}
	public void setCreateDate(Timestamp createDate) {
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

	public Timestamp getLastUpdateDate() {
		return lastUpdateDate;
	}

	public void setLastUpdateDate(Timestamp lastUpdateDate) {
		this.lastUpdateDate = lastUpdateDate;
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

	public Integer getReceiptID() {
		return receiptID;
	}

	public void setReceiptID(Integer receiptID) {
		this.receiptID = receiptID;
	}
	
}
