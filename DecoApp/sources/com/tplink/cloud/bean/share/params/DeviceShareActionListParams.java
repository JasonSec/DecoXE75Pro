package com.tplink.cloud.bean.share.params;

import java.util.List;

public class DeviceShareActionListParams {
    private List<DeviceShareActionParams> shareList;

    public DeviceShareActionListParams() {
    }

    public DeviceShareActionListParams(List<DeviceShareActionParams> list) {
        this.shareList = list;
    }

    public List<DeviceShareActionParams> getShareList() {
        return this.shareList;
    }

    public void setShareList(List<DeviceShareActionParams> list) {
        this.shareList = list;
    }
}
