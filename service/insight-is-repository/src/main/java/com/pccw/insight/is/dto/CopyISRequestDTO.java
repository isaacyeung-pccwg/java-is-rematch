package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.util.Date;
public class CopyISRequestDTO implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -4699163414929507041L;
	

	private int invoiceId;
	private Date periodFrom;
	private Date periodTo;	
	private String userName;
	
	
	
	public int getInvoiceId() {
		return invoiceId;
	}
	public void setInvoiceId(int invoiceId) {
		this.invoiceId = invoiceId;
	}
	public Date getPeriodFrom() {
		return periodFrom;
	}
	public void setPeriodFrom(Date periodFrom) {
		this.periodFrom = periodFrom;
	}
	public Date getPeriodTo() {
		return periodTo;
	}
	public void setPeriodTo(Date periodTo) {
		this.periodTo = periodTo;
	}
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}	
}
