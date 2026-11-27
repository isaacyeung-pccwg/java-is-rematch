package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class CostItemResponse implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = 6033233705154316500L;
	
//	@JsonProperty("cost_item_matching_id")
//	private int matchedCostItemId;
	
	@JsonProperty("cost_item_matching_id")
	private int costItemMatchingId;
	
	@JsonProperty("cost_type")
	private String  costType;
	
	@JsonProperty("cost_item_id")
	private int costItemID;;
	
	@JsonProperty("vendor_circuit_id")
	private String  vendorCircuitID; 
	
	@JsonProperty("vendor_order_ref_no")
	private String  vendorRefNo;	
	
	@JsonProperty("po_num")
	private String  pONumber;
	
	@JsonProperty("po_line_item")
	private int  pOLineNum;
	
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

	@JsonProperty("settled_quantity")
	private BigDecimal settledQuantity;
	
	@JsonProperty("settled_amt")
	private BigDecimal settledAmount;
	
	@JsonProperty("settled_amt_usd")
	private BigDecimal settledAmountUSD;
	
	@JsonProperty("signed_company_id")
	private Integer signedCo; 
	
	@JsonProperty("gl_code")
	private String glCode;
	
	@JsonProperty("vendor_code")
	private String vendorCode;

	public int getCostItemMatchingId() {
		return costItemMatchingId;
	}

	public void setCostItemMatchingId(int costItemMatchingId) {
		this.costItemMatchingId = costItemMatchingId;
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

	public String getpONumber() {
		return pONumber;
	}

	public void setpONumber(String pONumber) {
		this.pONumber = pONumber;
	}

	public int getpOLineNum() {
		return pOLineNum;
	}

	public void setpOLineNum(int pOLineNum) {
		this.pOLineNum = pOLineNum;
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

	public BigDecimal getSettledQuantity() {
		return settledQuantity;
	}

	public void setSettledQuantity(BigDecimal settledQuantity) {
		this.settledQuantity = settledQuantity;
	}

	public BigDecimal getSettledAmount() {
		return settledAmount;
	}

	public void setSettledAmount(BigDecimal settledAmount) {
		this.settledAmount = settledAmount;
	}

	public BigDecimal getSettledAmountUSD() {
		return settledAmountUSD;
	}

	public void setSettledAmountUSD(BigDecimal settledAmountUSD) {
		this.settledAmountUSD = settledAmountUSD;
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

	public String getGlCode() {
		return glCode;
	}

	public void setGlCode(String glCode) {
		this.glCode = glCode;
	}
}
