package com.tplink.libtpnetwork.mesh.repository.bo;

import com.tplink.nbu.bean.kidshield.TerminalInfoBean;

public enum EnumDeviceInetStatus {
    DEVICE_INET_STATUS_ONLINE(0, TerminalInfoBean.OnlineStatus.ONLINE),
    DEVICE_INET_STATUS_OFFLINE(1, TerminalInfoBean.OnlineStatus.OFFLINE);
    
    private String name;
    private int value;

    private EnumDeviceInetStatus(int i10, String str) {
        this.value = i10;
        this.name = str;
    }

    public String getName() {
        return this.name;
    }

    public int getValue() {
        return this.value;
    }
}
