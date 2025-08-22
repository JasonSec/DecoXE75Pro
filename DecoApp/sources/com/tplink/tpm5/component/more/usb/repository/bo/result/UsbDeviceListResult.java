package com.tplink.tpm5.component.more.usb.repository.bo.result;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.usb.repository.bo.UsbDeviceBean;
import java.util.ArrayList;
import java.util.List;

public class UsbDeviceListResult {
    private String state;
    @SerializedName("usb_device_list")
    private List<UsbDeviceBean> usbDeviceList = new ArrayList();

    public String getState() {
        return this.state;
    }

    public List<UsbDeviceBean> getUsbDeviceList() {
        return this.usbDeviceList;
    }

    public void setState(String str) {
        this.state = str;
    }

    public void setUsbDeviceList(List<UsbDeviceBean> list) {
        this.usbDeviceList = list;
    }
}
