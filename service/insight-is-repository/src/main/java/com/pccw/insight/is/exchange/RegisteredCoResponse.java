package com.pccw.insight.is.exchange;

import java.io.Serializable;

public class RegisteredCoResponse implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = -3475695270252742462L;
	
	private int id;
	private String dbName;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getDbName() {
		return dbName;
	}

	public void setDbName(String dbName) {
		this.dbName = dbName;
	}

}
