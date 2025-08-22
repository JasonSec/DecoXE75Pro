package com.tplink.tpm5.component.more.workingmode.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

public class OfflineDetectionBean {
    @SerializedName("detect_mode")
    private String detectMode;
    private String dns;
    private PingBean ping;

    @Retention(RetentionPolicy.SOURCE)
    public @interface DetectMode {
        public static final String DUAL = "dual";
        public static final String SINGLE = "single";
    }

    public static class PingBean {
        private String ipv4;
        private String ipv6;

        public String getIpv4() {
            return this.ipv4;
        }

        public String getIpv6() {
            return this.ipv6;
        }

        public void setIpv4(String str) {
            this.ipv4 = str;
        }

        public void setIpv6(String str) {
            this.ipv6 = str;
        }
    }

    public OfflineDetectionBean() {
    }

    public OfflineDetectionBean(String str) {
        this.detectMode = str;
    }

    public String getDetectMode() {
        return this.detectMode;
    }

    public String getDns() {
        return this.dns;
    }

    public PingBean getPing() {
        return this.ping;
    }

    public void setDetectMode(String str) {
        this.detectMode = str;
    }

    public void setDns(String str) {
        this.dns = str;
    }

    public void setPing(PingBean pingBean) {
        this.ping = pingBean;
    }
}
