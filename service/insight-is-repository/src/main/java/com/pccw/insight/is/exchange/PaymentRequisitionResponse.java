package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class PaymentRequisitionResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -1591848678194597131L;
	@JsonProperty("id")
	private Integer id;
	@JsonProperty("status")
	private String status;
	@JsonProperty("cr_ref")
	private String crRef;
	@JsonProperty("request_date")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
	private Date requestDate;
	@JsonProperty("vendor")
	private String vendor;
	@JsonProperty("vendor_id")
	private String vendorId;
	@JsonProperty("vip")
	private Boolean vip;
	@JsonProperty("currency")
	private String currency;
	@JsonProperty("payment_amount")
	private Double paymentAmount;

	@JsonProperty("invoice_amount")
	private Double invoiceAmount;

	@JsonProperty("invoice_no")
	private String invoiceNo;
	@JsonProperty("company_name")
	private String companyName;
	@JsonProperty("company_id")
	private Integer companyId;
	@JsonProperty("type")
	private String type;
	@JsonProperty("requester")
	private String requester;
	@JsonProperty("staff_region")
	private String staffRegion;
	@JsonProperty("approver1")
	private String approver1;
	@JsonProperty("approver1_status")
	private String approver1Status;
	@JsonProperty("approver2")
	private String approver2;
	@JsonProperty("approver2_status")
	private String approver2Status;
	@JsonProperty("approver3")
	private String approver3;
	@JsonProperty("approver3_status")
	private String approver3Status;
	@JsonProperty("cfo_approver")
	private String cfoApprover;
	@JsonProperty("cfo_approver_status")
	private String cfoApproverStatus;
	@JsonProperty("ceo_approver")
	private String ceoApprover;
	@JsonProperty("ceo_approver_status")
	private String ceoApproverStatus;
	@JsonProperty("cr_description")
	private String crDescription;
	@JsonProperty("epicor_code")
	private String epicorCode;
	@JsonProperty("urgent_reason")
	private String urgentReason;
	@JsonProperty("role_list")
	private List<String> roleList;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getCrRef() {
		return crRef;
	}

	public void setCrRef(String crRef) {
		this.crRef = crRef;
	}

	public Date getRequestDate() {
		return requestDate;
	}

	public void setRequestDate(Date requestDate) {
		this.requestDate = requestDate;
	}

	public String getVendor() {
		return vendor;
	}

	public void setVendor(String vendor) {
		this.vendor = vendor;
	}

	public String getVendorId() {
		return vendorId;
	}

	public void setVendorId(String vendorId) {
		this.vendorId = vendorId;
	}

	public Boolean getVip() {
		return vip;
	}

	public void setVip(Boolean vip) {
		this.vip = vip;
	}

	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	public Double getPaymentAmount() {
		return paymentAmount;
	}

	public void setPaymentAmount(Double paymentAmount) {
		this.paymentAmount = paymentAmount;
	}

	public Double getInvoiceAmount() {
		return invoiceAmount;
	}

	public void setInvoiceAmount(Double invoiceAmount) {
		this.invoiceAmount = invoiceAmount;
	}

	public String getInvoiceNo() {
		return invoiceNo;
	}

	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public Integer getCompanyId() {
		return companyId;
	}

	public void setCompanyId(Integer companyId) {
		this.companyId = companyId;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getRequester() {
		return requester;
	}

	public void setRequester(String requester) {
		this.requester = requester;
	}

	public String getStaffRegion() {
		return staffRegion;
	}

	public void setStaffRegion(String staffRegion) {
		this.staffRegion = staffRegion;
	}

	public String getApprover1() {
		return approver1;
	}

	public void setApprover1(String approver1) {
		this.approver1 = approver1;
	}

	public String getApprover1Status() {
		return approver1Status;
	}

	public void setApprover1Status(String approver1Status) {
		this.approver1Status = approver1Status;
	}

	public String getApprover2() {
		return approver2;
	}

	public void setApprover2(String approver2) {
		this.approver2 = approver2;
	}

	public String getApprover2Status() {
		return approver2Status;
	}

	public void setApprover2Status(String approver2Status) {
		this.approver2Status = approver2Status;
	}

	public String getApprover3() {
		return approver3;
	}

	public void setApprover3(String approver3) {
		this.approver3 = approver3;
	}

	public String getApprover3Status() {
		return approver3Status;
	}

	public void setApprover3Status(String approver3Status) {
		this.approver3Status = approver3Status;
	}

	public String getCfoApprover() {
		return cfoApprover;
	}

	public void setCfoApprover(String cfoApprover) {
		this.cfoApprover = cfoApprover;
	}

	public String getCfoApproverStatus() {
		return cfoApproverStatus;
	}

	public void setCfoApproverStatus(String cfoApproverStatus) {
		this.cfoApproverStatus = cfoApproverStatus;
	}

	public String getCeoApprover() {
		return ceoApprover;
	}

	public void setCeoApprover(String ceoApprover) {
		this.ceoApprover = ceoApprover;
	}

	public String getCeoApproverStatus() {
		return ceoApproverStatus;
	}

	public void setCeoApproverStatus(String ceoApproverStatus) {
		this.ceoApproverStatus = ceoApproverStatus;
	}

	public String getCrDescription() {
		return crDescription;
	}

	public void setCrDescription(String crDescription) {
		this.crDescription = crDescription;
	}

	public String getEpicorCode() {
		return epicorCode;
	}

	public void setEpicorCode(String epicorCode) {
		this.epicorCode = epicorCode;
	}

	public String getUrgentReason() {
		return urgentReason;
	}

	public void setUrgentReason(String urgentReason) {
		this.urgentReason = urgentReason;
	}

	public List<String> getRoleList() {
		return roleList;
	}

	public void setRoleList(List<String> roleList) {
		this.roleList = roleList;
	}

}
