package com.tplink.libtpnetwork.mesh.repository.bo.device;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

public class DeviceEthPortInfo {
    @SerializedName("device_id")
    private String deviceId;
    @SerializedName("port_info")
    private List<EthPortInfoBean> portInfo;

    public static class EthPortInfoBean {
        @SerializedName("bit_error_rate")
        private Float bitErrorRate;
        private int port;
        @SerializedName("port_speed")
        private Integer portSpeed;
        @SerializedName("ports_status_info")
        private List<EthPortStatusBean> portsStatusList = new ArrayList();

        public Float getBitErrorRate() {
            return this.bitErrorRate;
        }

        public int getPort() {
            return this.port;
        }

        public Integer getPortSpeed() {
            return this.portSpeed;
        }

        public List<EthPortStatusBean> getPortsStatusList() {
            return this.portsStatusList;
        }

        public void setBitErrorRate(Float f10) {
            this.bitErrorRate = f10;
        }

        public void setPort(int i10) {
            this.port = i10;
        }

        public void setPortSpeed(Integer num) {
            this.portSpeed = num;
        }

        public void setPortsStatusList(List<EthPortStatusBean> list) {
            this.portsStatusList = list;
        }
    }

    public static class EthPortStatusBean {
        @SerializedName("status")
        private String portStatus;
        @SerializedName("type")
        private String portType;

        public String getPortStatus() {
            return this.portStatus;
        }

        public String getPortType() {
            return this.portType;
        }

        public void setPortStatus(String str) {
            this.portStatus = str;
        }

        public void setPortType(String str) {
            this.portType = str;
        }
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public List<EthPortInfoBean> getPortInfo() {
        return this.portInfo;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setPortInfo(List<EthPortInfoBean> list) {
        this.portInfo = list;
    }
}
