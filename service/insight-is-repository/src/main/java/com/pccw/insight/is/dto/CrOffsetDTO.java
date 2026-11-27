package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.util.Date;

public class CrOffsetDTO implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -2239386850670834760L;
	private Integer debtorID;
	private Integer receiptID;
	private Integer id;
	private Double offSetAmt;
	private Integer invoicePaymentID;

	public Integer getDebtorID() {
		return debtorID;
	}

	public void setDebtorID(Integer debtorID) {
		this.debtorID = debtorID;
	}

	public Integer getReceiptID() {
		return receiptID;
	}

	public void setReceiptID(Integer receiptID) {
		this.receiptID = receiptID;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Double getOffSetAmt() {
		return offSetAmt;
	}

	public void setOffSetAmt(Double offSetAmt) {
		this.offSetAmt = offSetAmt;
	}

	public Integer getInvoicePaymentID() {
		return invoicePaymentID;
	}

	public void setInvoicePaymentID(Integer invoicePaymentID) {
		this.invoicePaymentID = invoicePaymentID;
	}

}
