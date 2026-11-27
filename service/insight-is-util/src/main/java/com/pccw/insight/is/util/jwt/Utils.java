package com.pccw.insight.is.util.jwt;

import java.util.Arrays;
import java.util.Collection;
import java.util.Date;

import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;

public class Utils {

	public static boolean isEmpty(String val) {
		return StringUtils.isEmpty(val);
	}
	
	public static boolean isNotEmpty(String val) {
		return StringUtils.isNotEmpty(val);
	}
	
	public static boolean isNotEmpty(Object val) {
		return val != null;
	}
	
	public static boolean isEmpty(Collection<?> collection) {
		return CollectionUtils.isEmpty(collection);
	}
	
	public static boolean isNotEmpty(Collection<?> collection) {
		return CollectionUtils.isNotEmpty(collection);
	}
	
	public static Date fromUnixTime(Integer unixTime) {
		if (unixTime != null && unixTime > 0) {
			return new Date((long)unixTime * 1000L);
		}
		
		return null;
	}
	
	public static int toUnixTime(Date date) {
		if (date.getTime() > 0) {
			return (int)(date.getTime() / 1000L);
		}
		
		return 0;
	}
	
	public static boolean equals(String str1, String str2) {
		return StringUtils.equals(str1, str2);
	}
	
	public static boolean matchAny(String string, String ...strings) {

		return Arrays.asList(strings).contains(string);
	}
	
	public static String toURI(String url) {
		if (isNotEmpty(url)) {
			if (url.contains("//")) {
				url = url.substring(url.indexOf("//") + 2);
				url = url.substring(url.indexOf("/"));
			}
			
			if (url.endsWith("?")) {
				url = url.substring(0, url.length() - 1);
			}
			if (url.endsWith("/")) {
				url = url.substring(0, url.length() - 1);
			}
		}
		
		return url;
	}
	
	public static void main(String[] args) {
		System.out.println(toURI("https://www.google.com/abc/1/2/3/?"));
		System.out.println(toURI("/abc/1/2/3/?"));
		System.out.println(toURI("https://www.google.com/abc/1/2/3/"));
		System.out.println(toURI("/abc/1/2/3"));
	}
}
