package com.tplink.tpm5.component.more.usb.repository.bo.result;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

public class TimeMachineSettingResult {
    @SerializedName("failed_device_id_list")
    private List<String> failedDeviceIdList = new ArrayList();

    public List<String> getFailedDeviceIdList() {
        return this.failedDeviceIdList;
    }

    public void setFailedDeviceIdList(List<String> list) {
        this.failedDeviceIdList = list;
    }
}
