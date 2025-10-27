package com.example.wohnungskosten_manager.wicket;

import org.apache.wicket.protocol.http.WebApplication;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class WicketApplicationConfiguration {

    @Bean
    public WebApplication wicketApplication(ApplicationContext applicationContext) {
        return new WicketApplication(applicationContext);
    }
}
