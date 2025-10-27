package com.example.wohnungskosten_manager;

import com.example.wohnungskosten_manager.wicket.WicketApplication;
import org.apache.wicket.protocol.http.WicketFilter;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.core.Ordered;

@SpringBootApplication
public class ApartmentCostManagerApplication {

    public static void main(String[] args) {
        SpringApplication.run(ApartmentCostManagerApplication.class, args);
    }

    @Bean
    public FilterRegistrationBean<WicketFilter> wicketFilter(ApplicationContext applicationContext) {
        var app = new WicketApplication(applicationContext);
        var filter = new WicketFilter(app);
        filter.setFilterPath("/ui");

        var reg = new FilterRegistrationBean<>(filter);
        reg.addUrlPatterns("/ui/*");
        reg.addInitParameter("applicationClassName", WicketApplication.class.getName());
        reg.setName("wicket-filter");
        reg.setOrder(Ordered.HIGHEST_PRECEDENCE);
        return reg;
    }

}
