package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ISVoucherListRequest implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 7274242595961125988L;
	
	@JsonProperty("invoice_id")
	private Integer invoiceId;

	@JsonProperty("voucher_list")
	private List<ISVoucherRequest> voucherList;

	public List<ISVoucherRequest> getVoucherList() {
		return voucherList;
	}

	public void setVoucherList(List<ISVoucherRequest> voucherList) {
		this.voucherList = voucherList;
	}

	public Integer getInvoiceId() {
		return invoiceId;
	}

	public void setInvoiceId(Integer invoiceId) {
		this.invoiceId = invoiceId;
	}
    	
}
