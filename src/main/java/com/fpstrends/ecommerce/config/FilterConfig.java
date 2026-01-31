package com.fpstrends.ecommerce.config;

import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FilterConfig {

    @Bean
    public FilterRegistrationBean<ApiRateLimitFilter> rateLimitFilterRegistrationBean() {
        FilterRegistrationBean<ApiRateLimitFilter> registrationBean = new FilterRegistrationBean<>();
        registrationBean.setFilter(new ApiRateLimitFilter());
        registrationBean.addUrlPatterns("/api/*");
        registrationBean.setOrder(1);
        return registrationBean;
    }
}
