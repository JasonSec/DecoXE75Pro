package com.tplink.tpm5.component.more.usb.repository.bo.params;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class UsbDevicesEjectParams {
    @SerializedName("usb_device_ids")
    private List<String> usbDeviceIds;

    public UsbDevicesEjectParams() {
    }

    public UsbDevicesEjectParams(List<String> list) {
        this.usbDeviceIds = list;
    }

    public List<String> getUsbDeviceIds() {
        return this.usbDeviceIds;
    }

    public void setUsbDeviceIds(List<String> list) {
        this.usbDeviceIds = list;
    }
}
