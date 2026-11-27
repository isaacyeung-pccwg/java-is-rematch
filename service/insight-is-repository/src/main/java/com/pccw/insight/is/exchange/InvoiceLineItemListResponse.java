package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class InvoiceLineItemListResponse implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 2681482141969103605L;
	
	@JsonProperty("invoice_line_item_list")
	private List<InvoiceLineItemResponse> invoiceLineItemList;

	public List<InvoiceLineItemResponse> getInvoiceLineItemList() {
		return invoiceLineItemList;
	}

	public void setInvoiceLineItemList(List<InvoiceLineItemResponse> invoiceLineItemList) {
		this.invoiceLineItemList = invoiceLineItemList;
	}

}
