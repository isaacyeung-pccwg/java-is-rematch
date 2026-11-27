package com.pccw.insight.is.web.config;

import org.apache.catalina.Context;
import org.apache.tomcat.util.descriptor.web.ContextResource;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.embedded.tomcat.TomcatServletWebServerFactory;
import org.springframework.boot.web.embedded.tomcat.TomcatWebServer;
import org.springframework.context.annotation.Bean;
import org.springframework.jndi.JndiObjectFactoryBean;
import org.springframework.stereotype.Component;

import javax.naming.NamingException;
import javax.sql.DataSource;

@Component
public class TomcatConfig {
	@Value("${spring.datasource.jdbc-url}")
	String dataSourceUrl;
	@Value("${insight.db.user}")
	String dataSourceUsername;
	@Value("${insight.db.password}")
	String dataSourcePassword;
	@Value("${spring.datasource.driver-class-name}")
	String dataSourceDriver;

	@Bean
	public TomcatServletWebServerFactory tomcatFactory() {
		TomcatServletWebServerFactory tomcat = new TomcatServletWebServerFactory() {
			@Override
			protected TomcatWebServer getTomcatWebServer(org.apache.catalina.startup.Tomcat tomcat) {
				tomcat.enableNaming();
				return super.getTomcatWebServer(tomcat);
			}

			@Override
			protected void postProcessContext(Context context) {
				/*
				SecurityConstraint securityConstraint = new SecurityConstraint();
				securityConstraint.setUserConstraint("CONFIDENTIAL");
				SecurityCollection collection = new SecurityCollection();
				collection.addPattern("/*");
				securityConstraint.addCollection(collection);
				context.addConstraint(securityConstraint);
				*/

				ContextResource resource = new ContextResource();
				resource.setName("jdbc/INSIGHTDS");
				resource.setType(DataSource.class.getName());
				resource.setProperty("driverClassName", dataSourceDriver);
				resource.setProperty("url", dataSourceUrl);
				resource.setProperty("username", dataSourceUsername);
				resource.setProperty("password", dataSourcePassword);
				context.getNamingResources().addResource(resource);

			}
		};
		return tomcat;
	}

    @Bean(destroyMethod="")
    public DataSource jndiDataSource() throws IllegalArgumentException, NamingException {
        JndiObjectFactoryBean bean = new JndiObjectFactoryBean();
        bean.setJndiName("java:comp/env/jdbc/INSIGHTDS");
        bean.setProxyInterface(DataSource.class);
        //bean.setLookupOnStartup(false);
        bean.afterPropertiesSet();
        return (DataSource)bean.getObject();
    }
  
}
