package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.util.Date;

public class CrCostDetailDTO implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -3384108977180256505L;
	private String customerId;
	private String partnerId;
	private String invoiceNo;
	private Integer circuitId;
	private String payType;
	private String ccy;
	private Double outStanding;
	private Double amount;
	private String justification;
	private Date payFrm;
	private Date payTo;
	private Integer payAll;
	private String acName;
	private Integer chargeId;
	private String formatCircuitId;

	public String getCustomerId() {
		return customerId;
	}

	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}

	public String getPartnerId() {
		return partnerId;
	}

	public void setPartnerId(String partnerId) {
		this.partnerId = partnerId;
	}

	public String getInvoiceNo() {
		return invoiceNo;
	}

	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}

	public Integer getCircuitId() {
		return circuitId;
	}

	public void setCircuitId(Integer circuitId) {
		this.circuitId = circuitId;
	}

	public String getPayType() {
		return payType;
	}

	public void setPayType(String payType) {
		this.payType = payType;
	}

	public String getCcy() {
		return ccy;
	}

	public void setCcy(String ccy) {
		this.ccy = ccy;
	}

	public Double getOutStanding() {
		return outStanding;
	}

	public void setOutStanding(Double outStanding) {
		this.outStanding = outStanding;
	}

	public Double getAmount() {
		return amount;
	}

	public void setAmount(Double amount) {
		this.amount = amount;
	}

	public String getJustification() {
		return justification;
	}

	public void setJustification(String justification) {
		this.justification = justification;
	}

	public Date getPayFrm() {
		return payFrm;
	}

	public void setPayFrm(Date payFrm) {
		this.payFrm = payFrm;
	}

	public Date getPayTo() {
		return payTo;
	}

	public void setPayTo(Date payTo) {
		this.payTo = payTo;
	}

	public Integer getPayAll() {
		return payAll;
	}

	public void setPayAll(Integer payAll) {
		this.payAll = payAll;
	}

	public String getAcName() {
		return acName;
	}

	public void setAcName(String acName) {
		this.acName = acName;
	}

	public Integer getChargeId() {
		return chargeId;
	}

	public void setChargeId(Integer chargeId) {
		this.chargeId = chargeId;
	}

	public String getFormatCircuitId() {
		return formatCircuitId;
	}

	public void setFormatCircuitId(String formatCircuitId) {
		this.formatCircuitId = formatCircuitId;
	}

}
