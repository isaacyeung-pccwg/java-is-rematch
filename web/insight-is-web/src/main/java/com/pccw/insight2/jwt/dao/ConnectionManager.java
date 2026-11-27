package com.pccw.insight2.jwt.dao;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import javax.naming.Context;
import javax.naming.InitialContext;
import javax.sql.DataSource;
import java.sql.Connection;

public class ConnectionManager {
	
	private static final Logger LOGGER = LogManager.getLogger();

	static Context itx = null;
	
	public static Connection getConnection() {
		try {
			
			if(itx ==null)
			 itx = new InitialContext();

			DataSource ds = (DataSource) itx
					.lookup("java:comp/env/jdbc/INSIGHTDS");
			return ds.getConnection();
		} catch (Exception e) {
			LOGGER.error(e);
		}

		return null;
	}

	public static DataSource getDataSource() {
		try {

			if(itx ==null)
			 itx = new InitialContext();

			DataSource ds = (DataSource) itx
					.lookup("java:comp/env/jdbc/INSIGHTDS");
			return ds;
		} catch (Exception e) {
			LOGGER.error(e);
		}

		return null;
	}
}
