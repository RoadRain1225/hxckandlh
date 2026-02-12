package com.lihao.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * 这是一个用来定义AOP切入点的注解
 */
@Target(ElementType.METHOD) // 定义注解的作用目标为方法级
@Retention(RetentionPolicy.RUNTIME) // 定义注解的保留策略为运行时
public @interface Log {

}
