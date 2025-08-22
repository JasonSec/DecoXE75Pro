package com.tplink.tpm5.component.more.fixedwanport.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class FixedWanPortBean {
    @SerializedName("fixed_wan_port")
    private Integer fixedWanPort;
    @SerializedName("linked_port")
    private Integer linkedPort;
    @SerializedName("port_list")
    private List<PortBean> portList;
    @SerializedName("type")
    private String wanPortType;

    public static class PortBean {
        @SerializedName("is_iptv")
        private boolean isIPTV;
        private int port;
        @SerializedName("ethernet_physical_speed")
        private Integer speed;

        public int getPort() {
            return this.port;
        }

        public Integer getSpeed() {
            return this.speed;
        }

        public boolean isIPTV() {
            return this.isIPTV;
        }

        public void setIPTV(boolean z10) {
            this.isIPTV = z10;
        }

        public void setPort(int i10) {
            this.port = i10;
        }

        public void setSpeed(Integer num) {
            this.speed = num;
        }
    }

    public FixedWanPortBean() {
    }

    public FixedWanPortBean(int i10) {
        this.fixedWanPort = Integer.valueOf(i10);
    }

    public FixedWanPortBean(String str) {
        this.wanPortType = str;
    }

    public FixedWanPortBean(String str, int i10) {
        this.wanPortType = str;
        this.fixedWanPort = Integer.valueOf(i10);
    }

    public Integer getFixedWanPort() {
        return this.fixedWanPort;
    }

    public int getFixedWanPortValue() {
        Integer num = this.fixedWanPort;
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    public Integer getLinkedPort() {
        return this.linkedPort;
    }

    public int getLinkedPortValue() {
        Integer num = this.linkedPort;
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    public List<PortBean> getPortList() {
        return this.portList;
    }

    public String getWanPortType() {
        return this.wanPortType;
    }

    public void setFixedWanPort(Integer num) {
        this.fixedWanPort = num;
    }

    public void setLinkedPort(Integer num) {
        this.linkedPort = num;
    }

    public void setPortList(List<PortBean> list) {
        this.portList = list;
    }

    public void setWanPortType(String str) {
        this.wanPortType = str;
    }
}
