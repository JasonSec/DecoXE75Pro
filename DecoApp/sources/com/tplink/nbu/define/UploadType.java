package com.tplink.nbu.define;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface UploadType {
    public static final String MULTIPART_FORM_DATA = "MULTIPART_FORM_DATA";
    public static final String RAW = "RAW";
}
