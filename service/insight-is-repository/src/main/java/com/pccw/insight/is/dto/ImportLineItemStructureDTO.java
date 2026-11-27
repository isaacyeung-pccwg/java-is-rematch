package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.Date;

public class ImportLineItemStructureDTO implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 7671732936928927125L;
	
	private String docElementName;
	private String elementName;
	private String elementType;
	private int sequence;
	private String dataType;
	private String constraintType;
	private String defaultNull;
	private String defaultValue;
	private int iD;
	private String capacity;
	private String capacityMask;
	private String rangeFrom;
	private String rangeTo;
	private String exception;
	
	public String getDocElementName() {
		return docElementName;
	}
	public void setDocElementName(String docElementName) {
		this.docElementName = docElementName;
	}
	public String getElementName() {
		return elementName;
	}
	public void setElementName(String elementName) {
		this.elementName = elementName;
	}
	public String getElementType() {
		return elementType;
	}
	public void setElementType(String elementType) {
		this.elementType = elementType;
	}
	public int getSequence() {
		return sequence;
	}
	public void setSequence(int sequence) {
		this.sequence = sequence;
	}
	public String getDataType() {
		return dataType;
	}
	public void setDataType(String dataType) {
		this.dataType = dataType;
	}
	public String getConstraintType() {
		return constraintType;
	}
	public void setConstraintType(String constraintType) {
		this.constraintType = constraintType;
	}
	public String getDefaultNull() {
		return defaultNull;
	}
	public void setDefaultNull(String defaultNull) {
		this.defaultNull = defaultNull;
	}
	public String getDefaultValue() {
		return defaultValue;
	}
	public void setDefaultValue(String defaultValue) {
		this.defaultValue = defaultValue;
	}
	public int getiD() {
		return iD;
	}
	public void setiD(int iD) {
		this.iD = iD;
	}
	public String getCapacity() {
		return capacity;
	}
	public void setCapacity(String capacity) {
		this.capacity = capacity;
	}
	public String getCapacityMask() {
		return capacityMask;
	}
	public void setCapacityMask(String capacityMask) {
		this.capacityMask = capacityMask;
	}
	public String getRangeFrom() {
		return rangeFrom;
	}
	public void setRangeFrom(String rangeFrom) {
		this.rangeFrom = rangeFrom;
	}
	public String getRangeTo() {
		return rangeTo;
	}
	public void setRangeTo(String rangeTo) {
		this.rangeTo = rangeTo;
	}
	public String getException() {
		return exception;
	}
	public void setException(String exception) {
		this.exception = exception;
	}
	
	
}
