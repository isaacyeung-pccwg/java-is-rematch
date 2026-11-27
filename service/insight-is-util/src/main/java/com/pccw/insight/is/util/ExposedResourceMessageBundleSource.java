package com.pccw.insight.is.util;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.support.ReloadableResourceBundleMessageSource;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Locale;
import java.util.Properties;

@Component
public class ExposedResourceMessageBundleSource extends ReloadableResourceBundleMessageSource {
	private final Logger LOGGER = LoggerFactory.getLogger(this.getClass());
    @Override
    protected Properties loadProperties(Resource resource, String fileName) throws IOException {

        LOGGER.info("Load " + fileName);
        return super.loadProperties(resource, fileName);
    }

    /**
     * Gets all messages for presented Locale.
     * @param locale user request's locale
     * @return all messages
     */
    public Properties getAllMessages(Locale locale){
        return getMergedProperties(locale).getProperties();
    }
}