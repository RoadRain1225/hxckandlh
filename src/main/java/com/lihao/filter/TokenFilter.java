package com.lihao.filter;

import com.lihao.utils.CurrentHolder;
import com.lihao.utils.JwtUtils;
import io.jsonwebtoken.Claims;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.http.HttpStatus;
import org.springframework.util.StringUtils;

import java.io.IOException;

@WebFilter(urlPatterns = "/dmp")
public class TokenFilter implements Filter {

    @Override
    public void doFilter(ServletRequest req, ServletResponse resp, FilterChain chain) throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest) req;
        HttpServletResponse response = (HttpServletResponse) resp;
        //1. 获取请求url。
        String url = request.getRequestURL().toString();

        //2. 判断请求url中是否包含login，如果包含，说明是登录操作，放行。
        if(url.contains("login")){ //登录请求
            System.out.println("登录请求 , 直接放行");
            chain.doFilter(request, response);  //FilterChain.doFilter()中的核心拦截方法
            return;
        }

        //3. 获取请求头中的令牌（token）
        String jwt = request.getHeader("token");

        //4. 判断令牌是否存在，如果不存在，返回错误结果（未登录）。
        if(!StringUtils.hasLength(jwt)){ //jwt为null或者空字符串
            System.out.println("获取到jwt令牌为空, 返回错误结果");
            response.setStatus(HttpStatus.SC_UNAUTHORIZED); //返回401状态码
            return;
        }

        //5. 解析token，如果解析失败，返回错误结果（未登录）。
        try {
            Claims claims = JwtUtils.parseJWT(jwt);
            Integer empId = Integer.valueOf(claims.get("id").toString());
            String username = claims.get("username").toString();
            //存入线程变量中
            CurrentHolder.setCurrentId(empId);
            CurrentHolder.setCurrentId(username);
            System.out.println("token解析成功，放行！！！");

        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("解析令牌失败, 返回错误结果");
            response.setStatus(HttpStatus.SC_UNAUTHORIZED);  //返回401状态码
            return;
        }

        //6. 放行。
        System.out.println("令牌合法, 放行");
        chain.doFilter(request , response);

        //doFilter方法执行完过滤器返回后的操作
        System.out.println("得到的ID值为:"+ CurrentHolder.getCurrentId());
        System.out.println("得到的用户名为:=================================================="+ CurrentHolder.getCurrentUsername());
      //清空线程变量里存入的值
       CurrentHolder.remove();
       CurrentHolder.remove1();

    }

}
