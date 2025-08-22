package com.tplink.design.debounce;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
public @interface InterfaceMethodProxy {
    String methodName();

    Class<?> ownerType();

    Class<?>[] parameterTypes();

    Class<?> returnType();
}
