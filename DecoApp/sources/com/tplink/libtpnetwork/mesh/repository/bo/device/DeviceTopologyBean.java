package com.tplink.libtpnetwork.mesh.repository.bo.device;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;

public class DeviceTopologyBean implements Serializable {
    private static final long serialVersionUID = 5153321768502035866L;
    private Boolean auto;
    @SerializedName("backhaul_mode")
    private String backhaulMode;
    @SerializedName("device_id")
    private String deviceId;
    @SerializedName("plc_signal")
    private String plcSignal;
    @SerializedName("support_backhaul")
    private List<String> supportBackhaul;

    @Retention(RetentionPolicy.SOURCE)
    public @interface BackhaulMode {
        public static final String PLC = "plc";
        public static final String WIFI = "wifi";
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface PlcSignal {
        public static final String STRONG = "strong";
        public static final String WEAK = "weak";
    }

    public Boolean getAuto() {
        return this.auto;
    }

    public String getBackhaulMode() {
        return this.backhaulMode;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public String getPlcSignal() {
        return this.plcSignal;
    }

    public List<String> getSupportBackhaul() {
        return this.supportBackhaul;
    }

    public boolean isAuto() {
        return Boolean.TRUE.equals(this.auto);
    }

    public void setAuto(Boolean bool) {
        this.auto = bool;
    }

    public void setBackhaulMode(String str) {
        this.backhaulMode = str;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setPlcSignal(String str) {
        this.plcSignal = str;
    }

    public void setSupportBackhaul(List<String> list) {
        this.supportBackhaul = list;
    }
}
