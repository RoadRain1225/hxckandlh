package com.lihao;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.ServletComponentScan;

@ServletComponentScan //开启对Servlet组件的支持
@SpringBootApplication
@MapperScan("com.lihao.Mapper")
public class MybatisQuickApplication {

    public static void main(String[] args) {
        SpringApplication.run(MybatisQuickApplication.class, args);
    }

}
