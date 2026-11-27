package com.pccw.insight.is.dto;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ImportLineItemsRequestDTO implements Serializable{

	
	/**
	 * 
	 */
	private static final long serialVersionUID = -7134535210798317641L;
	
	private int invoiceId;
	private ImportLineItemContentDTO importLineItemsContent;
	private String username;
	
	public int getInvoiceId() {
		return invoiceId;
	}
	public void setInvoiceId(int invoiceId) {
		this.invoiceId = invoiceId;
	}
	
	public ImportLineItemContentDTO getImportLineItemsContent() {
		return importLineItemsContent;
	}
	public void setImportLineItemsContent(ImportLineItemContentDTO importLineItemsContent) {
		this.importLineItemsContent = importLineItemsContent;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
		
}
