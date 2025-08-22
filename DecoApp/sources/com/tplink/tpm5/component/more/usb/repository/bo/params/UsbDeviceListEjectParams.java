package com.tplink.tpm5.component.more.usb.repository.bo.params;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class UsbDeviceListEjectParams {
    @SerializedName("usb_device_ids")
    private List<UsbEjectParamsBean> usbDeviceIds;

    public static class UsbEjectParamsBean {
        @SerializedName("device_id")
        private String deviceId;

        /* renamed from: id  reason: collision with root package name */
        private String f65644id;

        public UsbEjectParamsBean() {
        }

        public UsbEjectParamsBean(String str, String str2) {
            this.f65644id = str;
            this.deviceId = str2;
        }

        public String getDeviceId() {
            return this.deviceId;
        }

        public String getId() {
            return this.f65644id;
        }

        public void setDeviceId(String str) {
            this.deviceId = str;
        }

        public void setId(String str) {
            this.f65644id = str;
        }
    }

    public UsbDeviceListEjectParams() {
    }

    public UsbDeviceListEjectParams(List<UsbEjectParamsBean> list) {
        this.usbDeviceIds = list;
    }

    public List<UsbEjectParamsBean> getUsbDeviceIds() {
        return this.usbDeviceIds;
    }

    public void setUsbDeviceIds(List<UsbEjectParamsBean> list) {
        this.usbDeviceIds = list;
    }
}
