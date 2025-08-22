package com.tplink.libtpnetwork.mesh.repository.bo.device.params;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

public class DeviceEthPortParam {
    @SerializedName("device_list")
    private List<DeviceIdParams> deviceIdList;

    public DeviceEthPortParam() {
    }

    public DeviceEthPortParam(List<String> list) {
        this.deviceIdList = new ArrayList();
        if (list != null) {
            for (String deviceIdParams : list) {
                this.deviceIdList.add(new DeviceIdParams(deviceIdParams));
            }
        }
    }

    public List<DeviceIdParams> getDeviceIdList() {
        return this.deviceIdList;
    }

    public void setDeviceIdList(List<DeviceIdParams> list) {
        this.deviceIdList = list;
    }
}
