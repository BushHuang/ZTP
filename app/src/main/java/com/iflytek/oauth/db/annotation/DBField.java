package com.iflytek.oauth.db.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface DBField {
    boolean canBeNull() default true;

    String columnName() default "";

    int dataSize() default 0;

    String dataType() default "";

    String defaultValue() default "";

    boolean isAutoCreamed() default false;

    boolean primaryKey() default false;

    boolean unique() default false;
}
