package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;

public class TblPCReqHeaderDTO implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = -1353526402450388268L;

	private int id;	
	private int signedCo;
	private String vendorType;
	private String vendorCode;
	private String description;
	private String currency;
	private BigDecimal exRateUSD;
	private int currentStep;
	private String createUser;
	private Timestamp createDate;
	private String lastUpdUser;
	private Timestamp lastUpdDate;
	private int urgentFlag;
	private int pOFlag;
	
	private String createSource;
	private int afterTheFactFlag;
	private int sourceID;
	
	private Integer projectid;
	
	
    private String justification;
	
    private String costtype;

    private String ponum;

    private Integer polinenum;

    private String lisponum;

    private Timestamp podate;

    private String vendorname;

    private String reqstatus;

    private Timestamp requestdate;

    private BigDecimal totalamt;

    private BigDecimal totalamtUsd;

    private String poloc;

    private String shiptoloc;

    private String shiptolocAdd1;

    private String shiptolocAdd2;

    private String shiptolocAdd3;

    private String shiptolocAdd4;

    private String shiptolocAdd5;

    private String shiptolocName;

    private String shiptolocCity;

    private String shiptolocState;

    private String shiptolocZip;

    private String termscode;

    private Short supportedgsp;

    private String gspstaffname;

    private Integer budgetid;

    private BigDecimal capexUsd;

    private BigDecimal opexUsd;

    private String gspstaff;

    private String gspflag;
    
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public int getSignedCo() {
		return signedCo;
	}
	public void setSignedCo(int signedCo) {
		this.signedCo = signedCo;
	}
	public String getVendorType() {
		return vendorType;
	}
	public void setVendorType(String vendorType) {
		this.vendorType = vendorType;
	}
	public String getVendorCode() {
		return vendorCode;
	}
	public void setVendorCode(String vendorCode) {
		this.vendorCode = vendorCode;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getCurrency() {
		return currency;
	}
	public void setCurrency(String currency) {
		this.currency = currency;
	}
	public BigDecimal getExRateUSD() {
		return exRateUSD;
	}
	public void setExRateUSD(BigDecimal exRateUSD) {
		this.exRateUSD = exRateUSD;
	}
	public int getCurrentStep() {
		return currentStep;
	}
	public void setCurrentStep(int currentStep) {
		this.currentStep = currentStep;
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
	public int getUrgentFlag() {
		return urgentFlag;
	}
	public void setUrgentFlag(int urgentFlag) {
		this.urgentFlag = urgentFlag;
	}
	public int getpOFlag() {
		return pOFlag;
	}
	public void setpOFlag(int pOFlag) {
		this.pOFlag = pOFlag;
	}
	public String getCreateSource() {
		return createSource;
	}
	public void setCreateSource(String createSource) {
		this.createSource = createSource;
	}
	public int getAfterTheFactFlag() {
		return afterTheFactFlag;
	}
	public void setAfterTheFactFlag(int afterTheFactFlag) {
		this.afterTheFactFlag = afterTheFactFlag;
	}
	public int getSourceID() {
		return sourceID;
	}
	public void setSourceID(int sourceID) {
		this.sourceID = sourceID;
	}
	public Integer getProjectid() {
		return projectid;
	}
	public void setProjectid(Integer projectid) {
		this.projectid = projectid;
	}
	public String getJustification() {
		return justification;
	}
	public void setJustification(String justification) {
		this.justification = justification;
	}
	public String getCosttype() {
		return costtype;
	}
	public void setCosttype(String costtype) {
		this.costtype = costtype;
	}
	public String getPonum() {
		return ponum;
	}
	public void setPonum(String ponum) {
		this.ponum = ponum;
	}
	public Integer getPolinenum() {
		return polinenum;
	}
	public void setPolinenum(Integer polinenum) {
		this.polinenum = polinenum;
	}
	public String getLisponum() {
		return lisponum;
	}
	public void setLisponum(String lisponum) {
		this.lisponum = lisponum;
	}
	public Timestamp getPodate() {
		return podate;
	}
	public void setPodate(Timestamp podate) {
		this.podate = podate;
	}
	public String getVendorname() {
		return vendorname;
	}
	public void setVendorname(String vendorname) {
		this.vendorname = vendorname;
	}
	public String getReqstatus() {
		return reqstatus;
	}
	public void setReqstatus(String reqstatus) {
		this.reqstatus = reqstatus;
	}
	public Timestamp getRequestdate() {
		return requestdate;
	}
	public void setRequestdate(Timestamp requestdate) {
		this.requestdate = requestdate;
	}
	public BigDecimal getTotalamt() {
		return totalamt;
	}
	public void setTotalamt(BigDecimal totalamt) {
		this.totalamt = totalamt;
	}
	public BigDecimal getTotalamtUsd() {
		return totalamtUsd;
	}
	public void setTotalamtUsd(BigDecimal totalamtUsd) {
		this.totalamtUsd = totalamtUsd;
	}
	public String getPoloc() {
		return poloc;
	}
	public void setPoloc(String poloc) {
		this.poloc = poloc;
	}
	public String getShiptoloc() {
		return shiptoloc;
	}
	public void setShiptoloc(String shiptoloc) {
		this.shiptoloc = shiptoloc;
	}
	public String getShiptolocAdd1() {
		return shiptolocAdd1;
	}
	public void setShiptolocAdd1(String shiptolocAdd1) {
		this.shiptolocAdd1 = shiptolocAdd1;
	}
	public String getShiptolocAdd2() {
		return shiptolocAdd2;
	}
	public void setShiptolocAdd2(String shiptolocAdd2) {
		this.shiptolocAdd2 = shiptolocAdd2;
	}
	public String getShiptolocAdd3() {
		return shiptolocAdd3;
	}
	public void setShiptolocAdd3(String shiptolocAdd3) {
		this.shiptolocAdd3 = shiptolocAdd3;
	}
	public String getShiptolocAdd4() {
		return shiptolocAdd4;
	}
	public void setShiptolocAdd4(String shiptolocAdd4) {
		this.shiptolocAdd4 = shiptolocAdd4;
	}
	public String getShiptolocAdd5() {
		return shiptolocAdd5;
	}
	public void setShiptolocAdd5(String shiptolocAdd5) {
		this.shiptolocAdd5 = shiptolocAdd5;
	}
	public String getShiptolocName() {
		return shiptolocName;
	}
	public void setShiptolocName(String shiptolocName) {
		this.shiptolocName = shiptolocName;
	}
	public String getShiptolocCity() {
		return shiptolocCity;
	}
	public void setShiptolocCity(String shiptolocCity) {
		this.shiptolocCity = shiptolocCity;
	}
	public String getShiptolocState() {
		return shiptolocState;
	}
	public void setShiptolocState(String shiptolocState) {
		this.shiptolocState = shiptolocState;
	}
	public String getShiptolocZip() {
		return shiptolocZip;
	}
	public void setShiptolocZip(String shiptolocZip) {
		this.shiptolocZip = shiptolocZip;
	}
	public String getTermscode() {
		return termscode;
	}
	public void setTermscode(String termscode) {
		this.termscode = termscode;
	}
	public Short getSupportedgsp() {
		return supportedgsp;
	}
	public void setSupportedgsp(Short supportedgsp) {
		this.supportedgsp = supportedgsp;
	}
	public String getGspstaffname() {
		return gspstaffname;
	}
	public void setGspstaffname(String gspstaffname) {
		this.gspstaffname = gspstaffname;
	}
	public Integer getBudgetid() {
		return budgetid;
	}
	public void setBudgetid(Integer budgetid) {
		this.budgetid = budgetid;
	}
	public BigDecimal getCapexUsd() {
		return capexUsd;
	}
	public void setCapexUsd(BigDecimal capexUsd) {
		this.capexUsd = capexUsd;
	}
	public BigDecimal getOpexUsd() {
		return opexUsd;
	}
	public void setOpexUsd(BigDecimal opexUsd) {
		this.opexUsd = opexUsd;
	}
	public String getGspstaff() {
		return gspstaff;
	}
	public void setGspstaff(String gspstaff) {
		this.gspstaff = gspstaff;
	}
	public String getGspflag() {
		return gspflag;
	}
	public void setGspflag(String gspflag) {
		this.gspflag = gspflag;
	}
}
