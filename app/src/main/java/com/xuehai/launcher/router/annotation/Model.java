package com.xuehai.launcher.router.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.TYPE})
@Retention(RetentionPolicy.CLASS)
public @interface Model {
    boolean defaultImpl() default false;

    Class<?> interfaces();

    String key();
}
