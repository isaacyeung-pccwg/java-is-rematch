package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.util.Date;

public class VerifierCheckListDTO implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 2705169159923022901L;

	private String description;
	private Integer id;

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

}
