package com.pccw.insight.is.dto;

import java.io.Serializable;


public class InsertPCActFlowDTO implements Serializable{
		
	/**
	 * 
	 */
	private static final long serialVersionUID = -1939541464115999344L;
	
	private int newId;
	private int invoiceId;
	
	public int getNewId() {
		return newId;
	}
	public void setNewId(int newId) {
		this.newId = newId;
	}
	public int getInvoiceId() {
		return invoiceId;
	}
	public void setInvoiceId(int invoiceId) {
		this.invoiceId = invoiceId;
	}
	
	
		
}
