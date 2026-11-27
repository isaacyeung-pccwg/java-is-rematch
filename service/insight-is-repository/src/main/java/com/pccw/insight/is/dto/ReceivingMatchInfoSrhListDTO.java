package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class ReceivingMatchInfoSrhListDTO implements Serializable {

	private static final long serialVersionUID = 8907264816221729350L;

	
	private String username;
	private Integer offset;
	private Integer limit;
	private String sortBy;
	private String sortSequence;
	private Integer totalCount;
	
	private Long matchCiId;
	private Long costItemId;
	
	private Long id;
    private Long receiptId;
    private BigDecimal reQuantity;
    private BigDecimal seQuantity;
    private BigDecimal remainQty;
	private String paQuantity;
	private Date createDate;
    private Date lastUpdDate;
	private Date receiveDate;
   	private Date confirmDate;
   	private Date reDateFrom;
   	private Date reDateTo;
    private String createUserName;
    private String updateUserName;
    private String createUser;
    private String lastUpdUser;
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public Integer getOffset() {
		return offset;
	}
	public void setOffset(Integer offset) {
		this.offset = offset;
	}
	public Integer getLimit() {
		return limit;
	}
	public void setLimit(Integer limit) {
		this.limit = limit;
	}
	public String getSortBy() {
		return sortBy;
	}
	public void setSortBy(String sortBy) {
		this.sortBy = sortBy;
	}
	public String getSortSequence() {
		return sortSequence;
	}
	public void setSortSequence(String sortSequence) {
		this.sortSequence = sortSequence;
	}
	public Integer getTotalCount() {
		return totalCount;
	}
	public void setTotalCount(Integer totalCount) {
		this.totalCount = totalCount;
	}
	public Long getMatchCiId() {
		return matchCiId;
	}
	public void setMatchCiId(Long matchCiId) {
		this.matchCiId = matchCiId;
	}
	public Long getCostItemId() {
		return costItemId;
	}
	public void setCostItemId(Long costItemId) {
		this.costItemId = costItemId;
	}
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