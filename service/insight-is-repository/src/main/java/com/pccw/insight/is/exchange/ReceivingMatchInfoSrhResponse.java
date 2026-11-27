package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class ReceivingMatchInfoSrhResponse implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 415807755700332005L;

	@JsonProperty("id")
	private Long id;
	
	@JsonProperty("receiptId")
    private Long receiptId;
	
	@JsonProperty("reQuantity")
    private BigDecimal reQuantity;

	@JsonProperty("seQuantity")
    private BigDecimal seQuantity;
	
	@JsonProperty("remainQty")
    private BigDecimal remainQty;
	
	@JsonProperty("paQuantity")
	private String paQuantity;
	
	@JsonProperty("createDate")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
	private Date createDate;
	
    @JsonProperty("lastUpdDate")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private Date lastUpdDate;
    
    @JsonProperty("costItemId")
    private Long costItemId;
	
    @JsonProperty("receiveDate")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
	private Date receiveDate;
    
    @JsonProperty("confirmDate")
   	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
   	private Date confirmDate;
    
    @JsonProperty("reDateFrom")
   	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
   	private Date reDateFrom;
    
    @JsonProperty("reDateTo")
   	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
   	private Date reDateTo;
    
    @JsonProperty("createUserName")
    private String createUserName;
    
    @JsonProperty("updateUserName")
    private String updateUserName;
    
    @JsonProperty("createUser")
    private String createUser;
    
    @JsonProperty("lastUpdUser")
    private String lastUpdUser;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getReceiptId() {
		return receiptId;
	}

	public void setReceiptId(Long receiptId) {
		this.receiptId = receiptId;
	}

	public BigDecimal getReQuantity() {
		return reQuantity;
	}

	public void setReQuantity(BigDecimal reQuantity) {
		this.reQuantity = reQuantity;
	}

	public BigDecimal getSeQuantity() {
		return seQuantity;
	}

	public void setSeQuantity(BigDecimal seQuantity) {
		this.seQuantity = seQuantity;
	}

	public BigDecimal getRemainQty() {
		return remainQty;
	}

	public void setRemainQty(BigDecimal remainQty) {
		this.remainQty = remainQty;
	}

	public String getPaQuantity() {
		return paQuantity;
	}

	public void setPaQuantity(String paQuantity) {
		this.paQuantity = paQuantity;
	}

	public Date getCreateDate() {
		return createDate;
	}

	public void setCreateDate(Date createDate) {
		this.createDate = createDate;
	}

	public Date getLastUpdDate() {
		return lastUpdDate;
	}

	public void setLastUpdDate(Date lastUpdDate) {
		this.lastUpdDate = lastUpdDate;
	}

	public Long getCostItemId() {
		return costItemId;
	}

	public void setCostItemId(Long costItemId) {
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

	public Date getReDateFrom() {
		return reDateFrom;
	}

	public void setReDateFrom(Date reDateFrom) {
		this.reDateFrom = reDateFrom;
	}

	public Date getReDateTo() {
		return reDateTo;
	}

	public void setReDateTo(Date reDateTo) {
		this.reDateTo = reDateTo;
	}

	public String getCreateUserName() {
		return createUserName;
	}

	public void setCreateUserName(String createUserName) {
		this.createUserName = createUserName;
	}

	public String getUpdateUserName() {
		return updateUserName;
	}

	public void setUpdateUserName(String updateUserName) {
		this.updateUserName = updateUserName;
	}

	public String getCreateUser() {
		return createUser;
	}

	public void setCreateUser(String createUser) {
		this.createUser = createUser;
	}

	public String getLastUpdUser() {
		return lastUpdUser;
	}

	public void setLastUpdUser(String lastUpdUser) {
		this.lastUpdUser = lastUpdUser;
	}
    
    
}
