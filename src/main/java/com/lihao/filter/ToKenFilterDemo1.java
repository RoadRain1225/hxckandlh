package com.lihao.filter;

import com.lihao.utils.JwtUtils;
import io.jsonwebtoken.Claims;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.http.HttpStatus;
import org.springframework.util.StringUtils;

import java.io.IOException;

//@WebFilter(urlPatterns = "/emps") // 拦截所有请求
public class ToKenFilterDemo1 implements Filter {
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {   // 初始化方法
        System.out.println("完成初始化。。。");
    }

    @Override  // 过滤方法
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {

        HttpServletRequest request = (HttpServletRequest) servletRequest;
        HttpServletResponse response = (HttpServletResponse) servletResponse;

        //1.获取请求路径
        String url = request.getRequestURL().toString();


        //2.判断是否为登入请求
        if (url.contains("/login")){
            System.out.println("登入操作，放行");
            filterChain.doFilter(servletRequest, servletResponse);
            //结束
            return;
        }

        //获取请求头
        String token = request.getHeader("token");


        //3.判断是否有token
        if (!StringUtils.hasLength(token)){
            System.out.println("token为空！！");
            response.setStatus(HttpStatus.SC_UNAUTHORIZED);
            //结束
            return;
        }

        //4.解析token

        try {
            JwtUtils.parseJWT(token);

        } catch (Exception e) {
            e.printStackTrace(); //输出异常信息
            System.out.println("解析令牌失败, 返回错误结果");
            //状态非法
            response.setStatus(401);
            return;
        }


        //5.放行
        System.out.println("令牌合法, 放行");
        filterChain.doFilter(request,response);


    }

    @Override
    public void destroy() {
        System.out.println("================销毁=================");
    }
    //重写方法


}
