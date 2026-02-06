package com.xuehai.launcher.aop;

import com.xuehai.launcher.component.MyLog;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;

@Aspect
public class LoggerAspect {
    private final String TAG = "LoggerAspect";

    private String parseParams(Object[] objArr) {
        if (objArr == null || objArr.length <= 0 || objArr.length > 1024) {
            return "";
        }
        StringBuilder sb = new StringBuilder("传入参数[{}] ");
        for (Object obj : objArr) {
            sb.append(obj.toString());
            sb.append("  ");
        }
        return sb.toString();
    }

    @AfterReturning("within(com.xuehai.launcher..*) && @annotation(LoggerTrace)")
    public void addAfterReturningLogger(JoinPoint joinPoint, LoggerTrace loggerTrace) {
        MyLog.i("LoggerAspect", "执行 " + loggerTrace.description() + " 结束");
    }

    @AfterThrowing(pointcut = "within(com.xuehai.launcher..*) && @annotation(LoggerTrace)", throwing = "ex")
    public void addAfterThrowingLogger(JoinPoint joinPoint, LoggerTrace loggerTrace, Exception exc) {
        MyLog.e("LoggerAspect", "执行 " + loggerTrace.description() + " 异常", exc);
    }

    @Before("within(com.xuehai.launcher..*) && @annotation(LoggerTrace)")
    public void addBeforeLogger(JoinPoint joinPoint, LoggerTrace loggerTrace) {
        MyLog.i("LoggerAspect", "执行 " + loggerTrace.description() + " 开始");
        MyLog.i("LoggerAspect", joinPoint.getSignature().toString());
        MyLog.i("LoggerAspect", parseParams(joinPoint.getArgs()));
    }
}
