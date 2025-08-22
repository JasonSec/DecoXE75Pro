package com.tplink.nbu.bean.notification;

import java.util.List;

public class NotificationFeatureBatchResult {
    private List<NotificationDeviceBean> deviceList;

    public List<NotificationDeviceBean> getDeviceList() {
        return this.deviceList;
    }

    public void setDeviceList(List<NotificationDeviceBean> list) {
        this.deviceList = list;
    }
}
