package com.lihao.aspect;

import com.lihao.Mapper.OperateLogMapper;
import com.lihao.annotation.Log;
import com.lihao.pojo.OperateLog;
import com.lihao.utils.CurrentHolder;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Arrays;

@Aspect
@Component
public class OperationLogAspect {

    @Autowired
    private OperateLogMapper operateLogMapper;

    // 环绕通知
    @Around("@annotation(log)")
    public Object around(ProceedingJoinPoint joinPoint, Log log) throws Throwable {  //log 参数是用来接收被 @Around 切入点匹配到的方法上的 @Log 注解实例
        // 记录开始时间
        long startTime = System.currentTimeMillis();
        // 执行方法
        Object result = joinPoint.proceed();
        // 当前时间
        long endTime = System.currentTimeMillis();
        // 耗时
        long costTime = endTime - startTime;

        // 构建日志对象
        OperateLog operateLog = new OperateLog();
        operateLog.setOperateEmpId(getCurrentUserId()); // 需要实现 getCurrentUserId 方法,基于线程对象实现
        operateLog.setOperateTime(LocalDateTime.now());
        operateLog.setClassName(joinPoint.getTarget().getClass().getName());    //操作类名
        operateLog.setMethodName(joinPoint.getSignature().getName());       //操作方法名
        operateLog.setMethodParams(Arrays.toString(joinPoint.getArgs())); //操作方法参数
        operateLog.setReturnValue(result.toString());                    //操作方法返回值
        operateLog.setCostTime(costTime);                                 //操作耗时

        // 插入日志
        operateLogMapper.insert(operateLog);
        return result;
    }

    // 示例方法，获取当前用户ID
    private int getCurrentUserId() {
        // 这里应该根据实际情况从认证信息中获取当前登录用户的ID
        Integer currentId = CurrentHolder.getCurrentId();
        return currentId; // 示例返回值
    }
}
