package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.Date;

import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class VoucherInfoResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 6985156278813281054L;
	@JsonProperty("processor")
	@NotNull
	private String processor;
	@JsonProperty("process_date")
	@NotNull
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd", timezone = "GMT+8")
	private Date processDate;
	@JsonProperty("reference")
	@NotNull
	private String reference;

	public String getProcessor() {
		return processor;
	}

	public void setProcessor(String processor) {
		this.processor = processor;
	}

	public Date getProcessDate() {
		return processDate;
	}

	public void setProcessDate(Date processDate) {
		this.processDate = processDate;
	}

	public String getReference() {
		return reference;
	}

	public void setReference(String reference) {
		this.reference = reference;
	}

}
