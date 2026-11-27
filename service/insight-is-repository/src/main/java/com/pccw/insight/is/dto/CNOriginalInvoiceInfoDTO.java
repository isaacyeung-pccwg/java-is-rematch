package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class CNOriginalInvoiceInfoDTO implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1519670159415203548L;

	private Integer invLineID;
	private Integer originalInvoiceID;
	private Integer originalInvLine;
	private Integer originalInvLineID;
	private Double withholdAmount;
	private String currency;
	private String glCode;
	private Integer id2;
	private Integer costItemID;
	private Integer oInvLineID;
	private String vendorCircuitID;
	private String poNumber;
	private String paidCurrency;
	private String vendorRefNo;
	private Integer poLineNum;
	private Double paidUnitPrice;
	private Integer signedCo;
	private String vendorCode;
	private Integer reqDetailID;
	private Integer termReqID;
	private String woNum;
	private Double paidQuantity;
	private Double paidAmount;
	private String debitMemoNo;
	private String costType;
	private Double crdQuantity;
	private Double crdAmount;
	private Double crdAmountUSD;
	private Double paidAmountUSD;
	private Double withholdAmountUSD;
	private String cnType;
	private Integer isMatchCiId;
	
	private List<CNOriginalInvoiceReceivingInfoDTO> cnReceivingInfoList = new ArrayList<CNOriginalInvoiceReceivingInfoDTO>();

	public Integer getInvLineID() {
		return invLineID;
	}

	public void setInvLineID(Integer invLineID) {
		this.invLineID = invLineID;
	}

	public Integer getOriginalInvoiceID() {
		return originalInvoiceID;
	}

	public void setOriginalInvoiceID(Integer originalInvoiceID) {
		this.originalInvoiceID = originalInvoiceID;
	}

	public Integer getOriginalInvLine() {
		return originalInvLine;
	}

	public void setOriginalInvLine(Integer originalInvLine) {
		this.originalInvLine = originalInvLine;
	}

	public Integer getOriginalInvLineID() {
		return originalInvLineID;
	}

	public void setOriginalInvLineID(Integer originalInvLineID) {
		this.originalInvLineID = originalInvLineID;
	}

	public Double getWithholdAmount() {
		return withholdAmount;
	}

	public void setWithholdAmount(Double withholdAmount) {
		this.withholdAmount = withholdAmount;
	}

	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	public String getGlCode() {
		return glCode;
	}

	public void setGlCode(String glCode) {
		this.glCode = glCode;
	}

	public Integer getId2() {
		return id2;
	}

	public void setId2(Integer id2) {
		this.id2 = id2;
	}

	public Integer getCostItemID() {
		return costItemID;
	}

	public void setCostItemID(Integer costItemID) {
		this.costItemID = costItemID;
	}

	public Integer getoInvLineID() {
		return oInvLineID;
	}

	public void setoInvLineID(Integer oInvLineID) {
		this.oInvLineID = oInvLineID;
	}

	public String getVendorCircuitID() {
		return vendorCircuitID;
	}

	public void setVendorCircuitID(String vendorCircuitID) {
		this.vendorCircuitID = vendorCircuitID;
	}

	public String getPoNumber() {
		return poNumber;
	}

	public void setPoNumber(String poNumber) {
		this.poNumber = poNumber;
	}

	public String getPaidCurrency() {
		return paidCurrency;
	}

	public void setPaidCurrency(String paidCurrency) {
		this.paidCurrency = paidCurrency;
	}

	public String getVendorRefNo() {
		return vendorRefNo;
	}

	public void setVendorRefNo(String vendorRefNo) {
		this.vendorRefNo = vendorRefNo;
	}

	public Integer getPoLineNum() {
		return poLineNum;
	}

	public void setPoLineNum(Integer poLineNum) {
		this.poLineNum = poLineNum;
	}

	public Double getPaidUnitPrice() {
		return paidUnitPrice;
	}

	public void setPaidUnitPrice(Double paidUnitPrice) {
		this.paidUnitPrice = paidUnitPrice;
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

	public Integer getReqDetailID() {
		return reqDetailID;
	}

	public void setReqDetailID(Integer reqDetailID) {
		this.reqDetailID = reqDetailID;
	}

	public Integer getTermReqID() {
		return termReqID;
	}

	public void setTermReqID(Integer termReqID) {
		this.termReqID = termReqID;
	}

	public String getWoNum() {
		return woNum;
	}

	public void setWoNum(String woNum) {
		this.woNum = woNum;
	}

	public Double getPaidQuantity() {
		return paidQuantity;
	}

	public void setPaidQuantity(Double paidQuantity) {
		this.paidQuantity = paidQuantity;
	}

	public Double getPaidAmount() {
		return paidAmount;
	}

	public void setPaidAmount(Double paidAmount) {
		this.paidAmount = paidAmount;
	}

	public String getDebitMemoNo() {
		return debitMemoNo;
	}

	public void setDebitMemoNo(String debitMemoNo) {
		this.debitMemoNo = debitMemoNo;
	}

	public String getCostType() {
		return costType;
	}

	public void setCostType(String costType) {
		this.costType = costType;
	}

	public Double getCrdQuantity() {
		return crdQuantity;
	}

	public void setCrdQuantity(Double crdQuantity) {
		this.crdQuantity = crdQuantity;
	}

	public Double getCrdAmount() {
		return crdAmount;
	}

	public void setCrdAmount(Double crdAmount) {
		this.crdAmount = crdAmount;
	}

	public Double getCrdAmountUSD() {
		return crdAmountUSD;
	}

	public void setCrdAmountUSD(Double crdAmountUSD) {
		this.crdAmountUSD = crdAmountUSD;
	}

	public Double getPaidAmountUSD() {
		return paidAmountUSD;
	}

	public void setPaidAmountUSD(Double paidAmountUSD) {
		this.paidAmountUSD = paidAmountUSD;
	}

	public Double getWithholdAmountUSD() {
		return withholdAmountUSD;
	}

	public void setWithholdAmountUSD(Double withholdAmountUSD) {
		this.withholdAmountUSD = withholdAmountUSD;
	}

	public String getCnType() {
		return cnType;
	}

	public void setCnType(String cnType) {
		this.cnType = cnType;
	}

	public List<CNOriginalInvoiceReceivingInfoDTO> getCnReceivingInfoList() {
		return cnReceivingInfoList;
	}

	public void setCnReceivingInfoList(List<CNOriginalInvoiceReceivingInfoDTO> cnReceivingInfoList) {
		this.cnReceivingInfoList = cnReceivingInfoList;
	}

	public void addCnReceivingInfo(CNOriginalInvoiceReceivingInfoDTO dto) {
		this.cnReceivingInfoList.add(dto);
	}

	public Integer getIsMatchCiId() {
		return isMatchCiId;
	}

	public void setIsMatchCiId(Integer isMatchCiId) {
		this.isMatchCiId = isMatchCiId;
	}
}
