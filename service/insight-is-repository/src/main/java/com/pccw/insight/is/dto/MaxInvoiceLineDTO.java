package com.pccw.insight.is.dto;

import java.io.Serializable;

public class MaxInvoiceLineDTO implements Serializable{
		
	/**
	 * 
	 */
	private static final long serialVersionUID = 2049298366797090116L;
	
	private int maxInvoiceLine;


	public int getMaxInvoiceLine() {
		return maxInvoiceLine;
	}


	public void setMaxInvoiceLine(int maxInvoiceLine) {
		this.maxInvoiceLine = maxInvoiceLine;
	}

	
}
