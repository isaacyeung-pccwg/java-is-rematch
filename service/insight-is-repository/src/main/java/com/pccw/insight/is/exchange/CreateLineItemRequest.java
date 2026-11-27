package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.List;

import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonProperty;

public class CreateLineItemRequest implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 704790333441611599L;

	@JsonProperty("invoice_id")
	@NotNull
	private Integer invoiceId;

	@JsonProperty("line_item_list")
	@NotNull
	private List<LineItemListRequest> lineItemList;

	/**
	 * @return the invoiceId
	 */
	public Integer getInvoiceId() {
		return invoiceId;
	}

	/**
	 * @param invoiceId
	 *            the invoiceId to set
	 */
	public void setInvoiceId(Integer invoiceId) {
		this.invoiceId = invoiceId;
	}

	/**
	 * @return the lineItemList
	 */
	public List<LineItemListRequest> getLineItemList() {
		return lineItemList;
	}

	/**
	 * @param lineItemList
	 *            the lineItemList to set
	 */
	public void setLineItemList(List<LineItemListRequest> lineItemList) {
		this.lineItemList = lineItemList;
	}

}
