package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class UpdateInvoiceLineItemDTO implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 3405790011594997275L;

	private Integer invoiceId;
	private Integer lineItemId;
	private Double invoiceAmt;
	private Double disputeAmt;
	private Double paidAmt;
	private Double paymentAmt;
	private Double cnOffsetAmt;
	private Double itemTaxAmt;
	private Double reverseTaxAmt;
	private Integer invoiceLine;
	private String description;
	private Date periodFrom;
	private Date periodTo;
	private Double chargeQty;
	private String vendorRef;
	private String poNum;
	private String nettingFlag;
	private Integer taxFlag;
	private String glCode;
	private String taxCode;
	private String PrRequester;
	private Integer currentStep;
	private Integer invCurrentStep;
	private String recordType;
	private String lineStatus;
	private String lastUpdateUser;
	
	private List<InsertISLineItemEventLogDTO> eventLogDtoList = new ArrayList<InsertISLineItemEventLogDTO>();

	private List<CostItemDTO> costItemDtoList = new ArrayList<CostItemDTO>();

	private List<CNOriginalInvoiceInfoDTO> cnOrgDetailDtoList = new ArrayList<CNOriginalInvoiceInfoDTO>();

	public Integer getInvoiceId() {
		return invoiceId;
	}

	public void setInvoiceId(Integer invoiceId) {
		this.invoiceId = invoiceId;
	}

	public Integer getLineItemId() {
		return lineItemId;
	}

	public void setLineItemId(Integer lineItemId) {
		this.lineItemId = lineItemId;
	}

	public Double getInvoiceAmt() {
		return invoiceAmt;
	}

	public void setInvoiceAmt(Double invoiceAmt) {
		this.invoiceAmt = invoiceAmt;
	}

	public Double getDisputeAmt() {
		return disputeAmt;
	}

	public void setDisputeAmt(Double disputeAmt) {
		this.disputeAmt = disputeAmt;
	}

	public Double getPaidAmt() {
		return paidAmt;
	}

	public void setPaidAmt(Double paidAmt) {
		this.paidAmt = paidAmt;
	}

	public Double getPaymentAmt() {
		return paymentAmt;
	}

	public void setPaymentAmt(Double paymentAmt) {
		this.paymentAmt = paymentAmt;
	}

	public Double getCnOffsetAmt() {
		return cnOffsetAmt;
	}

	public void setCnOffsetAmt(Double cnOffsetAmt) {
		this.cnOffsetAmt = cnOffsetAmt;
	}

	public Double getItemTaxAmt() {
		return itemTaxAmt;
	}

	public void setItemTaxAmt(Double itemTaxAmt) {
		this.itemTaxAmt = itemTaxAmt;
	}

	public Double getReverseTaxAmt() {
		return reverseTaxAmt;
	}

	public void setReverseTaxAmt(Double reverseTaxAmt) {
		this.reverseTaxAmt = reverseTaxAmt;
	}

	public Integer getInvoiceLine() {
		return invoiceLine;
	}

	public void setInvoiceLine(Integer invoiceLine) {
		this.invoiceLine = invoiceLine;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Date getPeriodFrom() {
		return periodFrom;
	}

	public void setPeriodFrom(Date periodFrom) {
		this.periodFrom = periodFrom;
	}

	public Date getPeriodTo() {
		return periodTo;
	}

	public void setPeriodTo(Date periodTo) {
		this.periodTo = periodTo;
	}

	public Double getChargeQty() {
		return chargeQty;
	}

	public void setChargeQty(Double chargeQty) {
		this.chargeQty = chargeQty;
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

	public String getNettingFlag() {
		return nettingFlag;
	}

	public void setNettingFlag(String nettingFlag) {
		this.nettingFlag = nettingFlag;
	}

	public Integer getTaxFlag() {
		return taxFlag;
	}

	public void setTaxFlag(Integer taxFlag) {
		this.taxFlag = taxFlag;
	}

	public String getGlCode() {
		return glCode;
	}

	public void setGlCode(String glCode) {
		this.glCode = glCode;
	}

	public String getTaxCode() {
		return taxCode;
	}

	public void setTaxCode(String taxCode) {
		this.taxCode = taxCode;
	}

	public String getPrRequester() {
		return PrRequester;
	}

	public void setPrRequester(String prRequester) {
		PrRequester = prRequester;
	}

	public Integer getCurrentStep() {
		return currentStep;
	}

	public void setCurrentStep(Integer currentStep) {
		this.currentStep = currentStep;
	}

	public Integer getInvCurrentStep() {
		return invCurrentStep;
	}

	public void setInvCurrentStep(Integer invCurrentStep) {
		this.invCurrentStep = invCurrentStep;
	}

	public String getRecordType() {
		return recordType;
	}

	public void setRecordType(String recordType) {
		this.recordType = recordType;
	}

	public String getLineStatus() {
		return lineStatus;
	}

	public void setLineStatus(String lineStatus) {
		this.lineStatus = lineStatus;
	}

	public String getLastUpdateUser() {
		return lastUpdateUser;
	}

	public void setLastUpdateUser(String lastUpdateUser) {
		this.lastUpdateUser = lastUpdateUser;
	}

	public List<InsertISLineItemEventLogDTO> getEventLogDtoList() {
		return eventLogDtoList;
	}

	public void setEventLogDtoList(List<InsertISLineItemEventLogDTO> evnetLogDtoList) {
		this.eventLogDtoList = evnetLogDtoList;
	}

	public void addEventLogDto(InsertISLineItemEventLogDTO dto) {
		this.eventLogDtoList.add(dto);
	}

	public List<CostItemDTO> getCostItemDtoList() {
		return costItemDtoList;
	}

	public void setCostItemDtoList(List<CostItemDTO> costItemDtoList) {
		this.costItemDtoList = costItemDtoList;
	}

	public void addCostItemDto(CostItemDTO dto) {
		this.costItemDtoList.add(dto);
	}

	public List<CNOriginalInvoiceInfoDTO> getCnOrgDetailDtoList() {
		return cnOrgDetailDtoList;
	}

	public void setCnOrgDetailDtoList(List<CNOriginalInvoiceInfoDTO> cnOrgDetailDtoList) {
		this.cnOrgDetailDtoList = cnOrgDetailDtoList;
	}

	public void addCnOrgDetailDto(CNOriginalInvoiceInfoDTO dto) {
		this.cnOrgDetailDtoList.add(dto);
	}

}
