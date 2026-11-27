package com.pccw.insight.is.dto;

import java.io.Serializable;

public class UserDTO implements Serializable{

	
	/**
	 * 
	 */
	private static final long serialVersionUID = 75189922827512988L;
	
	private String staffNameFirst;
	private String staffNameLast;
	private String staffNickname;
	private String userFullName;
		
	public String getStaffNameFirst() {
		return staffNameFirst;
	}	
	public void setStaffNameFirst(String staffNameFirst) {
		this.staffNameFirst = staffNameFirst;
	}
	public String getStaffNameLast() {
		return staffNameLast;
	}
	public void setStaffNameLast(String staffNameLast) {
		this.staffNameLast = staffNameLast;
	}
	public String getStaffNickname() {
		return staffNickname;
	}
	public void setStaffNickname(String staffNickname) {
		this.staffNickname = staffNickname;
	}
	
	public String getUserFullName() {
		
		this.userFullName = "";
		if("".equals(this.staffNameLast)  || this.staffNameLast == null){
			
			if("".equals(this.staffNameFirst) || this.staffNameFirst == null){
				
				if("".equals(this.staffNickname) || this.staffNickname == null){
					this.userFullName = " ";
				}else{
					this.userFullName += " " + " " + this.staffNickname;
				}
				
			}else{
				
				if("".equals(this.staffNickname) || this.staffNickname == null){
					this.userFullName += " " + this.staffNameFirst;
				}else{
					this.userFullName += " " + this.staffNameFirst + this.staffNickname;
				}								
			}			
		}else{
			
			if("".equals(this.staffNameFirst) || this.staffNameFirst == null){
				if("".equals(this.staffNickname) || this.staffNickname == null){
					this.userFullName += this.staffNameLast;
				}else{
					this.userFullName += this.staffNameLast + " " + this.staffNickname;
				}
			}else{
				
				if("".equals(this.staffNickname) || this.staffNickname == null){
					this.userFullName += this.staffNameLast + " " +this.staffNameFirst;
				}else{
					this.userFullName += this.staffNameLast + " " + this.staffNameFirst + " " + this.staffNickname;
				}
			}			
		}		
		return this.userFullName;
	}
	
	public void setUserFullName(String userFullName) {
		this.userFullName = userFullName;
	}

}
