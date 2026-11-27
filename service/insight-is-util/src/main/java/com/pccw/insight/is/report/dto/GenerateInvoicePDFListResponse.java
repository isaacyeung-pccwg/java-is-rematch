package com.pccw.insight.is.report.dto;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class GenerateInvoicePDFListResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 2392418020883085466L;

	
	@JsonProperty("generate_pdf_invoice_list")
	private List<GenerateInvoicePDFResponse> generatePDFList;
	
	public List<GenerateInvoicePDFResponse> getGeneratePDFList() {
		return generatePDFList;
	}

	public void setGeneratePDFList(List<GenerateInvoicePDFResponse> generatePDFList) {
		this.generatePDFList = generatePDFList;
	}

}
