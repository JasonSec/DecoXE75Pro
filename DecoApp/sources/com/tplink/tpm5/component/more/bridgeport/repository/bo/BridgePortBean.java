package com.tplink.tpm5.component.more.bridgeport.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class BridgePortBean {
    @SerializedName("bridge_port")
    private Integer bridgePort;
    @SerializedName("port_list")
    private List<PortBean> portList;

    public static class PortBean implements Comparable<PortBean> {
        private Integer port;
        @SerializedName("ethernet_physical_speed")
        private Integer speed;

        public int compareTo(PortBean portBean) {
            Integer num = this.port;
            if (num != null) {
                return num.compareTo(portBean.getPort());
            }
            return -1;
        }

        public Integer getPort() {
            return this.port;
        }

        public Integer getSpeed() {
            return this.speed;
        }

        public void setPort(Integer num) {
            this.port = num;
        }

        public void setSpeed(Integer num) {
            this.speed = num;
        }
    }

    public BridgePortBean() {
    }

    public BridgePortBean(int i10) {
        this.bridgePort = Integer.valueOf(i10);
    }

    public Integer getBridgePort() {
        return this.bridgePort;
    }

    public List<PortBean> getPortList() {
        return this.portList;
    }

    public void setBridgePort(Integer num) {
        this.bridgePort = num;
    }

    public void setPortList(List<PortBean> list) {
        this.portList = list;
    }
}
