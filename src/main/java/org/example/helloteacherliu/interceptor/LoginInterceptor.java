package org.example.helloteacherliu.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.servlet.HandlerInterceptor;


//视频04

public class LoginInterceptor implements HandlerInterceptor {

//    重写HandlerInterceptor中的
//    default boolean preHandle(HttpServletRequest request,
//    HttpServletResponse response,
//    Object handler) throws Exception {
//        return true;
//    }


    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler) throws Exception {
        System.out.println("新东西");
        System.out.println("success");
        return true;
    }
}
