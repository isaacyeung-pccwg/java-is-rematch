package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class CostItemRequest implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = 6123233705154316500L;
	
	@JsonProperty("matched_cost_item_id")
	private int matchedCostItemId;
	
	@JsonProperty("cost_type")
	private String  costType;
	
	@JsonProperty("cost_item_id")
	private int costItemID;;
	
	@JsonProperty("vendor_circuit_id")
	private String  vendorCircuitID; 
	
	@JsonProperty("vendor_order_ref_no")
	private String vendorRefNo;	
	
	@JsonProperty("po_num")
	private String poNumber;
	
	@JsonProperty("po_line_item")
	private int  poLineNum;
	
	@JsonProperty("order_currency")
	private String  orCurrency;	
	
	@JsonProperty("order_unit_price")	
	private BigDecimal orUnitPrice;
	
	@JsonProperty("order_quantity")	
	private BigDecimal orQuantity;
	
	@JsonProperty("order_amt")	
	private BigDecimal orAmount; 
	
	@JsonProperty("order_amt_usd")	
	private BigDecimal orAmountUSD; 
	
	@JsonProperty("receipt_quantity")	
	private BigDecimal reQuantity;
	
	@JsonProperty("receipt_amt")	
	private BigDecimal reAmount;
	
	@JsonProperty("receipt_amt_usd")	
	private BigDecimal reAmountUSD;
	
	@JsonProperty("pay_quantity")
	private BigDecimal paQuantity;
	
	@JsonProperty("pay_amt")
	private BigDecimal paAmount;
	
	@JsonProperty("pay_amt_usd")
	private BigDecimal paAmountUSD;	
	
	@JsonProperty("create_user")	
	private String createUser;
	
	@JsonProperty("create_date")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
	private Date createDate;
	
	@JsonProperty("last_update_user")	
	private String lastUpdUser;
	
	@JsonProperty("last_update_date")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
	private Date lastUpdDate;

	@JsonProperty("receiving_info_list")
	private List<CostItemReceivingRequest> receivingInfoList;	
	
	@JsonProperty("gl_code")
	private String glCode;

	public int getMatchedCostItemId() {
		return matchedCostItemId;
	}

	public void setMatchedCostItemId(int matchedCostItemId) {
		this.matchedCostItemId = matchedCostItemId;
	}

	public String getCostType() {
		return costType;
	}

	public void setCostType(String costType) {
		this.costType = costType;
	}

	public int getCostItemID() {
		return costItemID;
	}

	public void setCostItemID(int costItemID) {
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

	public int getPoLineNum() {
		return poLineNum;
	}

	public void setPoLineNum(int poLineNum) {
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

	public Date getCreateDate() {
		return createDate;
	}

	public void setCreateDate(Date createDate) {
		this.createDate = createDate;
	}

	public String getLastUpdUser() {
		return lastUpdUser;
	}

	public void setLastUpdUser(String lastUpdUser) {
		this.lastUpdUser = lastUpdUser;
	}

	public Date getLastUpdDate() {
		return lastUpdDate;
	}

	public void setLastUpdDate(Date lastUpdDate) {
		this.lastUpdDate = lastUpdDate;
	}

	public List<CostItemReceivingRequest> getReceivingInfoList() {
		return receivingInfoList;
	}

	public void setReceivingInfoList(List<CostItemReceivingRequest> receivingInfoList) {
		this.receivingInfoList = receivingInfoList;
	}

	public String getGlCode() {
		return glCode;
	}

	public void setGlCode(String glCode) {
		this.glCode = glCode;
	}
}
