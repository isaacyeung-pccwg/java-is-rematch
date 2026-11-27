package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class MatchCostItemSearchRequest implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -5257941746049325201L;

	
	@JsonProperty(value = "ponum")
	private String ponum;
	
	@JsonProperty(value = "srnum")
	private String srnum;
	
	@JsonProperty(value = "prid")
	private String prid;
	
	@JsonProperty(value = "pccwgServiceId")
	private String pccwgServiceId;
	
	@JsonProperty(value = "costItemId")
	private String costItemId;
	
	@JsonProperty(value = "vendorRef")
	private String vendorRef;
	
	@JsonProperty(value = "invCurrency")
	private String invCurrency;
	
	@JsonProperty(value = "invVendorCode")
	private String invVendorCode;
	
	@JsonProperty(value = "invSignedCoId")
	private Long invSignedCoId;
	
	@JsonProperty(value = "offset")
	private Integer offset;

	@JsonProperty(value = "limit")
	private Integer limit;

	@JsonProperty(value = "sort_by")
	private String sortBy;

	@JsonProperty(value = "sort_sequence")
	private String sortSequence;
	

	public String getPonum() {
		return ponum;
	}

	public void setPonum(String ponum) {
		this.ponum = ponum;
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

	public String getSrnum() {
		return srnum;
	}

	public void setSrnum(String srnum) {
		this.srnum = srnum;
	}

	public String getPrid() {
		return prid;
	}

	public void setPrid(String prid) {
		this.prid = prid;
	}

	public String getPccwgServiceId() {
		return pccwgServiceId;
	}

	public void setPccwgServiceId(String pccwgServiceId) {
		this.pccwgServiceId = pccwgServiceId;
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

	public String getInvCurrency() {
		return invCurrency;
	}

	public void setInvCurrency(String invCurrency) {
		this.invCurrency = invCurrency;
	}

	public String getInvVendorCode() {
		return invVendorCode;
	}

	public void setInvVendorCode(String invVendorCode) {
		this.invVendorCode = invVendorCode;
	}

	public Long getInvSignedCoId() {
		return invSignedCoId;
	}

	public void setInvSignedCoId(Long invSignedCoId) {
		this.invSignedCoId = invSignedCoId;
	}
	
	
	
	/**
	 * 
	
	@JsonProperty(value = "pay_to_code")
	private String payToCode;

	@JsonProperty(value = "invoice_id")
	private String invoiceID;

	@JsonProperty(value = "signed_company_id")
	private Integer signedCompanyID;

	@JsonProperty(value = "vendor_group")
	private String vendorGroup;
	
	@JsonProperty(value = "over_due")
	private Boolean overDue;
	
	@JsonProperty(value = "vendor_code")
	private String vendorCode;

	@JsonProperty(value = "invoice_id_from")
	private Integer invoiceIDFrom;

	@JsonProperty(value = "invoice_id_to")
	private Integer invoiceIDTo;

	@JsonProperty(value = "payment_flag")
	private String paymentFlag;

	@JsonProperty(value = "invoice_no")
	private String invoiceNo;

	@JsonProperty(value = "invoice_date_from")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
	private Date invoiceDateFrom;

	@JsonProperty(value = "invoice_date_to")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
	private Date invoiceDateTo;

	@JsonProperty(value = "vip_vendor")
	private Boolean vipVendor;

	@JsonProperty(value = "payment_due_date_from")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
	private Date paymentDueDateFrom;

	@JsonProperty(value = "payment_due_date_to")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
	private Date paymentDueDateTo;

	@JsonProperty(value = "status_change_from")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
	private Date statusChangeFrom;

	@JsonProperty(value = "status_change_to")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
	private Date statusChangeTo;

	@JsonProperty(value = "status_list")
	private List<StatusRequest> statusList;

	@JsonProperty(value = "creator")
	private String creator;

	@JsonProperty(value = "cn_verifier")
	private String cnVerifier;

	@JsonProperty(value = "functional_verifier")
	private String functionalVerifier;

	@JsonProperty(value = "cost_item_id")
	private String costItemID;

	@JsonProperty(value = "vendor_ref")
	private String vendorRef;

	@JsonProperty(value = "po_num")
	private String poNum;

	@JsonProperty(value = "project_num")
	private String projectNum;

	@JsonProperty(value = "sr_num")
	private String srNum;

	@JsonProperty(value = "pr_id")
	private String prID;

	@JsonProperty(value = "is_my_action")
	private Boolean isMyAction;

	@JsonProperty(value = "offset")
	private Integer offset;

	@JsonProperty(value = "limit")
	private Integer limit;

	@JsonProperty(value = "sort_by")
	private String sortBy;

	@JsonProperty(value = "sort_sequence")
	private String sortSequence;
	
	@JsonProperty(value = "vendor_name")
	private String vendorName;
	@JsonProperty(value = "vendor_type")
	private String vendorType;
 */
	
	
	/*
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

	public List<StatusRequest> getStatusList() {
		return statusList;
	}

	public void setStatusList(List<StatusRequest> statusList) {
		this.statusList = statusList;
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

	public String getVendorName() {
		return vendorName;
	}

	public void setVendorName(String vendorName) {
		this.vendorName = vendorName;
	}

	public String getVendorType() {
		return vendorType;
	}

	public void setVendorType(String vendorType) {
		this.vendorType = vendorType;
	}
		*/
}
