package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class ChecklistDetailsResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -4843709001108959257L;

	@JsonProperty(value = "id")

	private Integer id;

	@JsonProperty(value = "description")
	private String description;
	@JsonProperty(value = "option")
	private String option;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getOption() {
		return option;
	}

	public void setOption(String option) {
		this.option = option;
	}

}
