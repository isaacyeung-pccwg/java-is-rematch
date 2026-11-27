package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

public class TblRefVATCodeDTO  implements Serializable{
    /**
	 * 
	 */
	private static final long serialVersionUID = 4619716830903035099L;

	private Integer id;

    private String taxcode;

    private String englishname;

    private String frenchname;

    private String comment;

    private String category;

    private Date effectivefrom;

    private Date effectiveto;

    private BigDecimal rate;

    private BigDecimal reverserate;

    private BigDecimal nondeductrate;

    private String taxaccount;

    private String reversetaxaccount;

    private String nondeductaccount;

    private String chargetype;

    private String vatcorrection;

    private Integer signedco;

    private String aliastaxcode;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTaxcode() {
        return taxcode;
    }

    public void setTaxcode(String taxcode) {
        this.taxcode = taxcode == null ? null : taxcode.trim();
    }

    public String getEnglishname() {
        return englishname;
    }

    public void setEnglishname(String englishname) {
        this.englishname = englishname == null ? null : englishname.trim();
    }

    public String getFrenchname() {
        return frenchname;
    }

    public void setFrenchname(String frenchname) {
        this.frenchname = frenchname == null ? null : frenchname.trim();
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment == null ? null : comment.trim();
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category == null ? null : category.trim();
    }

    public Date getEffectivefrom() {
        return effectivefrom;
    }

    public void setEffectivefrom(Date effectivefrom) {
        this.effectivefrom = effectivefrom;
    }

    public Date getEffectiveto() {
        return effectiveto;
    }

    public void setEffectiveto(Date effectiveto) {
        this.effectiveto = effectiveto;
    }

    public BigDecimal getRate() {
        return rate;
    }

    public void setRate(BigDecimal rate) {
        this.rate = rate;
    }

    public BigDecimal getReverserate() {
        return reverserate;
    }

    public void setReverserate(BigDecimal reverserate) {
        this.reverserate = reverserate;
    }

    public BigDecimal getNondeductrate() {
        return nondeductrate;
    }

    public void setNondeductrate(BigDecimal nondeductrate) {
        this.nondeductrate = nondeductrate;
    }

    public String getTaxaccount() {
        return taxaccount;
    }

    public void setTaxaccount(String taxaccount) {
        this.taxaccount = taxaccount == null ? null : taxaccount.trim();
    }

    public String getReversetaxaccount() {
        return reversetaxaccount;
    }

    public void setReversetaxaccount(String reversetaxaccount) {
        this.reversetaxaccount = reversetaxaccount == null ? null : reversetaxaccount.trim();
    }

    public String getNondeductaccount() {
        return nondeductaccount;
    }

    public void setNondeductaccount(String nondeductaccount) {
        this.nondeductaccount = nondeductaccount == null ? null : nondeductaccount.trim();
    }

    public String getChargetype() {
        return chargetype;
    }

    public void setChargetype(String chargetype) {
        this.chargetype = chargetype == null ? null : chargetype.trim();
    }

    public String getVatcorrection() {
        return vatcorrection;
    }

    public void setVatcorrection(String vatcorrection) {
        this.vatcorrection = vatcorrection == null ? null : vatcorrection.trim();
    }

    public Integer getSignedco() {
        return signedco;
    }

    public void setSignedco(Integer signedco) {
        this.signedco = signedco;
    }

    public String getAliastaxcode() {
        return aliastaxcode;
    }

    public void setAliastaxcode(String aliastaxcode) {
        this.aliastaxcode = aliastaxcode == null ? null : aliastaxcode.trim();
    }
}