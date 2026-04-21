package com.sun5hine.bieyun.config;

import com.sun5hine.bieyun.interceptor.tokenItct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration//配置类,其中有@Component注解
public class webCfg implements WebMvcConfigurer {


    @Autowired
    private tokenItct tokenItct;
    @Override
    public void addInterceptors(InterceptorRegistry registry){//添加拦截器
        registry.addInterceptor(tokenItct)
                .addPathPatterns("/**")//设置拦截的路径
                .excludePathPatterns("/merchant/login", "/merchant/register", "/admin/login", "/admin/register");//设置不拦截的路径
    }
}
