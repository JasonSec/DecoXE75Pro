package com.tplink.nbu.bean.provider;

public class SpeedTestProfile {
    private Integer downloadConnections;
    private Integer downloadTestDuration;
    private String downloadUrl;
    private String name;
    private String ooklaUrl;
    private String pingUrl;
    private Integer uploadConnections;
    private Integer uploadDscp;
    private Integer uploadFileLength;
    private Integer uploadPriority;
    private Integer uploadTestDuration;
    private String uploadUrl;

    public Integer getDownloadConnections() {
        return this.downloadConnections;
    }

    public Integer getDownloadTestDuration() {
        return this.downloadTestDuration;
    }

    public String getDownloadUrl() {
        return this.downloadUrl;
    }

    public String getName() {
        return this.name;
    }

    public String getOoklaUrl() {
        return this.ooklaUrl;
    }

    public String getPingUrl() {
        return this.pingUrl;
    }

    public Integer getUploadConnections() {
        return this.uploadConnections;
    }

    public Integer getUploadDscp() {
        return this.uploadDscp;
    }

    public Integer getUploadFileLength() {
        return this.uploadFileLength;
    }

    public Integer getUploadPriority() {
        return this.uploadPriority;
    }

    public Integer getUploadTestDuration() {
        return this.uploadTestDuration;
    }

    public String getUploadUrl() {
        return this.uploadUrl;
    }

    public void setDownloadConnections(Integer num) {
        this.downloadConnections = num;
    }

    public void setDownloadTestDuration(Integer num) {
        this.downloadTestDuration = num;
    }

    public void setDownloadUrl(String str) {
        this.downloadUrl = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setOoklaUrl(String str) {
        this.ooklaUrl = str;
    }

    public void setPingUrl(String str) {
        this.pingUrl = str;
    }

    public void setUploadConnections(Integer num) {
        this.uploadConnections = num;
    }

    public void setUploadDscp(Integer num) {
        this.uploadDscp = num;
    }

    public void setUploadFileLength(Integer num) {
        this.uploadFileLength = num;
    }

    public void setUploadPriority(Integer num) {
        this.uploadPriority = num;
    }

    public void setUploadTestDuration(Integer num) {
        this.uploadTestDuration = num;
    }

    public void setUploadUrl(String str) {
        this.uploadUrl = str;
    }
}
