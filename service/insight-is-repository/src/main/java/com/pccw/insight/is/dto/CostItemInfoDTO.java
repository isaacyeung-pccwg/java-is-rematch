package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.Date;

public class CostItemInfoDTO implements Serializable {

	private Integer costItemID;
	private String ciId;
	private String vendorCircuitID;
	private String pONumber;
	private String orCurrency;

	private String vendorRefNo;
	private Integer pOLineNum;
	private BigDecimal orUnitPrice;
	private BigDecimal orQuantity;
	private BigDecimal orAmount;
	private BigDecimal orAmountUSD;
	private Integer signedCo;
	private String vendorCode;
	private BigDecimal reQuantity;
	private BigDecimal reAmount;
	private BigDecimal reAmountUSD;
	private String costType;
	private Integer reqDetailId;
	private Integer termReqId;
	private String woNum;
	private String glCode;
	private BigDecimal seQuantity;
	private BigDecimal seAmount;
	private BigDecimal seAmountUsd;
	private BigDecimal paQuantity;
	private BigDecimal paAmount;
	private BigDecimal paAmountUSD;

	public Integer getCostItemID() {
		return costItemID;
	}

	public void setCostItemID(Integer costItemID) {
		this.costItemID = costItemID;
	}

	public String getCiId() {
		return ciId;
	}

	public void setCiId(String ciId) {
		this.ciId = ciId;
	}

	public String getVendorCircuitID() {
		return vendorCircuitID;
	}

	public void setVendorCircuitID(String vendorCircuitID) {
		this.vendorCircuitID = vendorCircuitID;
	}

	public String getpONumber() {
		return pONumber;
	}

	public void setpONumber(String pONumber) {
		this.pONumber = pONumber;
	}

	public String getOrCurrency() {
		return orCurrency;
	}

	public void setOrCurrency(String orCurrency) {
		this.orCurrency = orCurrency;
	}

	public String getVendorRefNo() {
		return vendorRefNo;
	}

	public void setVendorRefNo(String vendorRefNo) {
		this.vendorRefNo = vendorRefNo;
	}

	public Integer getpOLineNum() {
		return pOLineNum;
	}

	public void setpOLineNum(Integer pOLineNum) {
		this.pOLineNum = pOLineNum;
	}

	public BigDecimal getOrUnitPrice() {
		return orUnitPrice;
	}

	public void setOrUnitPrice(BigDecimal orUnitPrice) {
		this.orUnitPrice = orUnitPrice;
	}

	public BigDecimal getOrQuantity() {
		return orQuantity;
	}

	public void setOrQuantity(BigDecimal orQuantity) {
		this.orQuantity = orQuantity;
	}

	public BigDecimal getOrAmount() {
		return orAmount;
	}

	public void setOrAmount(BigDecimal orAmount) {
		this.orAmount = orAmount;
	}

	public BigDecimal getOrAmountUSD() {
		return orAmountUSD;
	}

	public void setOrAmountUSD(BigDecimal orAmountUSD) {
		this.orAmountUSD = orAmountUSD;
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

	public BigDecimal getReAmountUSD() {
		return reAmountUSD;
	}

	public void setReAmountUSD(BigDecimal reAmountUSD) {
		this.reAmountUSD = reAmountUSD;
	}

	public String getCostType() {
		return costType;
	}

	public void setCostType(String costType) {
		this.costType = costType;
	}

	public Integer getReqDetailId() {
		return reqDetailId;
	}

	public void setReqDetailId(Integer reqDetailId) {
		this.reqDetailId = reqDetailId;
	}

	public Integer getTermReqId() {
		return termReqId;
	}

	public void setTermReqId(Integer termReqId) {
		this.termReqId = termReqId;
	}

	public String getWoNum() {
		return woNum;
	}

	public void setWoNum(String woNum) {
		this.woNum = woNum;
	}

	public String getGlCode() {
		return glCode;
	}

	public void setGlCode(String glCode) {
		this.glCode = glCode;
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

	public BigDecimal getPaAmountUSD() {
		return paAmountUSD;
	}

	public void setPaAmountUSD(BigDecimal paAmountUSD) {
		this.paAmountUSD = paAmountUSD;
	}

}
