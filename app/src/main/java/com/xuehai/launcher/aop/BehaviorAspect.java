package com.xuehai.launcher.aop;

import com.xuehai.launcher.component.MyLog;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;

@Aspect
public class BehaviorAspect {
    private static final String TAG = "BehaviorAspect";

    @Around("execution(@com.xuehai.launcher.BehaviorTrace * *(..))")
    public Object weaveJoinPoint(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {
        MethodSignature methodSignature = (MethodSignature) proceedingJoinPoint.getSignature();
        String simpleName = methodSignature.getDeclaringType().getSimpleName();
        String name = methodSignature.getName();
        String strDescription = ((BehaviorTrace) methodSignature.getMethod().getAnnotation(BehaviorTrace.class)).description();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Object objProceed = proceedingJoinPoint.proceed();
        MyLog.i("BehaviorAspect", String.format("%s，%s::%s 耗时：%d ms", strDescription, simpleName, name, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis)));
        return objProceed;
    }
}
