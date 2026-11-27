package com.pccw.insight.is.util;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

public class InsightStringUtil{
	public static <U> String toString(final U object) {
		return ToStringBuilder.reflectionToString(object, ToStringStyle.DEFAULT_STYLE);
	}	
	
	public static String trimString(String input){
		if(input==null){
			return "";
		}
		else{
			return input.trim();
		}
	}
	
	public static String convObjToStr(Object obj){
		if(obj==null){
			return "";
		}
		else{
			return obj.toString().trim();
		}
	}
	
	public static int convObjToNum(Object obj){
		if(obj==null){
			return 0;
		}
		else{
			return Integer.parseInt(obj.toString().trim());
		}
	}
}
