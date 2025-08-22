package com.tplink.tpm5.component.analysis.repository.bo.result;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class DeviceResourceAnalysisListResult {
    @SerializedName("device_resource_list")
    private List<DeviceResourceAnalysisResult> deviceResourceList;

    public List<DeviceResourceAnalysisResult> getDeviceResourceList() {
        return this.deviceResourceList;
    }

    public void setDeviceResourceList(List<DeviceResourceAnalysisResult> list) {
        this.deviceResourceList = list;
    }
}
