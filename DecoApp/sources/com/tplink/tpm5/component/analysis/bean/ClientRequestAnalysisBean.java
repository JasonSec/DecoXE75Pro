package com.tplink.tpm5.component.analysis.bean;

import androidx.annotation.NonNull;
import com.google.gson.annotations.SerializedName;
import com.tplink.apps.network.manager.model.GenericDevice;
import java.util.ArrayList;
import java.util.List;
import ld.b;

public class ClientRequestAnalysisBean {
    @SerializedName("client_count")
    private ClientInfoBean clients;
    @SerializedName("fap_device")
    private DeviceItemBean fapDevice;
    @SerializedName("re_device_list")
    private List<DeviceItemBean> reDeviceList = new ArrayList();
    private String trigger;

    private static class DeviceItemBean {
        @SerializedName("device_model")
        private String deviceModel;
        private Boolean online;
        @SerializedName("software_ver")
        private String softwareVer;

        public DeviceItemBean(String str, String str2) {
            this.deviceModel = str;
            this.softwareVer = str2;
        }

        public DeviceItemBean(String str, String str2, Boolean bool) {
            this.deviceModel = str;
            this.softwareVer = str2;
            this.online = bool;
        }

        public String getDeviceModel() {
            return this.deviceModel;
        }

        public Boolean getOnline() {
            return this.online;
        }

        public String getSoftwareVer() {
            return this.softwareVer;
        }

        public void setDeviceModel(String str) {
            this.deviceModel = str;
        }

        public void setOnline(Boolean bool) {
            this.online = bool;
        }

        public void setSoftwareVer(String str) {
            this.softwareVer = str;
        }
    }

    public ClientRequestAnalysisBean(boolean z10, ClientInfoBean clientInfoBean) {
        this.trigger = z10 ? "automatically" : OcrAnalysisBean.MANUALLY;
        this.clients = clientInfoBean;
    }

    public ClientInfoBean getClients() {
        return this.clients;
    }

    public DeviceItemBean getFapDevice() {
        return this.fapDevice;
    }

    public List<DeviceItemBean> getReDeviceList() {
        return this.reDeviceList;
    }

    public String getTrigger() {
        return this.trigger;
    }

    public void initDeviceInfo(List<GenericDevice> list) {
        if (list != null && !list.isEmpty()) {
            for (GenericDevice next : list) {
                if (next.isMasterDevice()) {
                    this.fapDevice = new DeviceItemBean(next.getDeviceModel(), next.getFirmwareVersion());
                } else {
                    this.reDeviceList.add(new DeviceItemBean(next.getDeviceModel(), next.getFirmwareVersion(), Boolean.valueOf(b.s0(next))));
                }
            }
        }
    }

    public void setClients(ClientInfoBean clientInfoBean) {
        this.clients = clientInfoBean;
    }

    public void setFapDevice(DeviceItemBean deviceItemBean) {
        this.fapDevice = deviceItemBean;
    }

    public void setReDeviceList(List<DeviceItemBean> list) {
        this.reDeviceList = list;
    }

    public void setTrigger(String str) {
        this.trigger = str;
    }

    @NonNull
    public String toString() {
        return rd.b.a().z(this);
    }
}
