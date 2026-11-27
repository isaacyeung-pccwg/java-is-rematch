package com.pccw.insight.is.ws.config;

import com.auth0.jwk.JwkProvider;
import com.auth0.jwk.JwkProviderBuilder;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.net.URL;
import java.util.concurrent.TimeUnit;
@Configuration
public class JWTConfig {

	@Value("${auth0.issuer}")
	private String issuer;

	@Value("${auth0.url}")
	private URL url;

	@Bean
	public JwkProvider guavaCachedJwkProvider() {
		return new JwkProviderBuilder(url)
				.cached(1, 1, TimeUnit.HOURS) // up to 1 JWK will be cached for up to 1 hours
				.build();
	}
}