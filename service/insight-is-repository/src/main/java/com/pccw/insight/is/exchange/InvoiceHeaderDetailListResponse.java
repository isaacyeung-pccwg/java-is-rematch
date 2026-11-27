package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class InvoiceHeaderDetailListResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -8454742990043509732L;
	@JsonProperty("invoice_header_detail_list")
	private List<InvoiceHeaderDetailResponse> invoiceHeaderList;

	/**
	 * @return the invoiceHeaderList
	 */
	public List<InvoiceHeaderDetailResponse> getInvoiceHeaderList() {
		return invoiceHeaderList;
	}

	/**
	 * @param invoiceHeaderList
	 *            the invoiceHeaderList to set
	 */
	public void setInvoiceHeaderList(List<InvoiceHeaderDetailResponse> invoiceHeaderList) {
		this.invoiceHeaderList = invoiceHeaderList;
	}

}
