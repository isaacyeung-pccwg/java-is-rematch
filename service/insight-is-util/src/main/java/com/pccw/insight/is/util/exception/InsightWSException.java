package com.pccw.insight.is.util.exception;

import java.io.IOException;
import java.io.Serializable;

public class InsightWSException extends IOException implements Serializable
{
    private static final long serialVersionUID = 1L;
    private int errorCode;
    
    public InsightWSException() {
        super();
    }
    public InsightWSException(String msg)   {
        super(msg);
    }
    public InsightWSException(String msg, Exception e)  {
        super(msg, e);
    }

    public InsightWSException(int errorCode, String msg)   {
        super(msg);
        this.errorCode = errorCode;
    }
    public InsightWSException(int errorCode, String msg, Exception e)  {
        super(msg, e);
        this.errorCode = errorCode;
    }
	public int getErrorCode() {
		return errorCode;
	}
	public void setErrorCode(int errorCode) {
		this.errorCode = errorCode;
	}
    
}