package com.pccw.insight.is.util.jwt;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import javax.script.ScriptEngine;
import javax.script.ScriptEngineManager;
import javax.script.ScriptException;

import org.apache.commons.codec.binary.Base64;
import org.apache.commons.lang3.StringEscapeUtils;
import org.apache.commons.lang3.StringUtils;

public class CryptoHelper {

	public static String encode64(byte[] bb) {
		Base64 base64 = null;
		base64 = new Base64();
		return new String(base64.encode(bb));
	}

	public static String decode64(byte[] bb) {
		Base64 base64 = null;
		base64 = new Base64();
		return new String(base64.decode(bb));
	}

	public static String encode64(String str) {
		Base64 base64 = null;
		base64 = new Base64();
		return new String(base64.encode(str.getBytes()));
	}

	public static byte[] decode64(String str) {
		Base64 base64 = null;
		base64 = new Base64();
		return (base64.decode(str.getBytes()));
	}

	public static String encodeSHA256(String key, String str) {
		String pwd = key;
		if(key==null)pwd="x";
		
		String temp = null;
		SecretKeySpec keySpec = new SecretKeySpec(pwd.getBytes(), "HmacSHA256");
		try {
			Mac mac = Mac.getInstance("HmacSHA256");
			mac.init(keySpec);
			// update method adds the given byte to the Mac's input data.
			mac.update(str.getBytes());
			byte[] m = mac.doFinal();

//			temp = new String(encode64(m));
			temp = encode64(m);
			// return new String (m);

		} catch (NoSuchAlgorithmException e) {

		} catch (InvalidKeyException e) {

		}
		return temp;

		// String sha256hex =
		// org.apache.commons.codec.digest.DigestUtils.sha256Hex(str);
		// return sha256hex;
	}
	
	
	public static String uriDecode(String instr, String encoding)
	{
		try {
			return URLDecoder.decode(instr, encoding);
		} catch (UnsupportedEncodingException e) {
			return "";
		}
	}
	
	public static String uriDecode(String instr) {
//		ScriptEngineManager factory = new ScriptEngineManager();
//		ScriptEngine engine = factory.getEngineByName("JavaScript");
//		try {
//			instr = StringEscapeUtils.escapeEcmaScript(instr);
//			return (String) engine.eval("decodeURIComponent('" + instr + "')");
//		} catch (ScriptException e) {
//			return "";
//		}
		
		return uriDecode(instr,  java.nio.charset.StandardCharsets.UTF_8.toString());
		
	}
	
	public static String uriEncode(String instr, String encoding)
	{
		try {
			return  URLEncoder.encode(instr, encoding);
		} catch (UnsupportedEncodingException e) {
			return "";
		}
		
	}

	public static String uriEncode(String instr) {
//		ScriptEngineManager factory = new ScriptEngineManager();
//		ScriptEngine engine = factory.getEngineByName("JavaScript");
//		try {
//			instr = StringEscapeUtils.escapeEcmaScript(instr);
//			return (String) engine.eval("encodeURIComponent('" + instr + "\')");
//		} catch (ScriptException e) {
//			return "";
//		}
		
		return uriEncode(instr, java.nio.charset.StandardCharsets.UTF_8.toString());
	}
	
	public static String decodeJavaScriptExceptions(String str) {
//		if (str != null) {
//			return 
//				str
//				//.replace("%5B", "[")
//				.replace("%21", "!")
//				.replace("%27", "\'")
//				.replace("%28", "(")
//				.replace("%29", ")")
//				//.replace("%5D", "]")
//				;	
//		}
//		
//		return null;
		
		return str;
	}
	
	public static String decompose(String s) {
	    return java.text.Normalizer.normalize(s, java.text.Normalizer.Form.NFD).replaceAll("\\p{InCombiningDiacriticalMarks}+","");
	}
	
	public static void main(String[] args) throws Exception {
		
		String str = "ab巴哈姆特";
		for (int i=0; i<str.length(); i++) {
			char c = str.charAt(i);
			System.out.println((int)c);
		}
		
		System.out.println((char)24052);
	}
}
