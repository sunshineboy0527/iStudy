package com.xcq.istudy.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

@Configuration
public class CorsConfig {
    @Bean
    public CorsFilter corsFilter(){
        CorsConfiguration config = new CorsConfiguration();
        // 1. 允许任何来源（生产环境请指定具体域名）
        config.addAllowedOriginPattern("*");
        // 2. 允许任何请求头
        config.addAllowedHeader("*");
        // 3. 允许任何方法（GET, POST, PUT, DELETE等）
        config.addAllowedMethod("*");
        // 4. 允许携带 Cookie
        config.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        // 5. 对所有路径应用 CORS 配置
        source.registerCorsConfiguration("/**", config);

        return new CorsFilter(source);
    }
}
