package com.tplink.tpm5.component.more.backhaul.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

public class BackhaulOptimizationBean {
    @SerializedName("band2_4")
    private OptimizationInfo band24;

    @Retention(RetentionPolicy.SOURCE)
    public @interface LinkMode {
        public static final String MODE_AUTO = "auto";
        public static final String MODE_WIRELESS_LINK_DOWN = "wireless_link_down";
        public static final String MODE_WIRELESS_LINK_UP = "wireless_link_up";
    }

    public static class OptimizationInfo {
        private String mode;

        public OptimizationInfo() {
        }

        public OptimizationInfo(String str) {
            this.mode = str;
        }

        public String getMode() {
            return this.mode;
        }

        public void setMode(String str) {
            this.mode = str;
        }
    }

    public BackhaulOptimizationBean() {
    }

    public BackhaulOptimizationBean(String str) {
        this.band24 = new OptimizationInfo(str);
    }

    public OptimizationInfo getBand24() {
        return this.band24;
    }

    public String getMode() {
        return this.band24.getMode();
    }

    public void setBand24(OptimizationInfo optimizationInfo) {
        this.band24 = optimizationInfo;
    }
}
