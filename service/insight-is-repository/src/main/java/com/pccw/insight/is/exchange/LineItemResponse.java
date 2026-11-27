package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class LineItemResponse implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -609080871558138313L;

	@JsonProperty("invoice_line_item_list")
	private List<InvoiceLineItemResponse> invoiceLineItemList;
	
	@JsonProperty("offset")
	private int offset;
	
	@JsonProperty("limit")
	private int limit;
	
	@JsonProperty("count")
	private int count;
	
	@JsonProperty("total_count")
	private int totalCount;

	public List<InvoiceLineItemResponse> getInvoiceLineItemList() {
		return invoiceLineItemList;
	}

	public void setInvoiceLineItemList(List<InvoiceLineItemResponse> invoiceLineItemList) {
		this.invoiceLineItemList = invoiceLineItemList;
	}

	public int getOffset() {
		return offset;
	}

	public void setOffset(int offset) {
		this.offset = offset;
	}

	public int getLimit() {
		return limit;
	}

	public void setLimit(int limit) {
		this.limit = limit;
	}

	public int getCount() {
		return count;
	}

	public void setCount(int count) {
		this.count = count;
	}

	public int getTotalCount() {
		return totalCount;
	}

	public void setTotalCount(int totalCount) {
		this.totalCount = totalCount;
	}
	
}
