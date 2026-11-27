package com.pccw.insight.is.dto;

import java.io.Serializable;

public class CnCostItemListDTO implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 803041074207703090L;
	
	private Integer id;
	private Integer costItemMatchingId;
	private String invoiceId;
	private String invoiceLine;
	private Integer invoiceLnID;
	private String vendorRef;
	private String invoiceNum;
	private String poNum;
	private String currency;
	private Double unitPrice;
	private Integer costItemId;
	private String signedCo;
	private String vendorCode;
	private String srNum;
	private String popId;
	private String pccwGServiceID;
	private String itemStatus;
	private String requestUser;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}
	
	public Integer getCostItemMatchingId() {
		return costItemMatchingId;
	}

	public void setCostItemMatchingId(Integer costItemMatchingId) {
		this.costItemMatchingId = costItemMatchingId;
	}

	public String getInvoiceId() {
		return invoiceId;
	}

	public void setInvoiceId(String invoiceId) {
		this.invoiceId = invoiceId;
	}

	public String getInvoiceLine() {
		return invoiceLine;
	}

	public void setInvoiceLine(String invoiceLine) {
		this.invoiceLine = invoiceLine;
	}
	
	public Integer getInvoiceLnID() {
		return invoiceLnID;
	}
	
	public void setInvoiceLnID(Integer invoiceLnID) {
		this.invoiceLnID = invoiceLnID;
	}

	public String getVendorRef() {
		return vendorRef;
	}

	public void setVendorRef(String vendorRef) {
		this.vendorRef = vendorRef;
	}

	public String getInvoiceNum() {
		return invoiceNum;
	}

	public void setInvoiceNum(String invoiceNum) {
		this.invoiceNum = invoiceNum;
	}

	public String getPoNum() {
		return poNum;
	}

	public void setPoNum(String poNum) {
		this.poNum = poNum;
	}

	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	public Double getUnitPrice() {
		return unitPrice;
	}

	public void setUnitPrice(Double unitPrice) {
		this.unitPrice = unitPrice;
	}

	public Integer getCostItemId() {
		return costItemId;
	}

	public void setCostItemId(Integer costItemId) {
		this.costItemId = costItemId;
	}

	public String getSignedCo() {
		return signedCo;
	}

	public void setSignedCo(String signedCo) {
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

	public String getPopId() {
		return popId;
	}

	public void setPopId(String popId) {
		this.popId = popId;
	}

	public String getPccwGServiceID() {
		return pccwGServiceID;
	}

	public void setPccwGServiceID(String pccwGServiceID) {
		this.pccwGServiceID = pccwGServiceID;
	}

	public String getItemStatus() {
		return itemStatus;
	}

	public void setItemStatus(String itemStatus) {
		this.itemStatus = itemStatus;
	}

	public String getRequestUser() {
		return requestUser;
	}

	public void setRequestUser(String requestUser) {
		this.requestUser = requestUser;
	}

}
