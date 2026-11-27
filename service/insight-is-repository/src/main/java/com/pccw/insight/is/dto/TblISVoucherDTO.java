package com.pccw.insight.is.dto;

import java.math.BigDecimal;
import java.util.Date;

public class TblISVoucherDTO {
    private Integer id;

    private String paytocode;

    private Integer invoiceid;

    private Integer paymentseq;

    private String paymentcode;

    private String vouchernum;

    private String dmnum;

    private Integer disbursementid;

    private Date applydate;

    private BigDecimal voucheramt;

    private BigDecimal dmamt;

    private Date voucherpostdate;

    private Date dmpostdate;

    private String notes;

    private String dmstatus;

    private String createuser;

    private Date createdate;

    private String lastupduser;

    private Date lastupddate;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getPaytocode() {
        return paytocode;
    }

    public void setPaytocode(String paytocode) {
        this.paytocode = paytocode == null ? null : paytocode.trim();
    }

    public Integer getInvoiceid() {
        return invoiceid;
    }

    public void setInvoiceid(Integer invoiceid) {
        this.invoiceid = invoiceid;
    }

    public Integer getPaymentseq() {
        return paymentseq;
    }

    public void setPaymentseq(Integer paymentseq) {
        this.paymentseq = paymentseq;
    }

    public String getPaymentcode() {
        return paymentcode;
    }

    public void setPaymentcode(String paymentcode) {
        this.paymentcode = paymentcode == null ? null : paymentcode.trim();
    }

    public String getVouchernum() {
        return vouchernum;
    }

    public void setVouchernum(String vouchernum) {
        this.vouchernum = vouchernum == null ? null : vouchernum.trim();
    }

    public String getDmnum() {
        return dmnum;
    }

    public void setDmnum(String dmnum) {
        this.dmnum = dmnum == null ? null : dmnum.trim();
    }

    public Integer getDisbursementid() {
        return disbursementid;
    }

    public void setDisbursementid(Integer disbursementid) {
        this.disbursementid = disbursementid;
    }

    public Date getApplydate() {
        return applydate;
    }

    public void setApplydate(Date applydate) {
        this.applydate = applydate;
    }

    public BigDecimal getVoucheramt() {
        return voucheramt;
    }

    public void setVoucheramt(BigDecimal voucheramt) {
        this.voucheramt = voucheramt;
    }

    public BigDecimal getDmamt() {
        return dmamt;
    }

    public void setDmamt(BigDecimal dmamt) {
        this.dmamt = dmamt;
    }

    public Date getVoucherpostdate() {
        return voucherpostdate;
    }

    public void setVoucherpostdate(Date voucherpostdate) {
        this.voucherpostdate = voucherpostdate;
    }

    public Date getDmpostdate() {
        return dmpostdate;
    }

    public void setDmpostdate(Date dmpostdate) {
        this.dmpostdate = dmpostdate;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes == null ? null : notes.trim();
    }

    public String getDmstatus() {
        return dmstatus;
    }

    public void setDmstatus(String dmstatus) {
        this.dmstatus = dmstatus == null ? null : dmstatus.trim();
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
}