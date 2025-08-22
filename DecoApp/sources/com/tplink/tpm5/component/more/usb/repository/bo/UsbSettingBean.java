package com.tplink.tpm5.component.more.usb.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import java.util.List;

public class UsbSettingBean {
    private AuthenticationBean authentication;
    @SerializedName("server_list")
    private List<UsbServerInfoBean> serverList;

    public UsbSettingBean() {
    }

    public UsbSettingBean(AuthenticationBean authenticationBean) {
        this.authentication = authenticationBean;
    }

    public UsbSettingBean(List<UsbServerInfoBean> list) {
        this.serverList = list;
    }

    public AuthenticationBean getAuthenticationBean() {
        return this.authentication;
    }

    public List<UsbServerInfoBean> getServerList() {
        return this.serverList;
    }

    public void merge(UsbSettingBean usbSettingBean) {
        if (usbSettingBean != null) {
            AuthenticationBean authenticationBean = this.authentication;
            if (authenticationBean != null) {
                authenticationBean.merge(usbSettingBean.authentication);
            } else {
                this.authentication = usbSettingBean.authentication;
            }
            List<UsbServerInfoBean> list = usbSettingBean.serverList;
            if (list != null && !list.isEmpty()) {
                HashMap hashMap = new HashMap(getServerList().size());
                for (UsbServerInfoBean next : getServerList()) {
                    hashMap.put(next.getDeviceId(), next);
                }
                for (UsbServerInfoBean next2 : usbSettingBean.getServerList()) {
                    UsbServerInfoBean usbServerInfoBean = (UsbServerInfoBean) hashMap.get(next2.getDeviceId());
                    if (usbServerInfoBean != null) {
                        usbServerInfoBean.merge(next2);
                    }
                }
            }
        }
    }

    public void setAuthenticationBean(AuthenticationBean authenticationBean) {
        this.authentication = authenticationBean;
    }

    public void setServerList(List<UsbServerInfoBean> list) {
        this.serverList = list;
    }
}
