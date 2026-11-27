package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.Date;
import java.util.List;

public class InvoiceSearchListDTO implements Serializable {

	private static final long serialVersionUID = 8907264816221729350L;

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
	private String rematchStatus;
	
	private String[] filter1List;
	private List<String> loginNames;
	
	public String getPayToCode() {
		return payToCode;
	}

	public void setPayToCode(String payToCode) {
		this.payToCode = payToCode;
	}

	public String getInvoiceID() {
		return invoiceID;
	}

	public void setInvoiceID(String invoiceID) {
		this.invoiceID = invoiceID;
	}

	public String getInvoiceDisplayID() {
		return invoiceDisplayID;
	}

	public void setInvoiceDisplayID(String invoiceDisplayID) {
		this.invoiceDisplayID = invoiceDisplayID;
	}

	public Integer getSignedCompanyID() {
		return signedCompanyID;
	}

	public void setSignedCompanyID(Integer signedCompanyID) {
		this.signedCompanyID = signedCompanyID;
	}

	public String getVendorCode() {
		return vendorCode;
	}

	public void setVendorCode(String vendorCode) {
		this.vendorCode = vendorCode;
	}

	public String getVendorGroup() {
		return vendorGroup;
	}

	public void setVendorGroup(String vendorGroup) {
		this.vendorGroup = vendorGroup;
	}

	public Boolean getOverDue() {
		return overDue;
	}

	public void setOverDue(Boolean overDue) {
		this.overDue = overDue;
	}

	public Integer getInvoiceIDFrom() {
		return invoiceIDFrom;
	}

	public void setInvoiceIDFrom(Integer invoiceIDFrom) {
		this.invoiceIDFrom = invoiceIDFrom;
	}

	public Integer getInvoiceIDTo() {
		return invoiceIDTo;
	}

	public void setInvoiceIDTo(Integer invoiceIDTo) {
		this.invoiceIDTo = invoiceIDTo;
	}

	public String getPaymentFlag() {
		return paymentFlag;
	}

	public void setPaymentFlag(String paymentFlag) {
		this.paymentFlag = paymentFlag;
	}

	public String getInvoiceNo() {
		return invoiceNo;
	}

	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}

	public Date getInvoiceDateFrom() {
		return invoiceDateFrom;
	}

	public void setInvoiceDateFrom(Date invoiceDateFrom) {
		this.invoiceDateFrom = invoiceDateFrom;
	}

	public Date getInvoiceDateTo() {
		return invoiceDateTo;
	}

	public void setInvoiceDateTo(Date invoiceDateTo) {
		this.invoiceDateTo = invoiceDateTo;
	}

	public Boolean getVipVendor() {
		return vipVendor;
	}

	public void setVipVendor(Boolean vipVendor) {
		this.vipVendor = vipVendor;
	}

	public Date getPaymentDueDateFrom() {
		return paymentDueDateFrom;
	}

	public void setPaymentDueDateFrom(Date paymentDueDateFrom) {
		this.paymentDueDateFrom = paymentDueDateFrom;
	}

	public Date getPaymentDueDateTo() {
		return paymentDueDateTo;
	}

	public void setPaymentDueDateTo(Date paymentDueDateTo) {
		this.paymentDueDateTo = paymentDueDateTo;
	}

	public Date getStatusChangeFrom() {
		return statusChangeFrom;
	}

	public void setStatusChangeFrom(Date statusChangeFrom) {
		this.statusChangeFrom = statusChangeFrom;
	}

	public Date getStatusChangeTo() {
		return statusChangeTo;
	}

	public void setStatusChangeTo(Date statusChangeTo) {
		this.statusChangeTo = statusChangeTo;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getCreator() {
		return creator;
	}

	public void setCreator(String creator) {
		this.creator = creator;
	}

	public String getCnVerifier() {
		return cnVerifier;
	}

	public void setCnVerifier(String cnVerifier) {
		this.cnVerifier = cnVerifier;
	}

	public String getFunctionalVerifier() {
		return functionalVerifier;
	}

	public void setFunctionalVerifier(String functionalVerifier) {
		this.functionalVerifier = functionalVerifier;
	}

	public String getCostItemID() {
		return costItemID;
	}

	public void setCostItemID(String costItemID) {
		this.costItemID = costItemID;
	}

	public String getVendorRef() {
		return vendorRef;
	}

	public void setVendorRef(String vendorRef) {
		this.vendorRef = vendorRef;
	}

	public String getPoNum() {
		return poNum;
	}

	public void setPoNum(String poNum) {
		this.poNum = poNum;
	}

	public String getProjectNum() {
		return projectNum;
	}

	public void setProjectNum(String projectNum) {
		this.projectNum = projectNum;
	}

	public String getSrNum() {
		return srNum;
	}

	public void setSrNum(String srNum) {
		this.srNum = srNum;
	}

	public String getPrID() {
		return prID;
	}

	public void setPrID(String prID) {
		this.prID = prID;
	}

	public Boolean getIsMyAction() {
		return isMyAction;
	}

	public void setIsMyAction(Boolean isMyAction) {
		this.isMyAction = isMyAction;
	}

	public Boolean getCountOnly() {
		return countOnly;
	}

	public void setCountOnly(Boolean countOnly) {
		this.countOnly = countOnly;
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

	public Boolean getCiFlag() {
		return ciFlag;
	}

	public void setCiFlag(Boolean ciFlag) {
		this.ciFlag = ciFlag;
	}

	public Boolean getPrFlag() {
		return prFlag;
	}

	public void setPrFlag(Boolean prFlag) {
		this.prFlag = prFlag;
	}

	public String getFilter1() {
		return filter1;
	}

	public void setFilter1(String filter1) {
		this.filter1 = filter1;
	}

	public List<String> getIdList() {
		return idList;
	}

	public void setIdList(List<String> idList) {
		this.idList = idList;
	}

	public Integer getTotalCount() {
		return totalCount;
	}

	public void setTotalCount(Integer totalCount) {
		this.totalCount = totalCount;
	}

	public String getCreateUser() {
		return createUser;
	}

	public void setCreateUser(String createUser) {
		this.createUser = createUser;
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

	public Timestamp getLastUpdateDate() {
		return lastUpdateDate;
	}

	public void setLastUpdateDate(Timestamp lastUpdateDate) {
		this.lastUpdateDate = lastUpdateDate;
	}

	public String getChargeToCompany() {
		return chargeToCompany;
	}

	public void setChargeToCompany(String chargeToCompany) {
		this.chargeToCompany = chargeToCompany;
	}

	public String getVendorName() {
		return vendorName;
	}

	public void setVendorName(String vendorName) {
		this.vendorName = vendorName;
	}

	public Date getInvoiceReceivedDate() {
		return invoiceReceivedDate;
	}

	public void setInvoiceReceivedDate(Date invoiceReceivedDate) {
		this.invoiceReceivedDate = invoiceReceivedDate;
	}

	public Date getInvoiceDate() {
		return invoiceDate;
	}

	public void setInvoiceDate(Date invoiceDate) {
		this.invoiceDate = invoiceDate;
	}

	public Date getPaymentDueDate() {
		return paymentDueDate;
	}

	public void setPaymentDueDate(Date paymentDueDate) {
		this.paymentDueDate = paymentDueDate;
	}

	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	public List<String> getRole() {
		return role;
	}

	public void setRole(List<String> role) {
		this.role = role;
	}

	public List<String> getSequence() {
		return sequence;
	}

	public void setSequence(List<String> sequence) {
		this.sequence = sequence;
	}

	public List<String> getGroupId() {
		return groupId;
	}

	public void setGroupId(List<String> groupId) {
		this.groupId = groupId;
	}

	public String getPaymentType() {
		return paymentType;
	}

	public void setPaymentType(String paymentType) {
		this.paymentType = paymentType;
	}

	public String getPaymentProcessor() {
		return paymentProcessor;
	}

	public void setPaymentProcessor(String paymentProcessor) {
		this.paymentProcessor = paymentProcessor;
	}

	public String getVoucherProcessor() {
		return voucherProcessor;
	}

	public void setVoucherProcessor(String voucherProcessor) {
		this.voucherProcessor = voucherProcessor;
	}

	public Integer getInvoiceIDInt() {
		return invoiceIDInt;
	}

	public void setInvoiceIDInt(Integer invoiceIDInt) {
		this.invoiceIDInt = invoiceIDInt;
	}

	public List<Integer> getIdArray() {
		return idArray;
	}

	public void setIdArray(List<Integer> idArray) {
		this.idArray = idArray;
	}

	/**
	 * @return the statusList
	 */
	public List<String> getStatusList() {
		return statusList;
	}

	/**
	 * @param statusList the statusList to set
	 */
	public void setStatusList(List<String> statusList) {
		this.statusList = statusList;
	}

	/**
	 * @return the vipVendorFlag
	 */
	public String getVipVendorFlag() {
		return vipVendorFlag;
	}

	/**
	 * @param vipVendorFlag the vipVendorFlag to set
	 */
	public void setVipVendorFlag(String vipVendorFlag) {
		this.vipVendorFlag = vipVendorFlag;
	}

	/**
	 * @return the invAmount
	 */
	public double getInvAmount() {
		return invAmount;
	}

	/**
	 * @param invAmount the invAmount to set
	 */
	public void setInvAmount(double invAmount) {
		this.invAmount = invAmount;
	}

	public Integer getInvCurrentStep() {
		return invCurrentStep;
	}

	public void setInvCurrentStep(Integer invCurrentStep) {
		this.invCurrentStep = invCurrentStep;
	}

	public Integer getCrFiltered() {
		return crFiltered;
	}

	public void setCrFiltered(Integer crFiltered) {
		this.crFiltered = crFiltered;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getCreatorRegion() {
		return creatorRegion;
	}

	public void setCreatorRegion(String creatorRegion) {
		this.creatorRegion = creatorRegion;
	}

	public String getVendorType() {
		return vendorType;
	}

	public void setVendorType(String vendorType) {
		this.vendorType = vendorType;
	}

	public String[] getFilter1List() {
		return filter1List;
	}

	public void setFilter1List(String[] filter1List) {
		this.filter1List = filter1List;
	}

	public List<String> getLoginNames() {
		return loginNames;
	}

	public void setLoginNames(List<String> loginNames) {
		this.loginNames = loginNames;
	}

	public String getRematchStatus() {
		return rematchStatus;
	}

	public void setRematchStatus(String rematchStatus) {
		this.rematchStatus = rematchStatus;
	}
	
	

}