package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class LineItemCNOrgInvInfoResponse implements Serializable {

	
	/**
	 * 
	 */
	private static final long serialVersionUID = 500052085642029866L;
	
	
	
	@JsonProperty("invoice_line_item_id")
	private Integer invoiceLineItemId;
	
	@JsonProperty("org_invoice_id")
	private Integer orgInvoiceId;
	
	@JsonProperty("org_inv_line")
	private Integer orgInvLine;
	
	@JsonProperty("org_inv_line_id")
	private Integer orgInvLineId;
	
	@JsonProperty("with_hold_amount")
	private Double withHoldAmount;
	
	@JsonProperty("with_hold_amount_usd")
	private Double withHoldAmountUsd;
	
	@JsonProperty("cost_item_matching_id")
	private Integer isMatchCIId;
	
	@JsonProperty("cr_amt")
	private Double crAmt;
	
	@JsonProperty("cr_quantity")
	private Double crQuantity;
	
	@JsonProperty("create_user")
	private String creaeUser;
	
	@JsonProperty("create_user_name")
	private String createUserName;
	
	@JsonProperty("create_date")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss",timezone = "GMT+8")
	private Date createDate;
	
	@JsonProperty("last_update_user")
	private String lastUpdateUser;
	
	@JsonProperty("last_update_user_name")
	private String lastUpdateUserName;
	
	@JsonProperty("last_update_date")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss",timezone = "GMT+8")
	private Date lastUpdatDate;
	
	@JsonProperty("gl_code")
	private String glCode;
	
	@JsonProperty("cost_item_id")
	private Integer costItemId;
	
	@JsonProperty("vendor_circuit_id")
	private String vendorCircuitId;
	
	@JsonProperty("po_num")
	private String poNum;
	
	@JsonProperty("paid_currency")
	private String paidCurrency;
	
	@JsonProperty("vendor_ref_no")
	private String vendorRefNo;
	
	@JsonProperty("po_line_num")
	private Integer poLineNum;
	
	@JsonProperty("paid_unit_price")	
	private Double paidUnitPrice;
	
	@JsonProperty("signed_company_id")
	private Integer signedCompanyId;
	
	@JsonProperty("vendor_code")
	private String vendorCode;
	
	@JsonProperty("req_detail_id")
	private Integer reqDetailId;
	
	@JsonProperty("term_req_id")
	private Integer termReqId;
	
	@JsonProperty("wo_num")
	private String woNum;
	
	@JsonProperty("paid_quantity")
	private Double paidQuantity;
	
	@JsonProperty("paid_amt")
	private Double paidAmt;
	
	@JsonProperty("debit_memo_no")
	private String debitMenoNo;
	
	@JsonProperty("cost_type")
	private String costType;
	
	@JsonProperty("crd_quantity")
	private Double crdQuantity;
	
	@JsonProperty("crd_amt")
	private Double crdAmt;
	
	@JsonProperty("cn_type")
	private String cnType;
	
	@JsonProperty("cr_amt_usd")
	private Double crAmtUsd;
	
	@JsonProperty("paid_amt_usd")
	private Double paidAmtUd;
	
	@JsonProperty("crd_amount_usd")
	private Double crdAmountUsd;

	public Integer getInvoiceLineItemId() {
		return invoiceLineItemId;
	}

	public void setInvoiceLineItemId(Integer invoiceLineItemId) {
		this.invoiceLineItemId = invoiceLineItemId;
	}

	public Integer getOrgInvoiceId() {
		return orgInvoiceId;
	}

	public void setOrgInvoiceId(Integer orgInvoiceId) {
		this.orgInvoiceId = orgInvoiceId;
	}

	public Integer getOrgInvLine() {
		return orgInvLine;
	}

	public void setOrgInvLine(Integer orgInvLine) {
		this.orgInvLine = orgInvLine;
	}

	public Integer getOrgInvLineId() {
		return orgInvLineId;
	}

	public void setOrgInvLineId(Integer orgInvLineId) {
		this.orgInvLineId = orgInvLineId;
	}

	public Double getWithHoldAmount() {
		return withHoldAmount;
	}

	public void setWithHoldAmount(Double withHoldAmount) {
		this.withHoldAmount = withHoldAmount;
	}

	public Double getWithHoldAmountUsd() {
		return withHoldAmountUsd;
	}

	public void setWithHoldAmountUsd(Double withHoldAmountUsd) {
		this.withHoldAmountUsd = withHoldAmountUsd;
	}

	public Integer getIsMatchCIId() {
		return isMatchCIId;
	}

	public void setIsMatchCIId(Integer isMatchCIId) {
		this.isMatchCIId = isMatchCIId;
	}

	public Double getCrAmt() {
		return crAmt;
	}

	public void setCrAmt(Double crAmt) {
		this.crAmt = crAmt;
	}

	public Double getCrQuantity() {
		return crQuantity;
	}

	public void setCrQuantity(Double crQuantity) {
		this.crQuantity = crQuantity;
	}

	public String getCreaeUser() {
		return creaeUser;
	}

	public void setCreaeUser(String creaeUser) {
		this.creaeUser = creaeUser;
	}

	public String getCreateUserName() {
		return createUserName;
	}

	public void setCreateUserName(String createUserName) {
		this.createUserName = createUserName;
	}

	public Date getCreateDate() {
		return createDate;
	}

	public void setCreateDate(Date createDate) {
		this.createDate = createDate;
	}

	public String getLastUpdateUser() {
		return lastUpdateUser;
	}

	public void setLastUpdateUser(String lastUpdateUser) {
		this.lastUpdateUser = lastUpdateUser;
	}

	public String getLastUpdateUserName() {
		return lastUpdateUserName;
	}

	public void setLastUpdateUserName(String lastUpdateUserName) {
		this.lastUpdateUserName = lastUpdateUserName;
	}

	public Date getLastUpdatDate() {
		return lastUpdatDate;
	}

	public void setLastUpdatDate(Date lastUpdatDate) {
		this.lastUpdatDate = lastUpdatDate;
	}

	public String getGlCode() {
		return glCode;
	}

	public void setGlCode(String glCode) {
		this.glCode = glCode;
	}

	public Integer getCostItemId() {
		return costItemId;
	}

	public void setCostItemId(Integer costItemId) {
		this.costItemId = costItemId;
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

	public Double getPaidQuantity() {
		return paidQuantity;
	}

	public void setPaidQuantity(Double paidQuantity) {
		this.paidQuantity = paidQuantity;
	}

	public Double getPaidAmt() {
		return paidAmt;
	}

	public void setPaidAmt(Double paidAmt) {
		this.paidAmt = paidAmt;
	}

	public String getDebitMenoNo() {
		return debitMenoNo;
	}

	public void setDebitMenoNo(String debitMenoNo) {
		this.debitMenoNo = debitMenoNo;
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

	public Double getCrdAmt() {
		return crdAmt;
	}

	public void setCrdAmt(Double crdAmt) {
		this.crdAmt = crdAmt;
	}

	public String getCnType() {
		return cnType;
	}

	public void setCnType(String cnType) {
		this.cnType = cnType;
	}

	public Double getCrAmtUsd() {
		return crAmtUsd;
	}

	public void setCrAmtUsd(Double crAmtUsd) {
		this.crAmtUsd = crAmtUsd;
	}

	public Double getPaidAmtUd() {
		return paidAmtUd;
	}

	public void setPaidAmtUd(Double paidAmtUd) {
		this.paidAmtUd = paidAmtUd;
	}

	public Double getCrdAmountUsd() {
		return crdAmountUsd;
	}

	public void setCrdAmountUsd(Double crdAmountUsd) {
		this.crdAmountUsd = crdAmountUsd;
	}
		
}
