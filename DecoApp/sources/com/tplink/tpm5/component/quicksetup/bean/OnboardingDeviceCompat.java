package com.tplink.tpm5.component.quicksetup.bean;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;

public class OnboardingDeviceCompat {
    @SerializedName("device_ssid_map")
    private Map<String, List<String>> deviceSsidMap;

    public Map<String, List<String>> getDeviceSsidMap() {
        return this.deviceSsidMap;
    }

    public void setDeviceSsidMap(Map<String, List<String>> map) {
        this.deviceSsidMap = map;
    }
}
