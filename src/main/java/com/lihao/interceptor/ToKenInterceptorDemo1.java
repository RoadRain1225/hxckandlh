package com.lihao.interceptor;

import com.lihao.utils.JwtUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.servlet.HandlerInterceptor;

//@Component
public class ToKenInterceptorDemo1 implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        //获取请求头
        String token = request.getHeader("token");


        //3.判断是否有token
        if (!StringUtils.hasLength(token)){
            System.out.println("token为空！！");
            response.setStatus(HttpStatus.SC_UNAUTHORIZED);
            //结束
            return false;
        }

        //4.解析token

        try {
            JwtUtils.parseJWT(token);

        } catch (Exception e) {
            e.printStackTrace(); //输出异常信息
            System.out.println("解析令牌失败, 返回错误结果");
            //状态非法
            response.setStatus(401);
        }


        //5.放行
        System.out.println("令牌合法, 放行");
        return true;


    }
}
