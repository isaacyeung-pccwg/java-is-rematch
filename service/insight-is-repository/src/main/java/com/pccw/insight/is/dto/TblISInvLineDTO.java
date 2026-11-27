package com.pccw.insight.is.dto;

import java.math.BigDecimal;
import java.util.Date;

public class TblISInvLineDTO {
    private Integer id;

    private Integer invoiceid;

    private Integer invoiceline;

    private String description;

    private Date periodfrom;

    private Date periodto;

    private BigDecimal chargeqty;

    private String vendorref;

    private String ponum;

    private BigDecimal invamount;

    private BigDecimal disputeamount;

    private String linestatus;

    private Integer currentstep;

    private String prrequester;

    private Integer prlineid;

    private String nettingflag;

    private Integer taxflag;

    private String recordtype;

    private String glcode;

    private String createuser;

    private Date createdate;

    private String lastupduser;

    private Date lastupddate;

    private String taxcode;

    private BigDecimal taxamount;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getInvoiceid() {
        return invoiceid;
    }

    public void setInvoiceid(Integer invoiceid) {
        this.invoiceid = invoiceid;
    }

    public Integer getInvoiceline() {
        return invoiceline;
    }

    public void setInvoiceline(Integer invoiceline) {
        this.invoiceline = invoiceline;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description == null ? null : description.trim();
    }

    public Date getPeriodfrom() {
        return periodfrom;
    }

    public void setPeriodfrom(Date periodfrom) {
        this.periodfrom = periodfrom;
    }

    public Date getPeriodto() {
        return periodto;
    }

    public void setPeriodto(Date periodto) {
        this.periodto = periodto;
    }

    public BigDecimal getChargeqty() {
        return chargeqty;
    }

    public void setChargeqty(BigDecimal chargeqty) {
        this.chargeqty = chargeqty;
    }

    public String getVendorref() {
        return vendorref;
    }

    public void setVendorref(String vendorref) {
        this.vendorref = vendorref == null ? null : vendorref.trim();
    }

    public String getPonum() {
        return ponum;
    }

    public void setPonum(String ponum) {
        this.ponum = ponum == null ? null : ponum.trim();
    }

    public BigDecimal getInvamount() {
        return invamount;
    }

    public void setInvamount(BigDecimal invamount) {
        this.invamount = invamount;
    }

    public BigDecimal getDisputeamount() {
        return disputeamount;
    }

    public void setDisputeamount(BigDecimal disputeamount) {
        this.disputeamount = disputeamount;
    }

    public String getLinestatus() {
        return linestatus;
    }

    public void setLinestatus(String linestatus) {
        this.linestatus = linestatus == null ? null : linestatus.trim();
    }

    public Integer getCurrentstep() {
        return currentstep;
    }

    public void setCurrentstep(Integer currentstep) {
        this.currentstep = currentstep;
    }

    public String getPrrequester() {
        return prrequester;
    }

    public void setPrrequester(String prrequester) {
        this.prrequester = prrequester == null ? null : prrequester.trim();
    }

    public Integer getPrlineid() {
        return prlineid;
    }

    public void setPrlineid(Integer prlineid) {
        this.prlineid = prlineid;
    }

    public String getNettingflag() {
        return nettingflag;
    }

    public void setNettingflag(String nettingflag) {
        this.nettingflag = nettingflag == null ? null : nettingflag.trim();
    }

    public Integer getTaxflag() {
        return taxflag;
    }

    public void setTaxflag(Integer taxflag) {
        this.taxflag = taxflag;
    }

    public String getRecordtype() {
        return recordtype;
    }

    public void setRecordtype(String recordtype) {
        this.recordtype = recordtype == null ? null : recordtype.trim();
    }

    public String getGlcode() {
        return glcode;
    }

    public void setGlcode(String glcode) {
        this.glcode = glcode == null ? null : glcode.trim();
    }

    public String getCreateuser() {
        return createuser;
    }

    public void setCreateuser(String createuser) {
        this.createuser = createuser == null ? null : createuser.trim();
    }

    public Date getCreatedate() {
        return createdate;
    }

    public void setCreatedate(Date createdate) {
        this.createdate = createdate;
    }

    public String getLastupduser() {
        return lastupduser;
    }

    public void setLastupduser(String lastupduser) {
        this.lastupduser = lastupduser == null ? null : lastupduser.trim();
    }

    public Date getLastupddate() {
        return lastupddate;
    }

    public void setLastupddate(Date lastupddate) {
        this.lastupddate = lastupddate;
    }

    public String getTaxcode() {
        return taxcode;
    }

    public void setTaxcode(String taxcode) {
        this.taxcode = taxcode == null ? null : taxcode.trim();
    }

    public BigDecimal getTaxamount() {
        return taxamount;
    }

    public void setTaxamount(BigDecimal taxamount) {
        this.taxamount = taxamount;
    }
}