package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.util.Date;

public class ViewPaymentRequisitionDTO implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -3811926285135895307L;
	private Integer id;
	private String crRefNo;
	private String requester;
	private Date reqDate;
	private String createdBy;
	private String position;
	private String department;
	private String coName;
	private String urgentReason;
	private String ccy;
	private Double rate;
	private String purchaseType;
	private String subType;
	private String chargeType;
	private String epicorCode;
	private String acCodeW;
	private String acCodeE;
	private String chargeDesc;
	private String payType;
	private Double invoiceAmt;
	private Double chqAmt;
	private String description;
	private String vendorName;
	private String acName;
	private Integer vendorId;
	private String payee;
	private String invoiceNo;
	private String invoiceNoLog;
	private Date invoiceDate;
	private String offset;
	private String circuitInfo;
	private String veri_Comments;
	private String veri_Comments2;
	private String veri_Comments3;
	private String finVeri_Comments;
	private String appr1_Comments;
	private String appr2_Comments;
	private String appr3_Comments;
	private String finAppr_Comments;
	private String coEntity;
	private String companyName;
	private String companyCode;

	private Double offsetAmt;
	private Double pmtAfterOffset;
	private Integer payMethod;
	private String payDesc;
	private Date dueDate;
	private String attachment;
	private String attachmentLink;
	private String funVeriAttachment;
	private String finVeriAttachment;
	private String funVeriAttachmentLink;
	private String finVeriAttachmentLink;
	private String funVeriNoDocReason;
	private String finVeriNoDocReason;
	private String voucherProcBy;

	private Date voucherProc;
	private String voucherReference;
	private String voucherProcLog;
	private String chqDeliverBy;

	private Date chqDelivery;
	private String pmtReference;
	private String chqDeliveryLog;
	private String options;
	private String veriComment1;
	private String veriComment2;
	private String veriComment3;
	private String finVeriComment;
	private String apprComment1;
	private String apprComment2;
	private String apprComment3;
	private String finApprComment;
	private String cfoApprComment;
	private String ceoApprComment;
	private String holdReason;
	private Integer noOfVerifier;
	private String verifiedBy;
	private String verifiedStatus;
	private Date verifiedDate;
	private String verifiedBy2;
	private String verifiedStatus2;
	private Date verifiedDate2;
	private String verifiedBy3;
	private String verifiedStatus3;
	private Date verifiedDate3;
	private Integer noOfApprover;
	private String approver1;
	private String status1;
	private Date date1;
	private String approver2;
	private String status2;
	private Date date2;
	private String approver3;
	private String status3;
	private Date date3;
	private String finVerifiedBy;
	private String finVerifiedStatus;
	private Date finVerifiedDate;
	private String finApprover;
	private String finApprStatus;
	private Date finApprDate;
	private String cfoApprover;
	private String cfoAppStatus;
	private Date cfoApprDate;
	private String ceoApprover;
	private String ceoAppStatus;
	private Date ceoApprDate;
	private String processedBy;
	private String processedBy2;
	private String processedBy_2;

	private String processStatus;
	private Date processDate;
	private String formStatus;
	private Integer chargeId;
	private Integer salesId;
	private String regionCode;
	private Double amount;
	private String segment;
	private String subRegionId;
	private String statusId;

	private String statusName;
	private String loginName;
	private String staffNameFirst;
	private String staffNameLast;
	private String staffNickName;
	private String title;
	private String titleName;
	private String deptName;
	private Integer checkListId;
	private String type;
	private String noRecReason;

	public String getSegment() {
		return segment;
	}

	public void setSegment(String segment) {
		this.segment = segment;
	}

	public String getSubRegionId() {
		return subRegionId;
	}

	public void setSubRegionId(String subRegionId) {
		this.subRegionId = subRegionId;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getCrRefNo() {
		return crRefNo;
	}

	public void setCrRefNo(String crRefNo) {
		this.crRefNo = crRefNo;
	}

	public String getRequester() {
		return requester;
	}

	public void setRequester(String requester) {
		this.requester = requester;
	}

	public Date getReqDate() {
		return reqDate;
	}

	public void setReqDate(Date reqDate) {
		this.reqDate = reqDate;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public String getPosition() {
		return position;
	}

	public void setPosition(String position) {
		this.position = position;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public String getCoName() {
		return coName;
	}

	public void setCoName(String coName) {
		this.coName = coName;
	}

	public String getUrgentReason() {
		return urgentReason;
	}

	public void setUrgentReason(String urgentReason) {
		this.urgentReason = urgentReason;
	}

	public String getCcy() {
		return ccy;
	}

	public void setCcy(String ccy) {
		this.ccy = ccy;
	}

	public Double getRate() {
		return rate;
	}

	public void setRate(Double rate) {
		this.rate = rate;
	}

	public String getPurchaseType() {
		return purchaseType;
	}

	public void setPurchaseType(String purchaseType) {
		this.purchaseType = purchaseType;
	}

	public String getSubType() {
		return subType;
	}

	public void setSubType(String subType) {
		this.subType = subType;
	}

	public String getChargeType() {
		return chargeType;
	}

	public void setChargeType(String chargeType) {
		this.chargeType = chargeType;
	}

	public String getEpicorCode() {
		return epicorCode;
	}

	public void setEpicorCode(String epicorCode) {
		this.epicorCode = epicorCode;
	}

	public String getAcCodeW() {
		return acCodeW;
	}

	public void setAcCodeW(String acCodeW) {
		this.acCodeW = acCodeW;
	}

	public String getAcCodeE() {
		return acCodeE;
	}

	public void setAcCodeE(String acCodeE) {
		this.acCodeE = acCodeE;
	}

	public String getChargeDesc() {
		return chargeDesc;
	}

	public void setChargeDesc(String chargeDesc) {
		this.chargeDesc = chargeDesc;
	}

	public String getPayType() {
		return payType;
	}

	public void setPayType(String payType) {
		this.payType = payType;
	}

	public Double getInvoiceAmt() {
		return invoiceAmt;
	}

	public void setInvoiceAmt(Double invoiceAmt) {
		this.invoiceAmt = invoiceAmt;
	}

	public Double getChqAmt() {
		return chqAmt;
	}

	public void setChqAmt(Double chqAmt) {
		this.chqAmt = chqAmt;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getVendorName() {
		return vendorName;
	}

	public void setVendorName(String vendorName) {
		this.vendorName = vendorName;
	}

	public Integer getVendorId() {
		return vendorId;
	}

	public void setVendorId(Integer vendorId) {
		this.vendorId = vendorId;
	}

	public String getPayee() {
		return payee;
	}

	public void setPayee(String payee) {
		this.payee = payee;
	}

	public String getInvoiceNo() {
		return invoiceNo;
	}

	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}

	public String getInvoiceNoLog() {
		return invoiceNoLog;
	}

	public void setInvoiceNoLog(String invoiceNoLog) {
		this.invoiceNoLog = invoiceNoLog;
	}

	public Date getInvoiceDate() {
		return invoiceDate;
	}

	public void setInvoiceDate(Date invoiceDate) {
		this.invoiceDate = invoiceDate;
	}

	public String getOffset() {
		return offset;
	}

	public void setOffset(String offset) {
		this.offset = offset;
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public Double getOffsetAmt() {
		return offsetAmt;
	}

	public void setOffsetAmt(Double offsetAmt) {
		this.offsetAmt = offsetAmt;
	}

	public Double getPmtAfterOffset() {
		return pmtAfterOffset;
	}

	public void setPmtAfterOffset(Double pmtAfterOffset) {
		this.pmtAfterOffset = pmtAfterOffset;
	}

	public Integer getPayMethod() {
		return payMethod;
	}

	public void setPayMethod(Integer payMethod) {
		this.payMethod = payMethod;
	}

	public String getPayDesc() {
		return payDesc;
	}

	public void setPayDesc(String payDesc) {
		this.payDesc = payDesc;
	}

	public Date getDueDate() {
		return dueDate;
	}

	public void setDueDate(Date dueDate) {
		this.dueDate = dueDate;
	}

	public String getAttachment() {
		return attachment;
	}

	public void setAttachment(String attachment) {
		this.attachment = attachment;
	}

	public String getAttachmentLink() {
		return attachmentLink;
	}

	public void setAttachmentLink(String attachmentLink) {
		this.attachmentLink = attachmentLink;
	}

	public String getFunVeriAttachment() {
		return funVeriAttachment;
	}

	public void setFunVeriAttachment(String funVeriAttachment) {
		this.funVeriAttachment = funVeriAttachment;
	}

	public String getFinVeriAttachment() {
		return finVeriAttachment;
	}

	public void setFinVeriAttachment(String finVeriAttachment) {
		this.finVeriAttachment = finVeriAttachment;
	}

	public String getFunVeriAttachmentLink() {
		return funVeriAttachmentLink;
	}

	public void setFunVeriAttachmentLink(String funVeriAttachmentLink) {
		this.funVeriAttachmentLink = funVeriAttachmentLink;
	}

	public String getFinVeriAttachmentLink() {
		return finVeriAttachmentLink;
	}

	public void setFinVeriAttachmentLink(String finVeriAttachmentLink) {
		this.finVeriAttachmentLink = finVeriAttachmentLink;
	}

	public String getFunVeriNoDocReason() {
		return funVeriNoDocReason;
	}

	public void setFunVeriNoDocReason(String funVeriNoDocReason) {
		this.funVeriNoDocReason = funVeriNoDocReason;
	}

	public String getFinVeriNoDocReason() {
		return finVeriNoDocReason;
	}

	public void setFinVeriNoDocReason(String finVeriNoDocReason) {
		this.finVeriNoDocReason = finVeriNoDocReason;
	}

	public String getVoucherProcBy() {
		return voucherProcBy;
	}

	public void setVoucherProcBy(String voucherProcBy) {
		this.voucherProcBy = voucherProcBy;
	}

	public Date getVoucherProc() {
		return voucherProc;
	}

	public void setVoucherProc(Date voucherProc) {
		this.voucherProc = voucherProc;
	}

	public String getVoucherReference() {
		return voucherReference;
	}

	public void setVoucherReference(String voucherReference) {
		this.voucherReference = voucherReference;
	}

	public String getVoucherProcLog() {
		return voucherProcLog;
	}

	public void setVoucherProcLog(String voucherProcLog) {
		this.voucherProcLog = voucherProcLog;
	}

	public String getChqDeliverBy() {
		return chqDeliverBy;
	}

	public void setChqDeliverBy(String chqDeliverBy) {
		this.chqDeliverBy = chqDeliverBy;
	}

	public Date getChqDelivery() {
		return chqDelivery;
	}

	public void setChqDelivery(Date chqDelivery) {
		this.chqDelivery = chqDelivery;
	}

	public String getPmtReference() {
		return pmtReference;
	}

	public void setPmtReference(String pmtReference) {
		this.pmtReference = pmtReference;
	}

	public String getChqDeliveryLog() {
		return chqDeliveryLog;
	}

	public void setChqDeliveryLog(String chqDeliveryLog) {
		this.chqDeliveryLog = chqDeliveryLog;
	}

	public String getOptions() {
		return options;
	}

	public void setOptions(String options) {
		this.options = options;
	}

	public String getVeriComment1() {
		return veriComment1;
	}

	public void setVeriComment1(String veriComment1) {
		this.veriComment1 = veriComment1;
	}

	public String getVeriComment2() {
		return veriComment2;
	}

	public void setVeriComment2(String veriComment2) {
		this.veriComment2 = veriComment2;
	}

	public String getVeriComment3() {
		return veriComment3;
	}

	public void setVeriComment3(String veriComment3) {
		this.veriComment3 = veriComment3;
	}

	public String getFinVeriComment() {
		return finVeriComment;
	}

	public void setFinVeriComment(String finVeriComment) {
		this.finVeriComment = finVeriComment;
	}

	public String getApprComment1() {
		return apprComment1;
	}

	public void setApprComment1(String apprComment1) {
		this.apprComment1 = apprComment1;
	}

	public String getApprComment2() {
		return apprComment2;
	}

	public void setApprComment2(String apprComment2) {
		this.apprComment2 = apprComment2;
	}

	public String getApprComment3() {
		return apprComment3;
	}

	public void setApprComment3(String apprComment3) {
		this.apprComment3 = apprComment3;
	}

	public String getFinApprComment() {
		return finApprComment;
	}

	public void setFinApprComment(String finApprComment) {
		this.finApprComment = finApprComment;
	}

	public String getCfoApprComment() {
		return cfoApprComment;
	}

	public void setCfoApprComment(String cfoApprComment) {
		this.cfoApprComment = cfoApprComment;
	}

	public String getCeoApprComment() {
		return ceoApprComment;
	}

	public void setCeoApprComment(String ceoApprComment) {
		this.ceoApprComment = ceoApprComment;
	}

	public String getHoldReason() {
		return holdReason;
	}

	public void setHoldReason(String holdReason) {
		this.holdReason = holdReason;
	}

	public Integer getNoOfVerifier() {
		return noOfVerifier;
	}

	public void setNoOfVerifier(Integer noOfVerifier) {
		this.noOfVerifier = noOfVerifier;
	}

	public String getVerifiedBy() {
		return verifiedBy;
	}

	public void setVerifiedBy(String verifiedBy) {
		this.verifiedBy = verifiedBy;
	}

	public String getVerifiedStatus() {
		return verifiedStatus;
	}

	public void setVerifiedStatus(String verifiedStatus) {
		this.verifiedStatus = verifiedStatus;
	}

	public Date getVerifiedDate() {
		return verifiedDate;
	}

	public void setVerifiedDate(Date verifiedDate) {
		this.verifiedDate = verifiedDate;
	}

	public String getVerifiedBy2() {
		return verifiedBy2;
	}

	public void setVerifiedBy2(String verifiedBy2) {
		this.verifiedBy2 = verifiedBy2;
	}

	public String getVerifiedStatus2() {
		return verifiedStatus2;
	}

	public void setVerifiedStatus2(String verifiedStatus2) {
		this.verifiedStatus2 = verifiedStatus2;
	}

	public Date getVerifiedDate2() {
		return verifiedDate2;
	}

	public void setVerifiedDate2(Date verifiedDate2) {
		this.verifiedDate2 = verifiedDate2;
	}

	public String getVerifiedBy3() {
		return verifiedBy3;
	}

	public void setVerifiedBy3(String verifiedBy3) {
		this.verifiedBy3 = verifiedBy3;
	}

	public String getVerifiedStatus3() {
		return verifiedStatus3;
	}

	public void setVerifiedStatus3(String verifiedStatus3) {
		this.verifiedStatus3 = verifiedStatus3;
	}

	public Date getVerifiedDate3() {
		return verifiedDate3;
	}

	public void setVerifiedDate3(Date verifiedDate3) {
		this.verifiedDate3 = verifiedDate3;
	}

	public Integer getNoOfApprover() {
		return noOfApprover;
	}

	public void setNoOfApprover(Integer noOfApprover) {
		this.noOfApprover = noOfApprover;
	}

	public String getApprover1() {
		return approver1;
	}

	public void setApprover1(String approver1) {
		this.approver1 = approver1;
	}

	public String getStatus1() {
		return status1;
	}

	public void setStatus1(String status1) {
		this.status1 = status1;
	}

	public Date getDate1() {
		return date1;
	}

	public void setDate1(Date date1) {
		this.date1 = date1;
	}

	public String getApprover2() {
		return approver2;
	}

	public void setApprover2(String approver2) {
		this.approver2 = approver2;
	}

	public String getStatus2() {
		return status2;
	}

	public void setStatus2(String status2) {
		this.status2 = status2;
	}

	public Date getDate2() {
		return date2;
	}

	public void setDate2(Date date2) {
		this.date2 = date2;
	}

	public String getApprover3() {
		return approver3;
	}

	public void setApprover3(String approver3) {
		this.approver3 = approver3;
	}

	public String getStatus3() {
		return status3;
	}

	public void setStatus3(String status3) {
		this.status3 = status3;
	}

	public Date getDate3() {
		return date3;
	}

	public void setDate3(Date date3) {
		this.date3 = date3;
	}

	public String getFinVerifiedBy() {
		return finVerifiedBy;
	}

	public void setFinVerifiedBy(String finVerifiedBy) {
		this.finVerifiedBy = finVerifiedBy;
	}

	public String getFinVerifiedStatus() {
		return finVerifiedStatus;
	}

	public void setFinVerifiedStatus(String finVerifiedStatus) {
		this.finVerifiedStatus = finVerifiedStatus;
	}

	public Date getFinVerifiedDate() {
		return finVerifiedDate;
	}

	public void setFinVerifiedDate(Date finVerifiedDate) {
		this.finVerifiedDate = finVerifiedDate;
	}

	public String getFinApprover() {
		return finApprover;
	}

	public void setFinApprover(String finApprover) {
		this.finApprover = finApprover;
	}

	public String getFinApprStatus() {
		return finApprStatus;
	}

	public void setFinApprStatus(String finApprStatus) {
		this.finApprStatus = finApprStatus;
	}

	public Date getFinApprDate() {
		return finApprDate;
	}

	public void setFinApprDate(Date finApprDate) {
		this.finApprDate = finApprDate;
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

	public Date getCfoApprDate() {
		return cfoApprDate;
	}

	public void setCfoApprDate(Date cfoApprDate) {
		this.cfoApprDate = cfoApprDate;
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

	public Date getCeoApprDate() {
		return ceoApprDate;
	}

	public void setCeoApprDate(Date ceoApprDate) {
		this.ceoApprDate = ceoApprDate;
	}

	public String getProcessedBy() {
		return processedBy;
	}

	public void setProcessedBy(String processedBy) {
		this.processedBy = processedBy;
	}

	public String getProcessedBy2() {
		return processedBy2;
	}

	public void setProcessedBy2(String processedBy2) {
		this.processedBy2 = processedBy2;
	}

	public String getProcessStatus() {
		return processStatus;
	}

	public void setProcessStatus(String processStatus) {
		this.processStatus = processStatus;
	}

	public Date getProcessDate() {
		return processDate;
	}

	public void setProcessDate(Date processDate) {
		this.processDate = processDate;
	}

	public String getFormStatus() {
		return formStatus;
	}

	public void setFormStatus(String formStatus) {
		this.formStatus = formStatus;
	}

	public Integer getChargeId() {
		return chargeId;
	}

	public void setChargeId(Integer chargeId) {
		this.chargeId = chargeId;
	}

	public Integer getSalesId() {
		return salesId;
	}

	public void setSalesId(Integer salesId) {
		this.salesId = salesId;
	}

	public String getRegionCode() {
		return regionCode;
	}

	public void setRegionCode(String regionCode) {
		this.regionCode = regionCode;
	}

	public Double getAmount() {
		return amount;
	}

	public void setAmount(Double amount) {
		this.amount = amount;
	}

	public String getStatusId() {
		return statusId;
	}

	public void setStatusId(String statusId) {
		this.statusId = statusId;
	}

	public String getStatusName() {
		return statusName;
	}

	public void setStatusName(String statusName) {
		this.statusName = statusName;
	}

	public String getLoginName() {
		return loginName;
	}

	public void setLoginName(String loginName) {
		this.loginName = loginName;
	}

	public String getStaffNameFirst() {
		return staffNameFirst;
	}

	public void setStaffNameFirst(String staffNameFirst) {
		this.staffNameFirst = staffNameFirst;
	}

	public String getStaffNameLast() {
		return staffNameLast;
	}

	public void setStaffNameLast(String staffNameLast) {
		this.staffNameLast = staffNameLast;
	}

	public String getStaffNickName() {
		return staffNickName;
	}

	public void setStaffNickName(String staffNickName) {
		this.staffNickName = staffNickName;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getTitleName() {
		return titleName;
	}

	public void setTitleName(String titleName) {
		this.titleName = titleName;
	}

	public String getDeptName() {
		return deptName;
	}

	public void setDeptName(String deptName) {
		this.deptName = deptName;
	}

	public Integer getCheckListId() {
		return checkListId;
	}

	public void setCheckListId(Integer checkListId) {
		this.checkListId = checkListId;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getAcName() {
		return acName;
	}

	public void setAcName(String acName) {
		this.acName = acName;
	}

	public String getCircuitInfo() {
		return circuitInfo;
	}

	public void setCircuitInfo(String circuitInfo) {
		this.circuitInfo = circuitInfo;
	}

	public String getVeri_Comments() {
		return veri_Comments;
	}

	public void setVeri_Comments(String veri_Comments) {
		this.veri_Comments = veri_Comments;
	}

	public String getVeri_Comments2() {
		return veri_Comments2;
	}

	public void setVeri_Comments2(String veri_Comments2) {
		this.veri_Comments2 = veri_Comments2;
	}

	public String getVeri_Comments3() {
		return veri_Comments3;
	}

	public void setVeri_Comments3(String veri_Comments3) {
		this.veri_Comments3 = veri_Comments3;
	}

	public String getFinVeri_Comments() {
		return finVeri_Comments;
	}

	public void setFinVeri_Comments(String finVeri_Comments) {
		this.finVeri_Comments = finVeri_Comments;
	}

	public String getAppr1_Comments() {
		return appr1_Comments;
	}

	public void setAppr1_Comments(String appr1_Comments) {
		this.appr1_Comments = appr1_Comments;
	}

	public String getAppr2_Comments() {
		return appr2_Comments;
	}

	public void setAppr2_Comments(String appr2_Comments) {
		this.appr2_Comments = appr2_Comments;
	}

	public String getAppr3_Comments() {
		return appr3_Comments;
	}

	public void setAppr3_Comments(String appr3_Comments) {
		this.appr3_Comments = appr3_Comments;
	}

	public String getFinAppr_Comments() {
		return finAppr_Comments;
	}

	public void setFinAppr_Comments(String finAppr_Comments) {
		this.finAppr_Comments = finAppr_Comments;
	}

	public String getProcessedBy_2() {
		return processedBy_2;
	}

	public void setProcessedBy_2(String processedBy_2) {
		this.processedBy_2 = processedBy_2;
	}

	public String getNoRecReason() {
		return noRecReason;
	}

	public void setNoRecReason(String noRecReason) {
		this.noRecReason = noRecReason;
	}

	public String getCoEntity() {
		return coEntity;
	}

	public void setCoEntity(String coEntity) {
		this.coEntity = coEntity;
	}

	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	;

}
