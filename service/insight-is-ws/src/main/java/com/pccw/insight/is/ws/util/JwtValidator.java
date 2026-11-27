package com.pccw.insight.is.ws.util;

import com.auth0.jwk.JwkProvider;
import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;
import com.auth0.jwt.interfaces.JWTVerifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.security.InvalidParameterException;
import java.security.interfaces.RSAPublicKey;
import java.util.Collections;
import java.util.List;

@Component
public class JwtValidator {

	@Value("${auth0.issuer}")
	private String issuer;

	@Value("${auth0.audience}")
	private String audience;

	private JwkProvider provider;

	private static final Logger logger = LoggerFactory.getLogger(JwtValidator.class);

	/**
	 * Verify a JWT token
	 *
	 * @param token
	 * @return decoded token
	 */
	public DecodedJWT validate(String token) {
		try {
			DecodedJWT jwt = JWT.decode(token);
			List<String> allowedIssuer = Collections.singletonList(issuer);
			List<String> allowedAudience = Collections.singletonList(audience);

			if (!allowedIssuer.contains(jwt.getIssuer())) {
				throw new InvalidParameterException(String.format("Unknown Issuer %s", jwt.getIssuer()));
			}
			
			if (Collections.disjoint(allowedAudience, jwt.getAudience())) {
				throw new InvalidParameterException(
						String.format("Not found the correct audience: %s", audience));
			}

			RSAPublicKey publicKey = (RSAPublicKey) provider.get(jwt.getKeyId()).getPublicKey();
			Algorithm algorithm = Algorithm.RSA256(publicKey, null);
			JWTVerifier verifier = JWT.require(algorithm).withIssuer(jwt.getIssuer()).build();

			jwt = verifier.verify(token);
			return jwt;
		} catch (Exception e) {
			logger.error("Failed to validate JWT", e);
			throw new InvalidParameterException("JWT is invalid: " + e.getMessage());
		}
	}

	@Autowired
	public void setProvider(JwkProvider provider) {
		this.provider = provider;
	}
}
