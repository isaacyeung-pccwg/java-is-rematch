package com.pccw.insight.is.util.exception;


import java.io.IOException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.client.ClientHttpResponse;
import org.springframework.web.client.ResponseErrorHandler;

import com.fasterxml.jackson.databind.ObjectMapper;

public class InsightResponseErrorHandler implements ResponseErrorHandler {
    private static final Logger LOGGER = LoggerFactory.getLogger(InsightResponseErrorHandler.class);
    private final ObjectMapper mapper = new ObjectMapper();
    
    @Override
    public void handleError(ClientHttpResponse response) throws IOException {
    	//LOGGER.error("Response error: {} {}", response.getStatusCode(), response.getStatusText());
    	ErrorResponse error = mapper.readValue(response.getBody(), ErrorResponse.class);
    	throw new InsightWSException(error.getResultCode(),error.getResultMessage());
    }

    @Override
    public boolean hasError(ClientHttpResponse response) throws IOException {
        return RestUtil.isError(response.getStatusCode());
    }
}