package com.tplink.libtpnetwork.cloud.basic.device;

import com.tplink.cloud.bean.device.result.DeviceOwnerInfoResult;
import java.io.Serializable;

public class TCDeviceOwnerInfoBean implements Serializable {
    private String avatarUrl;
    private long bindingTime;
    private String cloudUserName;
    private String nickname;

    public TCDeviceOwnerInfoBean() {
    }

    public TCDeviceOwnerInfoBean(DeviceOwnerInfoResult deviceOwnerInfoResult) {
        this.cloudUserName = deviceOwnerInfoResult.getCloudUserName();
        this.nickname = deviceOwnerInfoResult.getNickname();
        this.bindingTime = deviceOwnerInfoResult.getBindingTime();
        this.avatarUrl = deviceOwnerInfoResult.getAvatarUrl();
    }

    public TCDeviceOwnerInfoBean(String str, String str2, long j10, String str3) {
        this.cloudUserName = str;
        this.nickname = str2;
        this.bindingTime = j10;
        this.avatarUrl = str3;
    }

    public String getAvatarUrl() {
        return this.avatarUrl;
    }

    public long getBindingTime() {
        return this.bindingTime;
    }

    public String getCloudUserName() {
        return this.cloudUserName;
    }

    public String getNickname() {
        return this.nickname;
    }

    public void setAvatarUrl(String str) {
        this.avatarUrl = str;
    }

    public void setBindingTime(long j10) {
        this.bindingTime = j10;
    }

    public void setCloudUserName(String str) {
        this.cloudUserName = str;
    }

    public void setNickname(String str) {
        this.nickname = str;
    }
}
