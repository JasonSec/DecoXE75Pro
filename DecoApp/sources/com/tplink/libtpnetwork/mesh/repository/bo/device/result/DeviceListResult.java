package com.tplink.libtpnetwork.mesh.repository.bo.device.result;

import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceWaringBean;
import com.tplink.libtpnetwork.mesh.repository.bo.device.TMPAgentBean;
import com.tplink.libtpnetwork.mesh.repository.bo.device.TMPDeviceBean;
import java.util.ArrayList;
import java.util.List;

public class DeviceListResult {
    @SerializedName("non_deco_device_list")
    private List<TMPAgentBean> agentList = new ArrayList();
    @SerializedName("device_list")
    private List<TMPDeviceBean> deviceList = new ArrayList();
    private List<DeviceWaringBean> warnings = new ArrayList();

    public DeviceListResult() {
    }

    public DeviceListResult(List<TMPDeviceBean> list) {
        this.deviceList = list;
    }

    public List<TMPAgentBean> getAgentList() {
        return this.agentList;
    }

    public List<TMPDeviceBean> getDeviceList() {
        return this.deviceList;
    }

    public List<DeviceWaringBean> getWarnings() {
        return this.warnings;
    }

    public void setAgentList(List<TMPAgentBean> list) {
        this.agentList = list;
    }

    public void setDeviceList(List<TMPDeviceBean> list) {
        this.deviceList = list;
    }

    public void setWarnings(List<DeviceWaringBean> list) {
        this.warnings = list;
    }
}
