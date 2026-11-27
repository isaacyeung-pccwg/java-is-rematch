package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class CostItemDTO implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = -5509771368053712905L;
	private Integer id;
	private Integer invLineID;	
	private String  costType;
	private Integer costItemID;
	private Integer originalInvoiceId;
	
	private String  vendorCircuitID; 
	private String  vendorRefNo;
	private String  poNumber;
	private Integer poLineNum;
	private String orCurrency;
	private BigDecimal orUnitPrice;
	private BigDecimal orQuantity;
	private BigDecimal orAmount; 
	private BigDecimal orAmountUSD; 
	private BigDecimal reQuantity;
	private BigDecimal reAmount;
	private BigDecimal reAmountUSD;
	private BigDecimal paQuantity;
	private BigDecimal paAmount;
	private BigDecimal paAmountUSD;
	private String createUser;
	private Timestamp createDate;
	private String lastUpdUser;
	private Timestamp lastUpdDate;
	private Integer reqDetailID;
	private Integer termReqID; 
	private String woNum;
	private String glCode;
	private Integer signedCo; 
	private String vendorCode;
	private Integer voucherId;
	
	private List<CostItemReceivingDTO> receivingList = new ArrayList<CostItemReceivingDTO>();
	
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public Integer getInvLineID() {
		return invLineID;
	}
	public void setInvLineID(Integer invLineID) {
		this.invLineID = invLineID;
	}
	public String getCostType() {
		return costType;
	}
	public void setCostType(String costType) {
		this.costType = costType;
	}
	public Integer getCostItemID() {
		return costItemID;
	}
	public void setCostItemID(Integer costItemID) {
		this.costItemID = costItemID;
	}
	public String getVendorCircuitID() {
		return vendorCircuitID;
	}
	public void setVendorCircuitID(String vendorCircuitID) {
		this.vendorCircuitID = vendorCircuitID;
	}
	public String getVendorRefNo() {
		return vendorRefNo;
	}
	public void setVendorRefNo(String vendorRefNo) {
		this.vendorRefNo = vendorRefNo;
	}
	public String getPoNumber() {
		return poNumber;
	}
	public void setPoNumber(String poNumber) {
		this.poNumber = poNumber;
	}
	public Integer getPoLineNum() {
		return poLineNum;
	}
	public void setPoLineNum(Integer poLineNum) {
		this.poLineNum = poLineNum;
	}
	public String getOrCurrency() {
		return orCurrency;
	}
	public void setOrCurrency(String orCurrency) {
		this.orCurrency = orCurrency;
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
	public String getLastUpdUser() {
		return lastUpdUser;
	}
	public void setLastUpdUser(String lastUpdUser) {
		this.lastUpdUser = lastUpdUser;
	}
	public Timestamp getLastUpdDate() {
		return lastUpdDate;
	}
	public void setLastUpdDate(Timestamp lastUpdDate) {
		this.lastUpdDate = lastUpdDate;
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
	public String getGlCode() {
		return glCode;
	}
	public void setGlCode(String glCode) {
		this.glCode = glCode;
	}
	public List<CostItemReceivingDTO> getReceivingList() {
		return receivingList;
	}
	public void setReceivingList(List<CostItemReceivingDTO> receivingList) {
		this.receivingList = receivingList;
	}
	public void addReceiving(CostItemReceivingDTO dto) {
		this.receivingList.add(dto);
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
	public Integer getVoucherId() {
		return voucherId;
	}
	public void setVoucherId(Integer voucherId) {
		this.voucherId = voucherId;
	}
	public Integer getOriginalInvoiceId() {
		return originalInvoiceId;
	}
	public void setOriginalInvoiceId(Integer originalInvoiceId) {
		this.originalInvoiceId = originalInvoiceId;
	}
}
