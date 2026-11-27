package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.Date;

import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.pccw.insight.is.dto.ImportLineItemContentDTO;

public class ImportLineItemsRequest implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 9203110142832807229L;

	@JsonProperty(value = "invoice_id")
	@NotNull
	private int invoiceId = -1;

	@JsonProperty(value = "import_lineitems_content")
	@NotNull
	private ImportLineItemContentDTO importLineItemsContent;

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
}
