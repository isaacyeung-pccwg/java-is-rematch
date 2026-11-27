package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class CostItemInfoResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 2847477802770079465L;

	@JsonProperty("cost_item_id")
	private Integer costItemId;

	@JsonProperty("ci_id")
	private String ciId;

	@JsonProperty("vendor_circuit_id")
	private String vendorCircuitId;;

	@JsonProperty("po_num")
	private String poNum;

	@JsonProperty("order_currency")
	private String orderCurrency;

	@JsonProperty("vendor_ref_no")
	private String vendorRefNo;

	@JsonProperty("po_line_item")
	private Integer pOLineNum;

	@JsonProperty("order_unit_price")
	private BigDecimal orderUnitPrice;

	@JsonProperty("order_quantity")
	private BigDecimal orQuantity;

	@JsonProperty("order_amt")
	private BigDecimal orAmount;

	@JsonProperty("order_amt_usd")
	private BigDecimal orAmountUSD;
	@JsonProperty("signed_company_id")
	private Integer signedCompanyId;
	@JsonProperty("vendor_code")
	private String vendorCode;
	@JsonProperty("receipt_quantity")
	private BigDecimal reQuantity;

	@JsonProperty("receipt_amt")
	private BigDecimal reAmount;

	@JsonProperty("receipt_amt_usd")
	private BigDecimal reAmountUSD;
	@JsonProperty("cost_type")
	private String costType;
	@JsonProperty("req_detail_id")
	private Integer reqDetailId;
	@JsonProperty("term_req_id")
	private Integer termReqId;
	@JsonProperty("wo_num")
	private String woNum;
	@JsonProperty("gl_code")
	private String glCode;
	@JsonProperty("settled_quantity")
	private BigDecimal seQuantity;

	@JsonProperty("settled_amount")
	private BigDecimal seAmount;

	@JsonProperty("settled_amount_usd")
	private BigDecimal seAmountUsd;
	@JsonProperty("pa_quantity")
	private BigDecimal paQuantity;

	@JsonProperty("pa_amount")
	private BigDecimal paAmount;

	@JsonProperty("pa_amount_usd")
	private BigDecimal paAmountUSD;
	@JsonProperty("receiving_info_list")
	private List<CostItemReceivingInfoResponse> ciReceivingInfoList;
	public Integer getCostItemId() {
		return costItemId;
	}
	public void setCostItemId(Integer costItemId) {
		this.costItemId = costItemId;
	}
	public String getCiId() {
		return ciId;
	}
	public void setCiId(String ciId) {
		this.ciId = ciId;
	}
	public String getVendorCircuitId() {
		return vendorCircuitId;
	}
	public void setVendorCircuitId(String vendorCircuitId) {
		this.vendorCircuitId = vendorCircuitId;
	}
	public String getPoNum() {
		return poNum;
	}
	public void setPoNum(String poNum) {
		this.poNum = poNum;
	}
	public String getOrderCurrency() {
		return orderCurrency;
	}
	public void setOrderCurrency(String orderCurrency) {
		this.orderCurrency = orderCurrency;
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
	public BigDecimal getOrderUnitPrice() {
		return orderUnitPrice;
	}
	public void setOrderUnitPrice(BigDecimal orderUnitPrice) {
		this.orderUnitPrice = orderUnitPrice;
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
	public Integer getSignedCompanyId() {
		return signedCompanyId;
	}
	public void setSignedCompanyId(Integer signedCompanyId) {
		this.signedCompanyId = signedCompanyId;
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
	public List<CostItemReceivingInfoResponse> getCiReceivingInfoList() {
		return ciReceivingInfoList;
	}
	public void setCiReceivingInfoList(List<CostItemReceivingInfoResponse> ciReceivingInfoList) {
		this.ciReceivingInfoList = ciReceivingInfoList;
	}

}
