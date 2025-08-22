package com.tplink.tpm5.component.more.portforwarding.repository.bo.result;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.portforwarding.repository.bo.PortForwardingBean;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class PortForwardingListResult implements Serializable {
    @SerializedName("port_forwarding_list_max_count")
    private int maxCount = 16;
    @SerializedName("port_forwarding_list")
    private List<PortForwardingBean> portForwardingList = new ArrayList();

    public void addPortForwardingItem(PortForwardingBean portForwardingBean) {
        this.portForwardingList.add(portForwardingBean);
    }

    public int getMaxCount() {
        return this.maxCount;
    }

    public List<PortForwardingBean> getPortForwardingList() {
        return this.portForwardingList;
    }

    public void modifyPortForwardingItem(PortForwardingBean portForwardingBean) {
        for (PortForwardingBean next : this.portForwardingList) {
            if (next.getPortForwardingId().equals(portForwardingBean.getPortForwardingId())) {
                next.setServiceType(portForwardingBean.getServiceType());
                next.setServiceName(portForwardingBean.getServiceName());
                next.setExternalIp(portForwardingBean.getExternalIp());
                next.setExternalPort(portForwardingBean.getExternalPort());
                next.setInternalIp(portForwardingBean.getInternalIp());
                next.setInternalPort(portForwardingBean.getInternalPort());
                next.setProtocol(portForwardingBean.getProtocol());
                next.setExternalSubnet(portForwardingBean.getExternalSubnet());
                return;
            }
        }
    }

    public void removePortForwardingItem(String str) {
        for (PortForwardingBean next : this.portForwardingList) {
            if (next.getPortForwardingId().equals(str)) {
                this.portForwardingList.remove(next);
                return;
            }
        }
    }

    public void setMaxCount(int i10) {
        this.maxCount = i10;
    }

    public void setPortForwardingList(List<PortForwardingBean> list) {
        this.portForwardingList = list;
    }
}
