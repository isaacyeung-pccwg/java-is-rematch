package com.pccw.insight.is.util.request;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.pccw.insight.is.util.ApplicationContextProvider;
import com.pccw.insight.is.util.InsightPropertiesUtil;
import com.pccw.insight.is.util.exception.InsightResponseErrorHandler;
import com.pccw.insight.is.util.jwt.CryptoHelper;
import com.pccw.insight.is.util.jwt.Utils;
import com.pccw.insight.is.util.jwt.constant.ErrorCode;
import com.pccw.insight.is.util.jwt.exception.BaseException;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.http.client.HttpClient;
import org.apache.http.conn.ssl.SSLConnectionSocketFactory;
import org.apache.http.conn.ssl.SSLContexts;
import org.apache.http.conn.ssl.TrustStrategy;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.http.converter.StringHttpMessageConverter;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import javax.net.ssl.SSLContext;
import java.io.File;
import java.io.FileInputStream;
import java.security.KeyStore;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.Calendar;
import java.util.Map;
import java.util.TimeZone;


@Component
@Scope(value = ConfigurableBeanFactory.SCOPE_PROTOTYPE)
public class RestRequestClient<T> {
	private static final Logger LOGGER = LoggerFactory.getLogger(RestRequestClient.class);

	private final ObjectMapper mapper;

	private RestTemplate restTemplate;

	transient private InsightPropertiesUtil insightPropertiesUtil;

	public RestRequestClient() {
		LOGGER.info("new RestRequestClient()");
		this.mapper = new ObjectMapper();
		//this.mapper.configure(Feature., true);
		//this.mapper.configure(SerializationConfig.Feature.FAIL_ON_EMPTY_BEANS, false);

		this.initialise();
	}

	protected T parseResponseMessage(String responseBody, TypeReference<T> typeRef) {

		try {
			if( typeRef != null && StringUtils.isNotBlank(responseBody) ){
				LOGGER.info ("RestRequestClient.parseResponseMessage -> "+responseBody);
				T result = mapper.readValue(responseBody, typeRef);
				return result;
			}else{
				return null;
			}

		} catch (Exception e) {
			LOGGER.error("got exception when parson json string", e);
			return null;
		}
	}

	public T get(String userName, String path, Map<String, Object> params, TypeReference<T> typeRef) {
		ResponseEntity<String> response = null;

		LOGGER.info("before call to -> " + path + " with GET");
		if (params != null) {
			LOGGER.info("using param....");
			HttpEntity<Object> httpEntity = new HttpEntity<Object>(this.createHeader(userName , path , "GET" , null));
			response = restTemplate.exchange(path, HttpMethod.GET, httpEntity,
					String.class, params);

		} else {
			HttpEntity<Object> httpEntity = new HttpEntity<Object>(this.createHeader(userName , path , "GET", null));
			response = restTemplate.exchange(path, HttpMethod.GET, httpEntity,
					String.class);
		}
		LOGGER.info("after call to -> " + path + " with respose -> "
				+ response.getBody());
		return parseResponseMessage(response.getBody(), typeRef);
	}

	/**
	 * Post method with provided json request object
	 * @param path  URL destination
	 * @param entity  Request class or json object
	 * @param typeRef  Response return type Reference 
	 * @return depends on typeRef class
	 */
	public T post(String path, Object entity, TypeReference<T> typeRef) {
		return post(path, entity, null, typeRef);
	}


	protected T post(String path, Object entity, Map<String, Object> params, TypeReference<T> typeRef) {
		return post( "", path, entity, params, typeRef);
	}
	/**
	 * Should not expose both the entity and parameter map???
	 * @param path  URL destination
	 * @param entity  Request class or json object
	 * @param params 
	 * @param typeRef  Response return type Reference 
	 * @return depends on typeRef class
	 */
	protected T post(String userName, String path, Object entity, Map<String, Object> params, TypeReference<T> typeRef) {

		ObjectMapper mapper = new ObjectMapper();
		String json ="";
		try {
			json = mapper.writeValueAsString(entity);
		} catch (JsonProcessingException e) {
		}
		
		LOGGER.debug("json object : " + json);

		HttpEntity<Object> httpEntity = new HttpEntity<Object>(entity, this.createHeader(userName , path ,"POST" , json));

		ResponseEntity<String> response = null;

		LOGGER.info("before call to -> " + path + " with POST -> "
				+ httpEntity.getBody());
		if (params != null) {
			response = restTemplate.postForEntity(path, httpEntity, String.class,
					params);
		} else {
			response = restTemplate.postForEntity(path, httpEntity, String.class);
		}
		LOGGER.info("after call to -> " + path + " with respose -> "
				+ response.getBody());
		return parseResponseMessage(response.getBody(), typeRef);
	}



	/**
	 * PUT Request using restTemplate
	 * @param userName
	 * @param path
	 * @param entity
	 * @param params
	 * @param typeRef
	 * @return
	 */
	protected T put(String userName, String path, Object entity, Map<String, Object> params, TypeReference<T> typeRef) {

		ObjectMapper mapper = new ObjectMapper();
		String json ="";
		try {
			json = mapper.writeValueAsString(entity);
		} catch (JsonProcessingException e) {
		}

		HttpEntity<Object> httpEntity = new HttpEntity<Object>(entity, this.createHeader(userName , path ,"PUT" , json));

		ResponseEntity<String> response = null;

		LOGGER.info("before call to -> " + path + " with PUT -> "
				+ httpEntity.getBody());
		
		response = restTemplate.exchange(path, HttpMethod.PUT, httpEntity, String.class);

		LOGGER.info("after call to -> " + path + " with respose -> "
				+ response.getBody());
		return parseResponseMessage(response.getBody(), typeRef);
	}

	/*
	 * ================================
	 * 
	 * ================================
	 */

	private HttpHeaders createHeader(String userName , String path ,String method , String context) {

		String hmacKeyid ="leon lai good song";
		String hmacKey="oh my love you are ichiban";

		TimeZone utc = TimeZone.getTimeZone("UTC");
		Calendar calendar = Calendar.getInstance(utc);
		Long now = calendar.getTimeInMillis();

		String uri = Utils.toURI(path);
		String encodedUri = CryptoHelper.uriEncode(uri);

		HttpHeaders httpHeaders = new HttpHeaders();

		if(method.equalsIgnoreCase("GET")){

			System.out.println("Get :  " + userName);
			String stringToSign = method + encodedUri + now + userName;
			String hmac = CryptoHelper.encodeSHA256(hmacKey, stringToSign);

			System.out.println("hmac: " + hmac);
			System.out.println("time: " + now.toString());
			System.out.println("hmacKeyid: " + hmacKeyid);
			httpHeaders.add(InsightHttpHeaderConstant.HMAC, hmac);
			httpHeaders.add(InsightHttpHeaderConstant.TIME_STAMP, now.toString());
			httpHeaders.add(InsightHttpHeaderConstant.KEY_ID, hmacKeyid);

		}else{
			System.out.println(context);
			byte[] b = context.getBytes();

			try {
				@SuppressWarnings("deprecation")
				String stringToSign = method + encodedUri + CryptoHelper.uriEncode(IOUtils.toString(b, "UTF-8")) + now + userName;
				String hmac = CryptoHelper.encodeSHA256(hmacKey, stringToSign);
				httpHeaders.add(InsightHttpHeaderConstant.HMAC, hmac);
				httpHeaders.add(InsightHttpHeaderConstant.TIME_STAMP, now.toString());
				httpHeaders.add(InsightHttpHeaderConstant.KEY_ID, hmacKeyid); 

				System.out.println("hmac: " + hmac);
				System.out.println("now: " + now.toString());
				System.out.println("hmacKeyid: " + hmacKeyid);
				System.out.println("hmacKey: " + hmacKey);
				System.out.println("b: " + b.toString());
			}catch (Exception e) {
				throw new BaseException(ErrorCode.AUTHENTICATION_FAIL_CODE, ErrorCode.AUTHENTICATION_FAIL_MSG);
			}
		}




		// Object principal =
		// SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		// String userName = ((User) principal).getUsername();


		httpHeaders.add(InsightHttpHeaderConstant.UESR_NAME, userName);

		return httpHeaders;
	}

	private void initialise() {
		LOGGER.info("initialise start");
//		setInsightPropertiesUtil(
//				(InsightPropertiesUtil) ApplicationContextProvider.getBean(InsightPropertiesUtil.class));

		restTemplate = new RestTemplate();

//		HttpComponentsClientHttpRequestFactory factory = new HttpComponentsClientHttpRequestFactory(httpClient());
//		factory.setReadTimeout(30000);
//		factory.setConnectTimeout(30000);
//		restTemplate.setRequestFactory(factory);
		restTemplate.getMessageConverters().add(new MappingJackson2HttpMessageConverter());
		restTemplate.getMessageConverters().add(new StringHttpMessageConverter());

		restTemplate.setErrorHandler(new InsightResponseErrorHandler());
	}

	@Autowired
	public void setInsightPropertiesUtil(InsightPropertiesUtil insightPropertiesUtil) {
		this.insightPropertiesUtil = insightPropertiesUtil;
	}



}
