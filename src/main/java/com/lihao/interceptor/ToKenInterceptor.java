package com.lihao.interceptor;

import com.lihao.utils.JwtUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.servlet.HandlerInterceptor;

/**
 * 这是一个Token拦截器
 */

//@Component
public class ToKenInterceptor implements HandlerInterceptor {

    /**
     * 拦截器方法
     * @param request 请求
     * @param response 响应
     * @param handler 处理器
     * @return 布尔值
     * @throws Exception 抛出异常
     */
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {

      /*  //里面写处理的逻辑
        //1. 获取请求url。
        String url = request.getRequestURL().toString();

        //2. 判断请求url是否包含login，如果包含，说明是登录操作，放行。
        if(url.contains("login")){ //登录请求
            System.out.println("登录请求 , 直接放行");
            return true;
        }*/


        //3. 获取请求头中的令牌（token）。
        String jwt = request.getHeader("token");


        //4. 判断令牌是否存在，如果存在，说明是登录操作，放行。
        if(StringUtils.hasLength(jwt)){ //jwt不为null或者空字符串
            System.out.println("获取到jwt令牌, 放行");
            return true;
        }

        //5. 解析令牌，如果解析失败，返回错误结果（未登录）。
        try {
            JwtUtils.parseJWT(jwt);
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("解析令牌失败, 返回错误结果");
            return false;
        }

        //6. 放行。
        System.out.println("令牌合法, 放行");
        return true;

    }
}
