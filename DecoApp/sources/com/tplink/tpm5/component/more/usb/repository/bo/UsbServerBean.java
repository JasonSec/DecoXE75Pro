package com.tplink.tpm5.component.more.usb.repository.bo;

import java.io.Serializable;

public class UsbServerBean implements Serializable {
    private String address;
    private boolean enable;
    private Integer port;

    public String getAddress() {
        return this.address;
    }

    public Integer getPort() {
        return this.port;
    }

    public boolean isEnable() {
        return this.enable;
    }

    public void merge(UsbServerBean usbServerBean) {
        if (usbServerBean != null) {
            this.enable = usbServerBean.enable;
            String str = usbServerBean.address;
            if (str != null) {
                this.address = str;
            }
            Integer num = usbServerBean.port;
            if (num != null) {
                this.port = num;
            }
        }
    }

    public void setAddress(String str) {
        this.address = str;
    }

    public void setEnable(boolean z10) {
        this.enable = z10;
    }

    public void setPort(Integer num) {
        this.port = num;
    }
}
