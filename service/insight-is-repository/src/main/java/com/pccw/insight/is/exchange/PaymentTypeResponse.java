package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class PaymentTypeResponse implements Serializable {

	
	/**
	 * 
	 */
	private static final long serialVersionUID = 7945352353606376417L;

	@JsonProperty("desc")
	private String desc;
	
	@JsonProperty("code")
	private String code;

	public String getDesc() {
		return desc;
	}

	public void setDesc(String desc) {
		this.desc = desc;
	}

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

}
