package com.pccw.insight.is.dto;

import java.math.BigDecimal;
import java.util.Date;

public class TblExchangeDTO {
    private Integer id;

    private String currencyfrom;

    private String currencyto;

    private Date period;

    private BigDecimal rate;

    private String lastupdatedby;

    private Date lastmodifiedon;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getCurrencyfrom() {
        return currencyfrom;
    }

    public void setCurrencyfrom(String currencyfrom) {
        this.currencyfrom = currencyfrom == null ? null : currencyfrom.trim();
    }

    public String getCurrencyto() {
        return currencyto;
    }

    public void setCurrencyto(String currencyto) {
        this.currencyto = currencyto == null ? null : currencyto.trim();
    }

    public Date getPeriod() {
        return period;
    }

    public void setPeriod(Date period) {
        this.period = period;
    }

    public BigDecimal getRate() {
        return rate;
    }

    public void setRate(BigDecimal rate) {
        this.rate = rate;
    }

    public String getLastupdatedby() {
        return lastupdatedby;
    }

    public void setLastupdatedby(String lastupdatedby) {
        this.lastupdatedby = lastupdatedby == null ? null : lastupdatedby.trim();
    }

    public Date getLastmodifiedon() {
        return lastmodifiedon;
    }

    public void setLastmodifiedon(Date lastmodifiedon) {
        this.lastmodifiedon = lastmodifiedon;
    }
}