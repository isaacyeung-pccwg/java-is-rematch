package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.util.Date;

public class CrStatusDTO implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 5850045389466318592L;
	private String formStatus;
	private Integer count;

	public String getFormStatus() {
		return formStatus;
	}

	public void setFormStatus(String formStatus) {
		this.formStatus = formStatus;
	}

	public Integer getCount() {
		return count;
	}

	public void setCount(Integer count) {
		this.count = count;
	}

}
