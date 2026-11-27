package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

public class TblISInvoiceDTO implements Serializable{
    /**
	 * 
	 */
	private static final long serialVersionUID = -7300147188624233910L;

	private Integer id;

    private Integer signedco;

    private String vendorcode;

    private String invoicenum;

    private String normalizedinvoicenum;

    private Date receivedate;

    private Date invoicedate;

    private Date duedate;

    private String paymentterm;

    private String currency;

    private BigDecimal invoiceamount;

    private String invoicestatus;

    private Integer invcurrentstep;

    private Integer nextpaymentseq;

    private String createuser;

    private Date createdate;

    private String lastupduser;

    private Date lastupddate;

    private String paytocode;

    private String paymentcode;

    private String chargecompname;

    private String nettingflag;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getSignedco() {
        return signedco;
    }

    public void setSignedco(Integer signedco) {
        this.signedco = signedco;
    }

    public String getVendorcode() {
        return vendorcode;
    }

    public void setVendorcode(String vendorcode) {
        this.vendorcode = vendorcode == null ? null : vendorcode.trim();
    }

    public String getInvoicenum() {
        return invoicenum;
    }

    public void setInvoicenum(String invoicenum) {
        this.invoicenum = invoicenum == null ? null : invoicenum.trim();
    }

    public String getNormalizedinvoicenum() {
        return normalizedinvoicenum;
    }

    public void setNormalizedinvoicenum(String normalizedinvoicenum) {
        this.normalizedinvoicenum = normalizedinvoicenum == null ? null : normalizedinvoicenum.trim();
    }

    public Date getReceivedate() {
        return receivedate;
    }

    public void setReceivedate(Date receivedate) {
        this.receivedate = receivedate;
    }

    public Date getInvoicedate() {
        return invoicedate;
    }

    public void setInvoicedate(Date invoicedate) {
        this.invoicedate = invoicedate;
    }

    public Date getDuedate() {
        return duedate;
    }

    public void setDuedate(Date duedate) {
        this.duedate = duedate;
    }

    public String getPaymentterm() {
        return paymentterm;
    }

    public void setPaymentterm(String paymentterm) {
        this.paymentterm = paymentterm == null ? null : paymentterm.trim();
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency == null ? null : currency.trim();
    }

    public BigDecimal getInvoiceamount() {
        return invoiceamount;
    }

    public void setInvoiceamount(BigDecimal invoiceamount) {
        this.invoiceamount = invoiceamount;
    }

    public String getInvoicestatus() {
        return invoicestatus;
    }

    public void setInvoicestatus(String invoicestatus) {
        this.invoicestatus = invoicestatus == null ? null : invoicestatus.trim();
    }

    public Integer getInvcurrentstep() {
        return invcurrentstep;
    }

    public void setInvcurrentstep(Integer invcurrentstep) {
        this.invcurrentstep = invcurrentstep;
    }

    public Integer getNextpaymentseq() {
        return nextpaymentseq;
    }

    public void setNextpaymentseq(Integer nextpaymentseq) {
        this.nextpaymentseq = nextpaymentseq;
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

    public String getPaytocode() {
        return paytocode;
    }

    public void setPaytocode(String paytocode) {
        this.paytocode = paytocode == null ? null : paytocode.trim();
    }

    public String getPaymentcode() {
        return paymentcode;
    }

    public void setPaymentcode(String paymentcode) {
        this.paymentcode = paymentcode == null ? null : paymentcode.trim();
    }

    public String getChargecompname() {
        return chargecompname;
    }

    public void setChargecompname(String chargecompname) {
        this.chargecompname = chargecompname == null ? null : chargecompname.trim();
    }

    public String getNettingflag() {
        return nettingflag;
    }

    public void setNettingflag(String nettingflag) {
        this.nettingflag = nettingflag == null ? null : nettingflag.trim();
    }
}