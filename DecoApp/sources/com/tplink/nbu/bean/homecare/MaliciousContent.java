package com.tplink.nbu.bean.homecare;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

public class MaliciousContent {
    private long createDate;
    private String destUrl;
    private String destUrlType;
    private String sourceMac;
    private String sourceName;

    @Retention(RetentionPolicy.SOURCE)
    public @interface MaliciousType {
        public static final String MALWARE = "Malware";
        public static final String PHISHING = "Phishing";
    }

    public long getCreateDate() {
        return this.createDate;
    }

    public String getDestUrl() {
        return this.destUrl;
    }

    public String getDestUrlType() {
        return this.destUrlType;
    }

    public String getSourceMac() {
        return this.sourceMac;
    }

    public String getSourceName() {
        return this.sourceName;
    }

    public void setCreateDate(long j10) {
        this.createDate = j10;
    }

    public void setDestUrl(String str) {
        this.destUrl = str;
    }

    public void setDestUrlType(String str) {
        this.destUrlType = str;
    }

    public void setSourceMac(String str) {
        this.sourceMac = str;
    }

    public void setSourceName(String str) {
        this.sourceName = str;
    }
}
