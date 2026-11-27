package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.math.BigDecimal;

import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonProperty;

public class idRequest implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 8754433153241775590L;
	
	@JsonProperty("id")
	@NotNull
	private Integer id;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}
}

