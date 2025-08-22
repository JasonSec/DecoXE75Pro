package com.tplink.libtpnetwork.mesh.repository.bo.negotiation;

import com.google.gson.annotations.SerializedName;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

public class EcoModeStatusBean {
    @SerializedName("eco_mode")
    String ecoMode;
    @SerializedName("wifi_schedule")
    String wifiSchedule;

    @Retention(RetentionPolicy.SOURCE)
    public @interface EcoModeStatus {
        public static final String OFF = "off";
        public static final String ON = "on";
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface WifiScheduleStatus {
        public static final String BAND24_OFF = "band24_off";
        public static final String BAND24_ON = "band24_on";
        public static final String INEFFECTIVE = "ineffective";
    }

    public String getEcoMode() {
        return this.ecoMode;
    }

    public String getWifiSchedule() {
        return this.wifiSchedule;
    }

    public void setEcoMode(String str) {
        this.ecoMode = str;
    }

    public void setWifiSchedule(String str) {
        this.wifiSchedule = str;
    }
}
