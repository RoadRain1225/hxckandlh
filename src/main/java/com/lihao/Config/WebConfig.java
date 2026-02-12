package com.lihao.Config;

import com.lihao.interceptor.ToKenInterceptor;
import com.lihao.interceptor.ToKenInterceptorDemo1;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * 拦截器配置类
 *//*
@Configuration
public class WebConfig implements WebMvcConfigurer {
    //    添加拦截器对象
    @Autowired
    private ToKenInterceptorDemo1 toKenInterceptorDemo1;
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        //注册自定义拦截对象
        registry.addInterceptor(toKenInterceptorDemo1)
                .addPathPatterns("/**")                //拦截所有请求
                .excludePathPatterns("/login");        //登录请求不拦截
    }
}*/
