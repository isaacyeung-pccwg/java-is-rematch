package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.util.Date;

public class SaleDetailDTO implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -459459463395963353L;
	private Integer siteserial;
	private String productId;
	private String serviceid;
	private Integer serviceserial;
	public Integer getSiteserial() {
		return siteserial;
	}
	public void setSiteserial(Integer siteserial) {
		this.siteserial = siteserial;
	}
	public String getProductId() {
		return productId;
	}
	public void setProductId(String productId) {
		this.productId = productId;
	}
	public String getServiceid() {
		return serviceid;
	}
	public void setServiceid(String serviceid) {
		this.serviceid = serviceid;
	}
	public Integer getServiceserial() {
		return serviceserial;
	}
	public void setServiceserial(Integer serviceserial) {
		this.serviceserial = serviceserial;
	}
	
	
}
