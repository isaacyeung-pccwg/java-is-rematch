package com.pccw.insight.is.ws.filter;

import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpServletResponseWrapper;
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletOutputStream;
import javax.servlet.WriteListener;
import java.io.ByteArrayOutputStream;

public class ResponseWrapper extends HttpServletResponseWrapper {
	
	private ByteArrayOutputStream buffer = new ByteArrayOutputStream();
	private ServletOutputStream out = new ServletOutputStream() {
        @Override
        public void write(int b) throws IOException {
            buffer.write(b);
        }
        
        @Override
        public boolean isReady() {
            return true;
        }

        @Override
        public void setWriteListener(WriteListener writeListener) {
            // No-op implementation
        }
    };
    private PrintWriter writer = new PrintWriter(buffer);
    private HttpServletResponse response;
    
	public ResponseWrapper(HttpServletResponse response) {
		super(response);
		this.response = response;
	}
	
	@Override
	public ServletOutputStream getOutputStream() throws IOException {
        return out;
    }
	
	@Override
	public PrintWriter getWriter() throws IOException {
		return writer;
	}
	
    @Override
    public void addHeader(String name, String value) {
        super.addHeader(name, value);
    }
    

    public byte[] getBuffer() {
        return buffer.toByteArray();
    }
}