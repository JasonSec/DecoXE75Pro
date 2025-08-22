package com.tplink.tpm5.component.more.wireless.repository.bo.result;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface BandwidthType {
    public static final int BANDWIDTH160 = 160;
    public static final int BANDWIDTH20 = 20;
    public static final int BANDWIDTH240 = 240;
    public static final int BANDWIDTH320 = 320;
    public static final int BANDWIDTH40 = 40;
    public static final int BANDWIDTH80 = 80;
}
