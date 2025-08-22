package com.tplink.nbu.bean.kidshield;

public class ProfileListParams {
    private String deviceId;
    private String groupId;
    private Paginator paginator;

    public ProfileListParams() {
    }

    public ProfileListParams(String str, String str2) {
        this.deviceId = str;
        this.groupId = str2;
    }

    public ProfileListParams(String str, String str2, Paginator paginator2) {
        this.deviceId = str;
        this.groupId = str2;
        this.paginator = paginator2;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public String getGroupId() {
        return this.groupId;
    }

    public Paginator getPaginator() {
        return this.paginator;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setGroupId(String str) {
        this.groupId = str;
    }

    public void setPaginator(Paginator paginator2) {
        this.paginator = paginator2;
    }
}
