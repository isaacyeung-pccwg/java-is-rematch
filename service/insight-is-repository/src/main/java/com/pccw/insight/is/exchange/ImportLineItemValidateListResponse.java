package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ImportLineItemValidateListResponse implements Serializable{

	
	/**
	 * 
	 */
	private static final long serialVersionUID = -1576534068511794049L;
	
	@JsonProperty("validate_list")
	private List<ImportLineItemValidateResponse> validateList;
	
	@JsonProperty("import_database_list")
	private List<ImportLineItemDatabaseValueResponse> importDatabaseList;

	@JsonProperty("has_error")
	private boolean hasError;
	
	public List<ImportLineItemValidateResponse> getValidateList() {
		return validateList;
	}

	public void setValidateList(List<ImportLineItemValidateResponse> validateList) {
		this.validateList = validateList;
	}

	public List<ImportLineItemDatabaseValueResponse> getImportDatabaseList() {
		return importDatabaseList;
	}

	public void setImportDatabaseList(List<ImportLineItemDatabaseValueResponse> importDatabaseList) {
		this.importDatabaseList = importDatabaseList;
	}

	public boolean isHasError() {
		return hasError;
	}

	public void setHasError(boolean hasError) {
		this.hasError = hasError;
	}

	
	
}
