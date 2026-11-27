package com.pccw.insight.is.util.exception;

import java.io.Serializable;

public class InsightApplicationException extends Exception implements Serializable
{
	public final static int CUSTOM_EXCEPTION = -2;
	public final static int CUSTOM_EMAIL_SEND_EXCEPTION = -3;
	public final static int CUSTOM_WARNING = -4;
	
    private static final long serialVersionUID = 1L;
    private int errorCode;
    
    public InsightApplicationException() {
        super();
    }
    public InsightApplicationException(String msg)   {
        super(msg);
    }
    public InsightApplicationException(String msg, Exception e)  {
        super(msg, e);
    }

    public InsightApplicationException(int errorCode, String msg)   {
        super(msg);
        this.errorCode = errorCode;
    }
    public InsightApplicationException(int errorCode, String msg, Exception e)  {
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