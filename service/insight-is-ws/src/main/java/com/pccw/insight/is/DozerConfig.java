package com.pccw.insight.is;

import org.dozer.DozerBeanMapperSingletonWrapper;
import org.dozer.Mapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DozerConfig {

    @Bean
    public Mapper mapper() {
        return DozerBeanMapperSingletonWrapper.getInstance();
    }
}
