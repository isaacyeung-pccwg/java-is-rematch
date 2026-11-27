package com.pccw.insight.is.dto;

import java.math.BigDecimal;
import java.util.Date;

public class TblISMatchCIDTO {
    private Integer id;

    private Integer invlineid;

    private Integer costitemid;

    private BigDecimal quantity;

    private BigDecimal amount;

    private String glcode;

    private Integer voucherid;

    private Integer voucherline;

    private Integer originalinvoiceid;

    private Integer originalinvlineid;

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

    public Integer getInvlineid() {
        return invlineid;
    }

    public void setInvlineid(Integer invlineid) {
        this.invlineid = invlineid;
    }

    public Integer getCostitemid() {
        return costitemid;
    }

    public void setCostitemid(Integer costitemid) {
        this.costitemid = costitemid;
    }

    public BigDecimal getQuantity() {
        return quantity;
    }

    public void setQuantity(BigDecimal quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getGlcode() {
        return glcode;
    }

    public void setGlcode(String glcode) {
        this.glcode = glcode == null ? null : glcode.trim();
    }

    public Integer getVoucherid() {
        return voucherid;
    }

    public void setVoucherid(Integer voucherid) {
        this.voucherid = voucherid;
    }

    public Integer getVoucherline() {
        return voucherline;
    }

    public void setVoucherline(Integer voucherline) {
        this.voucherline = voucherline;
    }

    public Integer getOriginalinvoiceid() {
        return originalinvoiceid;
    }

    public void setOriginalinvoiceid(Integer originalinvoiceid) {
        this.originalinvoiceid = originalinvoiceid;
    }

    public Integer getOriginalinvlineid() {
        return originalinvlineid;
    }

    public void setOriginalinvlineid(Integer originalinvlineid) {
        this.originalinvlineid = originalinvlineid;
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