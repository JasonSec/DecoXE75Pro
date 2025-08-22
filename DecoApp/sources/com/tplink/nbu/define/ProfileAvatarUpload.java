package com.tplink.nbu.define;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

public class ProfileAvatarUpload {

    @Retention(RetentionPolicy.SOURCE)
    public @interface DigestType {
        public static final String MD5 = "MD5";
        public static final String NO_DIGEST = "NO_DIGEST";
        public static final String SHA256 = "SHA256";
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface Format {
        public static final String MULTIPART = "MULTIPART_FORM_DATA";
        public static final String RAW = "RAW";
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface MIME {
        public static final String FORM_DATA = "multipart/form-data";
        public static final String OCTET_STREAM = "application/octet-stream";
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface Method {
        public static final String POST = "POST";
        public static final String PUT = "PUT";
    }
}
