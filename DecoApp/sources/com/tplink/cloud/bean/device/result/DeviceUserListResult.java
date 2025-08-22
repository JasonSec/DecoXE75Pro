package com.tplink.cloud.bean.device.result;

import java.util.List;

public class DeviceUserListResult {
    private int margin;
    private List<DeviceUserInfoResult> userList;

    public int getMargin() {
        return this.margin;
    }

    public List<DeviceUserInfoResult> getUserList() {
        return this.userList;
    }

    public void setMargin(int i10) {
        this.margin = i10;
    }

    public void setUserList(List<DeviceUserInfoResult> list) {
        this.userList = list;
    }
}
