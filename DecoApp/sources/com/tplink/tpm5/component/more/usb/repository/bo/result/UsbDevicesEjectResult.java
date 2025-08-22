package com.tplink.tpm5.component.more.usb.repository.bo.result;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.usb.repository.bo.params.UsbDeviceListEjectParams;
import java.util.ArrayList;
import java.util.List;

public class UsbDevicesEjectResult {
    @SerializedName("usb")
    private List<UsbDeviceEjectBean> usbDeviceEjectErrorList;

    public static class UsbDeviceEjectBean {
        @SerializedName("device_id")
        private String deviceId;
        @SerializedName("error_code")
        private int ejectErrorCode;

        /* renamed from: id  reason: collision with root package name */
        private String f65645id;

        public UsbDeviceEjectBean() {
        }

        public UsbDeviceEjectBean(String str, int i10) {
            this.f65645id = str;
            this.ejectErrorCode = i10;
        }

        public UsbDeviceEjectBean(String str, String str2, int i10) {
            this.f65645id = str;
            this.ejectErrorCode = i10;
            this.deviceId = str2;
        }

        public String getDeviceId() {
            return this.deviceId;
        }

        public int getEjectErrorCode() {
            return this.ejectErrorCode;
        }

        public String getId() {
            return this.f65645id;
        }

        public void setDeviceId(String str) {
            this.deviceId = str;
        }

        public void setEjectErrorCode(int i10) {
            this.ejectErrorCode = i10;
        }

        public void setId(String str) {
            this.f65645id = str;
        }
    }

    public UsbDevicesEjectResult() {
    }

    public UsbDevicesEjectResult(List<String> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (String usbDeviceEjectBean : list) {
            arrayList.add(new UsbDeviceEjectBean(usbDeviceEjectBean, 0));
        }
        this.usbDeviceEjectErrorList = arrayList;
    }

    public UsbDevicesEjectResult(UsbDeviceListEjectParams.UsbEjectParamsBean[] usbEjectParamsBeanArr) {
        ArrayList arrayList = new ArrayList(usbEjectParamsBeanArr.length);
        for (UsbDeviceListEjectParams.UsbEjectParamsBean usbEjectParamsBean : usbEjectParamsBeanArr) {
            arrayList.add(new UsbDeviceEjectBean(usbEjectParamsBean.getId(), usbEjectParamsBean.getDeviceId(), 0));
        }
        this.usbDeviceEjectErrorList = arrayList;
    }

    public List<UsbDeviceEjectBean> getUsbDeviceEjectErrorList() {
        return this.usbDeviceEjectErrorList;
    }

    public void setUsbDeviceEjectErrorList(List<UsbDeviceEjectBean> list) {
        this.usbDeviceEjectErrorList = list;
    }
}
