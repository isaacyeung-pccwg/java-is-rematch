package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.util.Date;

public class VendorListDTO implements Serializable {

	

	/**
	 * 
	 */
	private static final long serialVersionUID = 634911097412899519L;
	private String epicorCode;
	private Integer id;
	private String type;
	private String coName;
	private String address;
	private String groupName;
	private String paymentGroupName;
	private Integer paymentGroup;

	/**
	 * @return the epicorCode
	 */
	public String getEpicorCode() {
		return epicorCode;
	}

	/**
	 * @param epicorCode
	 *            the epicorCode to set
	 */
	public void setEpicorCode(String epicorCode) {
		this.epicorCode = epicorCode;
	}

	/**
	 * @return the id
	 */
	public Integer getId() {
		return id;
	}

	/**
	 * @param id
	 *            the id to set
	 */
	public void setId(Integer id) {
		this.id = id;
	}



	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	/**
	 * @return the coName
	 */
	public String getCoName() {
		return coName;
	}

	/**
	 * @param coName
	 *            the coName to set
	 */
	public void setCoName(String coName) {
		this.coName = coName;
	}

	/**
	 * @return the address
	 */
	public String getAddress() {
		return address;
	}

	/**
	 * @param address
	 *            the address to set
	 */
	public void setAddress(String address) {
		this.address = address;
	}

	/**
	 * @return the groupName
	 */
	public String getGroupName() {
		return groupName;
	}

	/**
	 * @param groupName
	 *            the groupName to set
	 */
	public void setGroupName(String groupName) {
		this.groupName = groupName;
	}

	public String getPaymentGroupName() {
		return paymentGroupName;
	}

	public void setPaymentGroupName(String paymentGroupName) {
		this.paymentGroupName = paymentGroupName;
	}

	public Integer getPaymentGroup() {
		return paymentGroup;
	}

	public void setPaymentGroup(Integer paymentGroup) {
		this.paymentGroup = paymentGroup;
	}
	
}
