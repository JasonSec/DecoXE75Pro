package com.tplink.libtpnetwork.mesh.repository.bo.device;

import com.tplink.libtpnetwork.mesh.repository.bo.EnumNetworkWarningMsg;

public class DeviceWaringBean {
    private EnumNetworkWarningMsg msg;

    public EnumNetworkWarningMsg getMsg() {
        return this.msg;
    }

    public void setMsg(EnumNetworkWarningMsg enumNetworkWarningMsg) {
        this.msg = enumNetworkWarningMsg;
    }
}
