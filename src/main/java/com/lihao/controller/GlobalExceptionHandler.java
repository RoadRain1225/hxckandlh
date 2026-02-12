package com.lihao.controller;

import com.lihao.pojo.Result;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * 这是一个异常处理类
 */

@RestControllerAdvice
public class GlobalExceptionHandler {

    //这里面可以定义一个异常处理方法

    /**
     * 处理重复异常
     * @param e 异常类型
     * @return 返回异常格式JSON给浏览器
     */
    @ExceptionHandler
    public Result repeat(DuplicateKeyException e){
        //首先获取这个异常信息
        String message = e.getMessage();
        //定位需要的异常信息索引
        int i = message.indexOf("Duplicate");
        //然后从当前索引开始截取
        String substring = message.substring(i);
        //再把截取的内容放到数组
        String[] result = substring.split(" ");
        return  Result.error(result[2]+"出现重复");
    }

    /**
     *该班级下有学生
     */
    @ExceptionHandler
    public Result clazzStudentException(ClazzStudentException e){
        System.out.println("==========>"+e.getMessage());
        return Result.error("该班级下有学生");

    }


    @ExceptionHandler
    public Result handleException(Exception e){
        System.out.println("==========>"+e.getMessage());
        return Result.error("服务器异常："+e.getMessage());
    }

}
