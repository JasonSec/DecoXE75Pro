package com.tplink.apps.network.tapo.bean.quicksetup.params;

import java.io.Serializable;

public class PlugQuickSetupInfoParams implements Serializable {
    private LoginAccountParams account;
    private QuickSetupDeviceInfoBean info;
    private DeviceTimeParams time;

    public LoginAccountParams getAccount() {
        return this.account;
    }

    public QuickSetupDeviceInfoBean getInfo() {
        return this.info;
    }

    public DeviceTimeParams getTime() {
        return this.time;
    }

    public void setAccount(LoginAccountParams loginAccountParams) {
        this.account = loginAccountParams;
    }

    public void setInfo(QuickSetupDeviceInfoBean quickSetupDeviceInfoBean) {
        this.info = quickSetupDeviceInfoBean;
    }

    public void setTime(DeviceTimeParams deviceTimeParams) {
        this.time = deviceTimeParams;
    }
}
