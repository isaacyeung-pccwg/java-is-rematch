package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.util.Date;

public class PaymentRequisitionDTO implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -6400874076136859175L;
	
	private Integer id;
	private String status;
	private String crRef;
	private Date requestDate;
	private String vendorName;
	private String vendorId;
	private Boolean vip;
	private String currency;
	private Double paymentAmount;
	private Double invoiceAmount;
	private String invoiceNo;
	private String companyName;
	private Integer companyId;
	private String type;
	private String requester;
	private String staffRegion;
	private String approver1;
	private String approver1Status;
	private String approver2;
	private String approver2Status;
	private String approver3;
	private String approver3Status;
	private String cfoApprover;
	private String cfoAppStatus;
	private String ceoApprover;
	private String ceoAppStatus;
	private String crDescription;
	private String epicorCode;
	private String urgentReason;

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

	public String getVendorName() {
		return vendorName;
	}

	public void setVendorName(String vendorName) {
		this.vendorName = vendorName;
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

	public String getCfoAppStatus() {
		return cfoAppStatus;
	}

	public void setCfoAppStatus(String cfoAppStatus) {
		this.cfoAppStatus = cfoAppStatus;
	}

	public String getCeoApprover() {
		return ceoApprover;
	}

	public void setCeoApprover(String ceoApprover) {
		this.ceoApprover = ceoApprover;
	}

	public String getCeoAppStatus() {
		return ceoAppStatus;
	}

	public void setCeoAppStatus(String ceoAppStatus) {
		this.ceoAppStatus = ceoAppStatus;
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
}
