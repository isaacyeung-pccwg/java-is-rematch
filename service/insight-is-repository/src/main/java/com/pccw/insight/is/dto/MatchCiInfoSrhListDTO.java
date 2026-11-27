package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonProperty;

public class MatchCiInfoSrhListDTO implements Serializable {

	private static final long serialVersionUID = 8907264816221729350L;

	
	private String username;
	private Integer offset;
	private Integer limit;
	private String sortBy;
	private String sortSequence;
	private Integer totalCount;
	
	private Integer id;
	private Long matchCiId;
	private String costTypeDesc;
	private String fullCiId;
	private String ponum;
	private String poLineNum;
	private String itemstatus;
	private Date startdate;
	private Date enddate;
	private Integer previd;
	private Integer signedCo;
	private String vendorCode;
	private String glCode;
	private String srNum;
	private String description;
	private String vendorCircuitId;
	private String vendorDocNum;
	private String currency;
	private BigDecimal unitCost;
	private Integer quantity;
	
	private BigDecimal ciExchangeRate;
	
	private BigDecimal amount;
    private BigDecimal usdAmount;
	
	private BigDecimal reQuantity;
	private BigDecimal reAmount;
	private BigDecimal reAmountUsd;
	
	private BigDecimal seQuantity;
	private BigDecimal seAmount;
	private BigDecimal seAmountUsd;
	
	private BigDecimal paQuantity;
	private BigDecimal paAmount;
	private BigDecimal paAmountUsd;
	
	
	private Long voucherId;
	private Long voucherLine;
	
    private String requestUser;
    private String reqId;
    private String pccwgServiceId;
    private String coName;
    private String staffName;
    
    private String createUserName;
    private String updateUserName;
    private Date createDate;
    private Date lastUpdDate;
    
    //searching critieria /input
    private String costItemId;
    private String vendorRef;
    private Long invLineId;
	
	
	/*
	private String creatorRegion;
	private String payToCode;
	private String invoiceID;
	private String invoiceDisplayID;
	private Integer signedCompanyID;
	private String vendorCode;
	private String vendorGroup;
	private Boolean overDue;
	private Integer invoiceIDFrom;
	private Integer invoiceIDTo;
	private String paymentFlag;
	private String invoiceNo;
	private Date invoiceDateFrom;
	private Date invoiceDateTo;
	private Boolean vipVendor;
	private Date paymentDueDateFrom;
	private Date paymentDueDateTo;
	private Date statusChangeFrom;
	private Date statusChangeTo;
	private String status;
	private String creator;
	private String cnVerifier;
	private String functionalVerifier;
	private String costItemID;
	private String vendorRef;
	private String poNum;
	private String projectNum;
	private String srNum;
	private String prID;
	private Boolean isMyAction;
	private Boolean countOnly;
	private Integer offset;
	private Integer limit;
	private String sortBy;
	private String sortSequence;
	private Boolean ciFlag = false;
	private Boolean prFlag = false;
	private String filter1;
	private List<String> idList;
	private Integer totalCount;
	private String createUser;
	private Timestamp createDate;
	private String lastUpdateUser;
	private Timestamp lastUpdateDate;
	private String chargeToCompany;
	private String vendorName;
	private Date invoiceReceivedDate;
	private Date invoiceDate;
	private Date paymentDueDate;
	private String currency;
	private List<String> role;
	private List<String> sequence;
	private List<String> groupId;
	private String paymentType;
	private String paymentProcessor;
	private String voucherProcessor;
	private Integer invoiceIDInt;
	private List<Integer> idArray;
	private List<String> statusList;
	private String vipVendorFlag;
	private double invAmount;
	private Integer invCurrentStep;
	private Integer crFiltered;
	private String username;
	private String vendorType;
	
	private String[] filter1List;
	private List<String> loginNames;
	*/
	
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	
	
	
	public String getPonum() {
		return ponum;
	}
	public void setPonum(String ponum) {
		this.ponum = ponum;
	}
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
	public Date getStartdate() {
		return startdate;
	}
	public void setStartdate(Date startdate) {
		this.startdate = startdate;
	}
	public Date getEnddate() {
		return enddate;
	}
	public void setEnddate(Date enddate) {
		this.enddate = enddate;
	}
	public String getItemstatus() {
		return itemstatus;
	}
	public void setItemstatus(String itemstatus) {
		this.itemstatus = itemstatus;
	}
	public Integer getPrevid() {
		return previd;
	}
	public void setPrevid(Integer previd) {
		this.previd = previd;
	}
	public Integer getSignedCo() {
		return signedCo;
	}
	public void setSignedCo(Integer signedCo) {
		this.signedCo = signedCo;
	}
	public String getVendorCode() {
		return vendorCode;
	}
	public void setVendorCode(String vendorCode) {
		this.vendorCode = vendorCode;
	}
	public String getSrNum() {
		return srNum;
	}
	public void setSrNum(String srNum) {
		this.srNum = srNum;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getVendorCircuitId() {
		return vendorCircuitId;
	}
	public void setVendorCircuitId(String vendorCircuitId) {
		this.vendorCircuitId = vendorCircuitId;
	}
	public String getVendorDocNum() {
		return vendorDocNum;
	}
	public void setVendorDocNum(String vendorDocNum) {
		this.vendorDocNum = vendorDocNum;
	}
	public String getCurrency() {
		return currency;
	}
	public void setCurrency(String currency) {
		this.currency = currency;
	}
	public BigDecimal getUnitCost() {
		return unitCost;
	}
	public void setUnitCost(BigDecimal unitCost) {
		this.unitCost = unitCost;
	}
	public Integer getQuantity() {
		return quantity;
	}
	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}
	public BigDecimal getAmount() {
		return amount;
	}
	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}
	public String getRequestUser() {
		return requestUser;
	}
	public void setRequestUser(String requestUser) {
		this.requestUser = requestUser;
	}
	public String getReqId() {
		return reqId;
	}
	public void setReqId(String reqId) {
		this.reqId = reqId;
	}
	public String getPccwgServiceId() {
		return pccwgServiceId;
	}
	public void setPccwgServiceId(String pccwgServiceId) {
		this.pccwgServiceId = pccwgServiceId;
	}
	public String getCoName() {
		return coName;
	}
	public void setCoName(String coName) {
		this.coName = coName;
	}
	public String getStaffName() {
		return staffName;
	}
	public void setStaffName(String staffName) {
		this.staffName = staffName;
	}
	public String getCostItemId() {
		return costItemId;
	}
	public void setCostItemId(String costItemId) {
		this.costItemId = costItemId;
	}
	public String getVendorRef() {
		return vendorRef;
	}
	public void setVendorRef(String vendorRef) {
		this.vendorRef = vendorRef;
	}
	public String getCostTypeDesc() {
		return costTypeDesc;
	}
	public Long getInvLineId() {
		return invLineId;
	}
	public void setInvLineId(Long invLineId) {
		this.invLineId = invLineId;
	}
	public void setCostTypeDesc(String costTypeDesc) {
		this.costTypeDesc = costTypeDesc;
	}
	public String getFullCiId() {
		return fullCiId;
	}
	public void setFullCiId(String fullCiId) {
		this.fullCiId = fullCiId;
	}
	public Long getMatchCiId() {
		return matchCiId;
	}
	public void setMatchCiId(Long matchCiId) {
		this.matchCiId = matchCiId;
	}
	public BigDecimal getUsdAmount() {
		return usdAmount;
	}
	public void setUsdAmount(BigDecimal usdAmount) {
		this.usdAmount = usdAmount;
	}
	public BigDecimal getReQuantity() {
		return reQuantity;
	}
	public void setReQuantity(BigDecimal reQuantity) {
		this.reQuantity = reQuantity;
	}
	public BigDecimal getReAmount() {
		return reAmount;
	}
	public void setReAmount(BigDecimal reAmount) {
		this.reAmount = reAmount;
	}
	public BigDecimal getReAmountUsd() {
		return reAmountUsd;
	}
	public void setReAmountUsd(BigDecimal reAmountUsd) {
		this.reAmountUsd = reAmountUsd;
	}
	public BigDecimal getSeQuantity() {
		return seQuantity;
	}
	public void setSeQuantity(BigDecimal seQuantity) {
		this.seQuantity = seQuantity;
	}
	public BigDecimal getSeAmount() {
		return seAmount;
	}
	public void setSeAmount(BigDecimal seAmount) {
		this.seAmount = seAmount;
	}
	public BigDecimal getSeAmountUsd() {
		return seAmountUsd;
	}
	public void setSeAmountUsd(BigDecimal seAmountUsd) {
		this.seAmountUsd = seAmountUsd;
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
	public BigDecimal getPaQuantity() {
		return paQuantity;
	}
	public void setPaQuantity(BigDecimal paQuantity) {
		this.paQuantity = paQuantity;
	}
	public BigDecimal getPaAmount() {
		return paAmount;
	}
	public void setPaAmount(BigDecimal paAmount) {
		this.paAmount = paAmount;
	}
	public BigDecimal getPaAmountUsd() {
		return paAmountUsd;
	}
	public void setPaAmountUsd(BigDecimal paAmountUsd) {
		this.paAmountUsd = paAmountUsd;
	}
	public String getPoLineNum() {
		return poLineNum;
	}
	public void setPoLineNum(String poLineNum) {
		this.poLineNum = poLineNum;
	}
	public String getGlCode() {
		return glCode;
	}
	public void setGlCode(String glCode) {
		this.glCode = glCode;
	}
	public BigDecimal getCiExchangeRate() {
		return ciExchangeRate;
	}
	public void setCiExchangeRate(BigDecimal ciExchangeRate) {
		this.ciExchangeRate = ciExchangeRate;
	}
	public Long getVoucherId() {
		return voucherId;
	}
	public void setVoucherId(Long voucherId) {
		this.voucherId = voucherId;
	}
	public Long getVoucherLine() {
		return voucherLine;
	}
	public void setVoucherLine(Long voucherLine) {
		this.voucherLine = voucherLine;
	}
	
	
}