package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonProperty;

public class MatchedCostItemsPrepareHandshakeResponse implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1809565183007276818L;

	@JsonProperty("amount")
	private BigDecimal amount;
	
	@JsonProperty("voucher_line")
	private String voucherLine;
	
	@JsonProperty("cost_item_id")
	private String costItemId;
	
	@JsonProperty("original_invoice_id")
	private Integer originalInvoiceId;
	
	@JsonProperty("original_invoice_line_id")
	private Integer originalInvoiceLineId;
	
	@JsonProperty("gl_code")
	private String glCode;

	
	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public String getVoucherLine() {
		return voucherLine;
	}

	public void setVoucherLine(String voucherLine) {
		this.voucherLine = voucherLine;
	}

	public String getCostItemId() {
		return costItemId;
	}

	public void setCostItemId(String costItemId) {
		this.costItemId = costItemId;
	}

	public Integer getOriginalInvoiceId() {
		return originalInvoiceId;
	}

	public void setOriginalInvoiceId(Integer originalInvoiceId) {
		this.originalInvoiceId = originalInvoiceId;
	}

	public Integer getOriginalInvoiceLineId() {
		return originalInvoiceLineId;
	}

	public void setOriginalInvoiceLineId(Integer originalInvoiceLineId) {
		this.originalInvoiceLineId = originalInvoiceLineId;
	}

	public String getGlCode() {
		return glCode;
	}

	public void setGlCode(String glCode) {
		this.glCode = glCode;
	}
		
}
