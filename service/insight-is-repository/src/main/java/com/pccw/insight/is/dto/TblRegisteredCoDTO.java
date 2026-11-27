package com.pccw.insight.is.dto;

import java.io.Serializable;

public class TblRegisteredCoDTO implements Serializable{
    /**
	 * 
	 */
	private static final long serialVersionUID = 6128804064716280795L;

	private Integer id;

    private String coname;

    private String address;

    private String tel;

    private String fax;

    private String type;

    private String typedescription;

    private String logo;

    private Integer active;

    private Integer activebr;

    private Integer activePurchase;

    private Integer activepay;

    private String taxtype;

    private String taxcurrency;

    private Integer transit;

    private String branch;

    private String filter;

    private Integer requirehandshake;

    private String vatnumber;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getConame() {
        return coname;
    }

    public void setConame(String coname) {
        this.coname = coname == null ? null : coname.trim();
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address == null ? null : address.trim();
    }

    public String getTel() {
        return tel;
    }

    public void setTel(String tel) {
        this.tel = tel == null ? null : tel.trim();
    }

    public String getFax() {
        return fax;
    }

    public void setFax(String fax) {
        this.fax = fax == null ? null : fax.trim();
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type == null ? null : type.trim();
    }

    public String getTypedescription() {
        return typedescription;
    }

    public void setTypedescription(String typedescription) {
        this.typedescription = typedescription == null ? null : typedescription.trim();
    }

    public String getLogo() {
        return logo;
    }

    public void setLogo(String logo) {
        this.logo = logo == null ? null : logo.trim();
    }

    public Integer getActive() {
        return active;
    }

    public void setActive(Integer active) {
        this.active = active;
    }

    public Integer getActivebr() {
        return activebr;
    }

    public void setActivebr(Integer activebr) {
        this.activebr = activebr;
    }

    public Integer getActivePurchase() {
        return activePurchase;
    }

    public void setActivePurchase(Integer activePurchase) {
        this.activePurchase = activePurchase;
    }

    public Integer getActivepay() {
        return activepay;
    }

    public void setActivepay(Integer activepay) {
        this.activepay = activepay;
    }

    public String getTaxtype() {
        return taxtype;
    }

    public void setTaxtype(String taxtype) {
        this.taxtype = taxtype == null ? null : taxtype.trim();
    }

    public String getTaxcurrency() {
        return taxcurrency;
    }

    public void setTaxcurrency(String taxcurrency) {
        this.taxcurrency = taxcurrency == null ? null : taxcurrency.trim();
    }

    public Integer getTransit() {
        return transit;
    }

    public void setTransit(Integer transit) {
        this.transit = transit;
    }

    public String getBranch() {
        return branch;
    }

    public void setBranch(String branch) {
        this.branch = branch == null ? null : branch.trim();
    }

    public String getFilter() {
        return filter;
    }

    public void setFilter(String filter) {
        this.filter = filter == null ? null : filter.trim();
    }

    public Integer getRequirehandshake() {
        return requirehandshake;
    }

    public void setRequirehandshake(Integer requirehandshake) {
        this.requirehandshake = requirehandshake;
    }

    public String getVatnumber() {
        return vatnumber;
    }

    public void setVatnumber(String vatnumber) {
        this.vatnumber = vatnumber == null ? null : vatnumber.trim();
    }
}