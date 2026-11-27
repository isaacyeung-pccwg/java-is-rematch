package com.pccw.insight.is.util.request;

import java.net.Socket;
import java.util.Iterator;
import java.util.Map;

import org.apache.http.conn.ssl.PrivateKeyDetails;
import org.apache.http.conn.ssl.PrivateKeyStrategy;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

public class ServerPrivateKeyStrategy implements PrivateKeyStrategy {
	private static final Logger LOGGER = LoggerFactory.getLogger(ServerPrivateKeyStrategy.class);

	private String keyAlias;
	
	public ServerPrivateKeyStrategy(String keyAlias) {
		super();
		this.keyAlias = keyAlias;
	}

	@Override
	public String chooseAlias(Map<String, PrivateKeyDetails> aliases, Socket socket) {
		LOGGER.info("ServerPrivateKeyStrategy.chooseAlias alias entering ... ");
		Iterator it = aliases.entrySet().iterator();
		int count = 0;
		while (it.hasNext()) {
			Map.Entry pair = (Map.Entry) it.next();
			++count;
			LOGGER.info("ServerPrivateKeyStrategy.chooseAlias alias " + count + " Alias ->" + pair.getKey()
					+ "<- KeyDetail ->" + pair.getValue() + "<-");
			// System.out.println(pair.getKey() + " = " + pair.getValue());
			// it.remove(); // avoids a ConcurrentModificationException
		}
		LOGGER.info("ServerPrivateKeyStrategy.chooseAlias got "+  count + " alias ! ");
		LOGGER.info("ServerPrivateKeyStrategy.chooseAlias keyAlias is ->" +  keyAlias + "<- ");
		return keyAlias;
	}

}
