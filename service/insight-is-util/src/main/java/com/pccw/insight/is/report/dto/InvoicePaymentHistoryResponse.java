package com.pccw.insight.is.report.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class InvoicePaymentHistoryResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -5448503863823541015L;

	@JsonProperty("no_1")
	private String no1;
	
	@JsonProperty("currency_1")
	private String currency1;
	
	@JsonProperty("amount_1")
	private Double amount1;
	
	@JsonProperty("no_2")
	private String no2;
	
	@JsonProperty("currency_2")
	private String currency2;
	
	@JsonProperty("amount_2")
	private Double amount2;
	
	@JsonProperty("type")
	private String type;
	
	@JsonProperty("date")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss",timezone = "GMT+8")
	private Date date;
	
	@JsonProperty("reference_no")
	private String referenceNo;
	
	@JsonProperty("bank_reference")
	private String bankReference;
	
	@JsonProperty("no_3")
	private String no3;
	
	@JsonProperty("currency_3")
	private String currency3;
	
	@JsonProperty("amount_3")
	private Double amount3;
	
	@JsonProperty("currency_amount_3")
	private Double currencyAmount3;
	
	public String getNo1() {
		return no1;
	}
	public void setNo1(String no1) {
		this.no1 = no1;
	}
	public String getCurrency1() {
		return currency1;
	}
	public void setCurrency1(String currency1) {
		this.currency1 = currency1;
	}
	public Double getAmount1() {
		return amount1;
	}
	public void setAmount1(Double amount1) {
		this.amount1 = amount1;
	}
	public String getNo2() {
		return no2;
	}
	public void setNo2(String no2) {
		this.no2 = no2;
	}
	public String getCurrency2() {
		return currency2;
	}
	public void setCurrency2(String currency2) {
		this.currency2 = currency2;
	}
	public Double getAmount2() {
		return amount2;
	}
	public void setAmount2(Double amount2) {
		this.amount2 = amount2;
	}
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public Date getDate() {
		return date;
	}
	public void setDate(Date date) {
		this.date = date;
	}
	public String getReferenceNo() {
		return referenceNo;
	}
	public void setReferenceNo(String referenceNo) {
		this.referenceNo = referenceNo;
	}
	public String getBankReference() {
		return bankReference;
	}
	public void setBankReference(String bankReference) {
		this.bankReference = bankReference;
	}
	public String getNo3() {
		return no3;
	}
	public void setNo3(String no3) {
		this.no3 = no3;
	}
	public String getCurrency3() {
		return currency3;
	}
	public void setCurrency3(String currency3) {
		this.currency3 = currency3;
	}
	public Double getAmount3() {
		return amount3;
	}
	public void setAmount3(Double amount3) {
		this.amount3 = amount3;
	}
	public Double getCurrencyAmount3() {
		return currencyAmount3;
	}
	public void setCurrencyAmount3(Double currencyAmount3) {
		this.currencyAmount3 = currencyAmount3;
	}	
}
