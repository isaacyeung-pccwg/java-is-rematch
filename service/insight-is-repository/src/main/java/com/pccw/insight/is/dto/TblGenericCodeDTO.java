package com.pccw.insight.is.dto;

import java.io.Serializable;

public class TblGenericCodeDTO implements Serializable {

	private static final long serialVersionUID = 4594497655357131239L;

	private String codeCat;
	private Integer sequence;

	public String getCodeCat() {
		return codeCat;
	}

	public void setCodeCat(String codeCat) {
		this.codeCat = codeCat;
	}

	public Integer getSequence() {
		return sequence;
	}

	public void setSequence(Integer sequence) {
		this.sequence = sequence;
	}

}
