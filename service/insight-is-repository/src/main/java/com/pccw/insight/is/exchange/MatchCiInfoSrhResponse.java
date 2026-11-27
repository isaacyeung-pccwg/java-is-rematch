package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class MatchCiInfoSrhResponse implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 415807755700332005L;

	@JsonProperty("id")
	private Integer id;
	
	@JsonProperty("matchCiId")
    private Long matchCiId;
	
	@JsonProperty("invLineId")
    private Long invLineId;

	@JsonProperty("costTypeDesc")
    private String costTypeDesc;
	
	@JsonProperty("fullCiId")
    private String fullCiId;
	
	@JsonProperty("ponum")
	private String ponum;
	
	@JsonProperty("poLineNum")
	private String poLineNum;
	
	@JsonProperty("itemstatus")
	private String itemStatus;
	
	@JsonProperty("startdate")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
	private Date startDate;
	
	@JsonProperty("enddate")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
	private Date endDate;

	@JsonProperty("previd")
	private Integer previd;
	
	@JsonProperty("signedCo")
	private Integer signedCo;
	
	@JsonProperty("vendorCode")
	private String vendorCode;
	
	@JsonProperty("glCode")
	private String glCode;
	
	@JsonProperty("srNum")
	private String srNum;
	
	@JsonProperty("description")
	private String description;
	
	@JsonProperty("vendorCircuitId")
	private String vendorCircuitId;
	
	@JsonProperty("vendorDocNum")
	private String vendorDocNum;
	
	@JsonProperty("currency")
	private String currency;
	
	@JsonProperty("unitCost")
	private BigDecimal unitCost;
	
	@JsonProperty("ciExchangeRate")
	private BigDecimal ciExchangeRate;
	
	@JsonProperty("quantity")
	private Integer quantity;
	
	@JsonProperty("amount")
	private BigDecimal amount;
	
	@JsonProperty("usdAmount")
	private BigDecimal usdAmount;
	
	@JsonProperty("reQuantity")
	private BigDecimal reQuantity;
	
	@JsonProperty("reAmount")
	private BigDecimal reAmount;
	
	@JsonProperty("reAmountUsd")
	private BigDecimal reAmountUsd;
	
	@JsonProperty("seQuantity")
	private BigDecimal seQuantity;
	
	@JsonProperty("seAmount")
	private BigDecimal seAmount;
	
	@JsonProperty("seAmountUsd")
	private BigDecimal seAmountUsd;
	
	@JsonProperty("paQuantity")
	private BigDecimal paQuantity;
	
	@JsonProperty("paAmount")
	private BigDecimal paAmount;
	
	@JsonProperty("paAmountUsd")
	private BigDecimal paAmountUsd;
	
	@JsonProperty("voucherId")
	private Long voucherId;
	
	@JsonProperty("voucherLine")
	private Long voucherLine;
	
	
	@JsonProperty("requestUser")
    private String requestUser;
    
    @JsonProperty("reqId")
    private String reqId;
    
    @JsonProperty("pccwgServiceId")
    private String pccwgServiceId;
    
    @JsonProperty("coName")
    private String coName;
    
    @JsonProperty("staffName")
    private String staffName;
    
    @JsonProperty("createUserName")
    private String createUserName;
    
    @JsonProperty("updateUserName")
    private String updateUserName;
    
    @JsonProperty("createDate")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
	private Date createDate;
    
    @JsonProperty("lastUpdDate")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private Date lastUpdDate;
    
    @JsonProperty("receivingInfoList")
	private List<ReceivingMatchInfoSrhResponse> receivingInfoList;
    
	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getPonum() {
		return ponum;
	}

	public void setPonum(String ponum) {
		this.ponum = ponum;
	}

	public String getItemStatus() {
		return itemStatus;
	}

	public void setItemStatus(String itemStatus) {
		this.itemStatus = itemStatus;
	}

	public Date getStartDate() {
		return startDate;
	}

	public void setStartDate(Date startDate) {
		this.startDate = startDate;
	}

	public Date getEndDate() {
		return endDate;
	}

	public void setEndDate(Date endDate) {
		this.endDate = endDate;
	}

	public Integer getPrevid() {
		return previd;
	}

	public void setPrevid(Integer previd) {
		this.previd = previd;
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

	public String getSrNum() {
		return srNum;
	}

	public void setSrNum(String srNum) {
		this.srNum = srNum;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getVendorCircuitId() {
		return vendorCircuitId;
	}

	public void setVendorCircuitId(String vendorCircuitId) {
		this.vendorCircuitId = vendorCircuitId;
	}

	public String getVendorDocNum() {
		return vendorDocNum;
	}

	public void setVendorDocNum(String vendorDocNum) {
		this.vendorDocNum = vendorDocNum;
	}

	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	public BigDecimal getUnitCost() {
		return unitCost;
	}

	public void setUnitCost(BigDecimal unitCost) {
		this.unitCost = unitCost;
	}

	public Integer getQuantity() {
		return quantity;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public String getRequestUser() {
		return requestUser;
	}

	public void setRequestUser(String requestUser) {
		this.requestUser = requestUser;
	}

	public String getReqId() {
		return reqId;
	}

	public void setReqId(String reqId) {
		this.reqId = reqId;
	}

	public String getPccwgServiceId() {
		return pccwgServiceId;
	}

	public void setPccwgServiceId(String pccwgServiceId) {
		this.pccwgServiceId = pccwgServiceId;
	}

	public String getCoName() {
		return coName;
	}

	public void setCoName(String coName) {
		this.coName = coName;
	}

	public String getStaffName() {
		return staffName;
	}

	public void setStaffName(String staffName) {
		this.staffName = staffName;
	}

	public String getCostTypeDesc() {
		return costTypeDesc;
	}

	public void setCostTypeDesc(String costTypeDesc) {
		this.costTypeDesc = costTypeDesc;
	}

	public String getFullCiId() {
		return fullCiId;
	}

	public void setFullCiId(String fullCiId) {
		this.fullCiId = fullCiId;
	}

	public Long getMatchCiId() {
		return matchCiId;
	}

	public void setMatchCiId(Long matchCiId) {
		this.matchCiId = matchCiId;
	}

	public Long getInvLineId() {
		return invLineId;
	}

	public void setInvLineId(Long invLineId) {
		this.invLineId = invLineId;
	}

	public BigDecimal getUsdAmount() {
		return usdAmount;
	}

	public void setUsdAmount(BigDecimal usdAmount) {
		this.usdAmount = usdAmount;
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

	public BigDecimal getReAmountUsd() {
		return reAmountUsd;
	}

	public void setReAmountUsd(BigDecimal reAmountUsd) {
		this.reAmountUsd = reAmountUsd;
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

	public String getCreateUserName() {
		return createUserName;
	}

	public void setCreateUserName(String createUserName) {
		this.createUserName = createUserName;
	}

	public String getUpdateUserName() {
		return updateUserName;
	}

	public void setUpdateUserName(String updateUserName) {
		this.updateUserName = updateUserName;
	}

	public Date getCreateDate() {
		return createDate;
	}

	public void setCreateDate(Date createDate) {
		this.createDate = createDate;
	}

	public Date getLastUpdDate() {
		return lastUpdDate;
	}

	public void setLastUpdDate(Date lastUpdDate) {
		this.lastUpdDate = lastUpdDate;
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

	public BigDecimal getPaAmountUsd() {
		return paAmountUsd;
	}

	public void setPaAmountUsd(BigDecimal paAmountUsd) {
		this.paAmountUsd = paAmountUsd;
	}

	public String getPoLineNum() {
		return poLineNum;
	}

	public void setPoLineNum(String poLineNum) {
		this.poLineNum = poLineNum;
	}

	public String getGlCode() {
		return glCode;
	}

	public void setGlCode(String glCode) {
		this.glCode = glCode;
	}

	public BigDecimal getCiExchangeRate() {
		return ciExchangeRate;
	}

	public void setCiExchangeRate(BigDecimal ciExchangeRate) {
		this.ciExchangeRate = ciExchangeRate;
	}

	public List<ReceivingMatchInfoSrhResponse> getReceivingInfoList() {
		return receivingInfoList;
	}

	public void setReceivingInfoList(List<ReceivingMatchInfoSrhResponse> receivingInfoList) {
		this.receivingInfoList = receivingInfoList;
	}

	public Long getVoucherId() {
		return voucherId;
	}

	public void setVoucherId(Long voucherId) {
		this.voucherId = voucherId;
	}

	public Long getVoucherLine() {
		return voucherLine;
	}

	public void setVoucherLine(Long voucherLine) {
		this.voucherLine = voucherLine;
	}

	
	
	/*
	
	@JsonProperty("creator")
	private String creator;
	
	@JsonProperty("creator_login")
	private String creatorLogin;
	
	@JsonProperty("cn_verifier")
	private String cnVerifier;

	@JsonProperty("cn_verifier_login")
	private String cnVerifierLogin;
	
	@JsonProperty("functional_verifier")
	private String functionalVerifier;
	
	@JsonProperty("functional_verifier_login")
	private String functionalVerifierLogin;
	
	@JsonProperty("payment_processor")
	private String paymentProcessor;
	
	@JsonProperty("payment_processor_login")
	private String paymentProcessorLogin;
	
	@JsonProperty("voucher_processor")
	private String voucherProcessor;
	
	@JsonProperty("voucher_processor_login")
	private String voucherProcessorLogin;
	
	@JsonProperty("create_user")
	private String createUser;
	
	@JsonProperty("create_date")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
	private Timestamp createDate;
	
	@JsonProperty("last_update_user")
	private String lastUpdateUser;
	
	@JsonProperty("last_update_date")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
	private Timestamp lastUpdateDate;
	
	@JsonProperty("signed_company_id")
	private Integer signedCompanyID;
		
	@JsonProperty("signed_company_name")
	private String signedCompanyName;
	
	@JsonProperty("charge_to_company")
	private String chargeToCompany;
	
	@JsonProperty("vendor")
	private String vendor;
	
	@JsonProperty("pay_to")
	private String payTo;
	
	@JsonProperty("payment_type")
	private String paymentType;
	
	@JsonProperty("invoice_number")
	private String invoiceNumber;
	
	@JsonProperty("invoice_receive_date")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
	private Date invoiceReceiveDate;
	
	@JsonProperty("invoice_date")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
	private Date invoiceDate;
	
	@JsonProperty("payment_due_date")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
	private Date paymentDueDate;
	
	@JsonProperty("currency")
	private String currency;
	
	@JsonProperty("invoiced_amount")
	private Double invoicedAmount;

	@JsonProperty("invoiced_amount_usd")
	private Double invoicedAmountUsd;
	
	@JsonProperty("total_paid_amount")
	private Double totalPaidAmount;
	
	@JsonProperty("total_payment_amount")
	private Double totalPaymentAmount;
	
	@JsonProperty("total_credit_note_offset_amount")
	private Double totalCreditNoteOffsetAmount;
	
	@JsonProperty("total_withhold_amount")
	private Double totalWithholdAmount;
	
	@JsonProperty("total_charged_tax_amount")
	private Double totalChargedTaxAmount;
	
	@JsonProperty("total_calculated_tax_amount")
	private Double totalCalculatedTaxAmount;
	
	@JsonProperty("payment_flag")
	private String paymentFlag;
	
	@JsonProperty("role")
	private String role;
	
	@JsonProperty("vip_vendor")
	private boolean vipVendor;
	
	@JsonProperty("over_due")
	private boolean overDue;
	
	@JsonProperty("cr_filtered")
	private Integer crFiltered;
	
	@JsonProperty("current_step")
	private Integer currentStep;
	
	@JsonProperty("creator_region")
	private String creatorRegion;
	
	public Integer getCurrentStep() {
		return currentStep;
	}
	public void setCurrentStep(Integer currentStep) {
		this.currentStep = currentStep;
	}
	public Integer getInvoiceID() {
		return invoiceID;
	}
	public void setInvoiceID(Integer invoiceID) {
		this.invoiceID = invoiceID;
	}
	public String getInvoiceDisplayID() {
		return invoiceDisplayID;
	}
	public void setInvoiceDisplayID(String invoiceDisplayID) {
		this.invoiceDisplayID = invoiceDisplayID;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getCreator() {
		return creator;
	}
	public void setCreator(String creator) {
		this.creator = creator;
	}	
	public String getCnVerifier() {
		return cnVerifier;
	}
	public void setCnVerifier(String cnVerifier) {
		this.cnVerifier = cnVerifier;
	}
	public String getFunctionalVerifier() {
		return functionalVerifier;
	}
	public void setFunctionalVerifier(String functionalVerifier) {
		this.functionalVerifier = functionalVerifier;
	}
	public String getPaymentProcessor() {
		return paymentProcessor;
	}
	public void setPaymentProcessor(String paymentProcessor) {
		this.paymentProcessor = paymentProcessor;
	}
	public String getVoucherProcessor() {
		return voucherProcessor;
	}
	public void setVoucherProcessor(String voucherProcessor) {
		this.voucherProcessor = voucherProcessor;
	}
	public String getCreatorLogin() {
		return creatorLogin;
	}
	public void setCreatorLogin(String creatorLogin) {
		this.creatorLogin = creatorLogin;
	}
	public String getCnVerifierLogin() {
		return cnVerifierLogin;
	}
	public void setCnVerifierLogin(String cnVerifierLogin) {
		this.cnVerifierLogin = cnVerifierLogin;
	}
	public String getFunctionalVerifierLogin() {
		return functionalVerifierLogin;
	}
	public void setFunctionalVerifierLogin(String functionalVerifierLogin) {
		this.functionalVerifierLogin = functionalVerifierLogin;
	}
	public String getPaymentProcessorLogin() {
		return paymentProcessorLogin;
	}
	public void setPaymentProcessorLogin(String paymentProcessorLogin) {
		this.paymentProcessorLogin = paymentProcessorLogin;
	}
	public String getVoucherProcessorLogin() {
		return voucherProcessorLogin;
	}
	public void setVoucherProcessorLogin(String voucherProcessorLogin) {
		this.voucherProcessorLogin = voucherProcessorLogin;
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
	public String getLastUpdateUser() {
		return lastUpdateUser;
	}
	public void setLastUpdateUser(String lastUpdateUser) {
		this.lastUpdateUser = lastUpdateUser;
	}
	public Timestamp getLastUpdateDate() {
		return lastUpdateDate;
	}
	public void setLastUpdateDate(Timestamp lastUpdateDate) {
		this.lastUpdateDate = lastUpdateDate;
	}
	public Integer getSignedCompanyID() {
		return signedCompanyID;
	}
	public void setSignedCompanyID(Integer signedCompanyID) {
		this.signedCompanyID = signedCompanyID;
	}
	public String getSignedCompanyName() {
		return signedCompanyName;
	}
	public void setSignedCompanyName(String signedCompanyName) {
		this.signedCompanyName = signedCompanyName;
	}
	public String getChargeToCompany() {
		return chargeToCompany;
	}
	public void setChargeToCompany(String chargeToCompany) {
		this.chargeToCompany = chargeToCompany;
	}
	public String getVendor() {
		return vendor;
	}
	public void setVendor(String vendor) {
		this.vendor = vendor;
	}
	public String getPayTo() {
		return payTo;
	}
	public void setPayTo(String payTo) {
		this.payTo = payTo;
	}
	public String getPaymentType() {
		return paymentType;
	}
	public void setPaymentType(String paymentType) {
		this.paymentType = paymentType;
	}
	public String getInvoiceNumber() {
		return invoiceNumber;
	}
	public void setInvoiceNumber(String invoiceNumber) {
		this.invoiceNumber = invoiceNumber;
	}
	public Date getInvoiceReceiveDate() {
		return invoiceReceiveDate;
	}
	public void setInvoiceReceiveDate(Date invoiceReceiveDate) {
		this.invoiceReceiveDate = invoiceReceiveDate;
	}
	public Date getInvoiceDate() {
		return invoiceDate;
	}
	public void setInvoiceDate(Date invoiceDate) {
		this.invoiceDate = invoiceDate;
	}
	public Date getPaymentDueDate() {
		return paymentDueDate;
	}
	
	*/
	
	
/*
	public boolean isVipVendor() {
		return vipVendor;
	}
	public void setVipVendor(boolean vipVendor) {
		this.vipVendor = vipVendor;
	}
	public void setPaymentDueDate(Date paymentDueDate) {
		this.paymentDueDate = paymentDueDate;
	}
	public String getCurrency() {
		return currency;
	}
	public void setCurrency(String currency) {
		this.currency = currency;
	}
	public Double getInvoicedAmount() {
		return invoicedAmount;
	}
	public void setInvoicedAmount(Double invoicedAmount) {
		this.invoicedAmount = invoicedAmount;
	}
	public Double getInvoicedAmountUsd() {
		return invoicedAmountUsd;
	}
	public void setInvoicedAmountUsd(Double invoicedAmountUsd) {
		this.invoicedAmountUsd = invoicedAmountUsd;
	}
	public Double getTotalPaidAmount() {
		return totalPaidAmount;
	}
	public void setTotalPaidAmount(Double totalPaidAmount) {
		this.totalPaidAmount = totalPaidAmount;
	}
	public Double getTotalPaymentAmount() {
		return totalPaymentAmount;
	}
	public void setTotalPaymentAmount(Double totalPaymentAmount) {
		this.totalPaymentAmount = totalPaymentAmount;
	}
	public Double getTotalCreditNoteOffsetAmount() {
		return totalCreditNoteOffsetAmount;
	}
	public void setTotalCreditNoteOffsetAmount(Double totalCreditNoteOffsetAmount) {
		this.totalCreditNoteOffsetAmount = totalCreditNoteOffsetAmount;
	}
	public Double getTotalWithholdAmount() {
		return totalWithholdAmount;
	}
	public void setTotalWithholdAmount(Double totalWithholdAmount) {
		this.totalWithholdAmount = totalWithholdAmount;
	}
	public Double getTotalChargedTaxAmount() {
		return totalChargedTaxAmount;
	}
	public void setTotalChargedTaxAmount(Double totalChargedTaxAmount) {
		this.totalChargedTaxAmount = totalChargedTaxAmount;
	}
	public Double getTotalCalculatedTaxAmount() {
		return totalCalculatedTaxAmount;
	}
	public void setTotalCalculatedTaxAmount(Double totalCalculatedTaxAmount) {
		this.totalCalculatedTaxAmount = totalCalculatedTaxAmount;
	}
	public String getPaymentFlag() {
		return paymentFlag;
	}
	public void setPaymentFlag(String paymentFlag) {
		this.paymentFlag = paymentFlag;
	}
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	public boolean isOverDue() {
		return overDue;
	}
	public void setOverDue(boolean overDue) {
		this.overDue = overDue;
	}
	public Integer getCrFiltered() {
		return crFiltered;
	}
	public void setCrFiltered(Integer crFiltered) {
		this.crFiltered = crFiltered;
	}
	public String getCreatorRegion() {
		return creatorRegion;
	}
	public void setCreatorRegion(String creatorRegion) {
		this.creatorRegion = creatorRegion;
	}
	*/
}
