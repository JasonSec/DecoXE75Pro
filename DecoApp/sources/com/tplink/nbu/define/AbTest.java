package com.tplink.nbu.define;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface AbTest {
    public static final int HALF_YEAR = 1;
    public static final int NOT_IN_TEST = -1;
    public static final int YEAR = 0;
}
