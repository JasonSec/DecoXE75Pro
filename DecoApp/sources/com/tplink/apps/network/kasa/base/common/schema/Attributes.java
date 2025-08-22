package com.tplink.apps.network.kasa.base.common.schema;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.METHOD, ElementType.FIELD, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface Attributes {
    String $ref() default "";

    String description() default "";

    String[] enums() default {};

    boolean exclusiveMaximum() default false;

    boolean exclusiveMinimum() default false;

    String format() default "";

    String id() default "";

    long maxItems() default -1;

    long maxLength() default -1;

    long maximum() default -1;

    int minItems() default 0;

    int minLength() default 0;

    int minimum() default -1;

    int multipleOf() default 0;

    String name() default "";

    String pattern() default "";

    boolean readonly() default false;

    boolean required() default false;

    String title() default "";

    boolean uniqueItems() default false;
}
