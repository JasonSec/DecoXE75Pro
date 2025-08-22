package org.greenrobot.greendao.annotation;

import gp.a;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.FIELD})
@Retention(RetentionPolicy.SOURCE)
public @interface Convert {
    Class columnType();

    Class<? extends a> converter();
}
