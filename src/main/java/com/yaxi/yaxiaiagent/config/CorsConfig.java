package com.yaxi.yaxiaiagent.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CorsConfig implements WebMvcConfigurer {
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**") //给所有控制器类都支持跨域
                .allowedOrigins("*") // 允许所有来源的访问
                .allowCredentials(true) // 允许请求携带认证信息
                .allowedHeaders("*") // 允许请求携带所有头信息
                .exposedHeaders("*") // 允许暴露响应头所有头信息
                .maxAge(3600); // 预检请求(OPTIONS)请求的缓存时间
    }
}