package com.sun5hine.bieyun.utils;

import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * 阿里云自动配置类
 * 自定义starter至少需要有autoconfigure模块(自动配置)和starter模块(启动类)
 * 在autoconfigure模块中定义了自动配置类，并且定义自动配置文件META-INF/spring/org.springframework.boot.autoconfigure.AutoConfiguration.imports
 * 在starter模块中引入autoconfigure模块
 */

@Configuration
@EnableConfigurationProperties(AliyunOSSProperties.class)
public class AliyunOSSAutoConfiguration {

    @Bean
    @ConditionalOnMissingBean
    public AliyunOSSOperator aliyunOSSOperator(AliyunOSSProperties aliyunOSSProperties) {
        return new AliyunOSSOperator(aliyunOSSProperties);
    }
}
