package com.lihao.utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

import java.util.Date;
import java.util.Map;

public class JwtUtils {

    private static String signKey = "SVRIRUlNQQ==";   // 密钥
    private static Long expire = 43200000L;       // 令牌有效期 12 小时

    /**
     * 生成JWT令牌
     * @return
     */
    public static String generateJwt(Map<String,Object> claims){
        String jwt = Jwts.builder()                                               // 添加令牌，生成JWT令牌
                .addClaims(claims)                                                // 添加令牌
                .signWith(SignatureAlgorithm.HS256, signKey)                      // 使用HS256算法进行签名，并设置签名使用的密钥
                .setExpiration(new Date(System.currentTimeMillis() + expire))     // 设置令牌过期时间
                .compact();                                                       // compact() 方法生成JWT令牌并返回
        return jwt;
    }

    /**
     * 解析JWT令牌
     * @param jwt JWT令牌
     * @return JWT第二部分负载 payload 中存储的内容
     */
    public static Claims parseJWT(String jwt){
        Claims claims = Jwts.parser()                // 解析JWT令牌
                .setSigningKey(signKey)              // 设置签名使用的密钥
                .parseClaimsJws(jwt)                 //解析JWT令牌
                .getBody();                          // 获取JWT第二部分负载 payload 中存储的内容, 返回Claims对象
        return claims;
    }
}
