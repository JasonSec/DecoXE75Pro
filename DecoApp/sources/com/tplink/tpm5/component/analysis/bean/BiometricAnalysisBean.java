package com.tplink.tpm5.component.analysis.bean;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import rd.b;

public class BiometricAnalysisBean {
    private String biometricType = BiometricType.TOUCH_ID;

    @Retention(RetentionPolicy.SOURCE)
    public @interface BiometricType {
        public static final String FACE_ID = "face_id";
        public static final String TOUCH_ID = "touch_id";
    }

    public String getBiometricType() {
        return this.biometricType;
    }

    public void setBiometricType(String str) {
        this.biometricType = str;
    }

    public String toString() {
        return b.a().z(this);
    }
}
