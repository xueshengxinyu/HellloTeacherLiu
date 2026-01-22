package org.example.helloteacherliu.config;


import org.example.helloteacherliu.interceptor.LoginInterceptor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

//@Configuration自动读取这个类
@Configuration

public class WebConfig implements WebMvcConfigurer {
    //重写WebMvcConfigurer中的addInterceptors（增加拦截器）
    //default void addInterceptors(InterceptorRegistry registry) {
    //}
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(new LoginInterceptor());
    }
}

