package com.pccw.insight.is.util.ws;

import javax.servlet.http.HttpServletRequest;

import com.pccw.insight.is.util.exception.ErrorResponse;
import com.pccw.insight.is.util.exception.InsightApplicationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;

public class BaseController {
	public ResponseEntity<ErrorResponse> handleException(int errorCode, String errorMsg){
		ErrorResponse errResponse = new ErrorResponse();
		errResponse.setResultCode(errorCode);
		errResponse.setResultMessage(errorMsg);		
		return new ResponseEntity<ErrorResponse>(errResponse, HttpStatus.BAD_REQUEST);
	}

	@ExceptionHandler(InsightApplicationException.class)
	public ResponseEntity<ErrorResponse> myError(HttpServletRequest request, InsightApplicationException exception) {
	    ErrorResponse error = new ErrorResponse();
	    error.setResultCode(exception.getErrorCode());
	    error.setResultMessage(exception.getLocalizedMessage());
	    return new ResponseEntity<ErrorResponse>(error, HttpStatus.BAD_REQUEST);
	}
	
	public <T> ResponseEntity<T> handleResult(T result){		
		return new ResponseEntity<T>(result, HttpStatus.OK);
	}
}