package com.tplink.tpm5.component.more.camerasecurity.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class TrafficInfoBean {
    private String date;
    @SerializedName("download_total_usage")
    private int downloadTotalUsage;
    @SerializedName("download_traffic_slot")
    private List<Integer> downloadTrafficSlot;
    @SerializedName("upload_total_usage")
    private int uploadTotalUsage;
    @SerializedName("upload_traffic_slot")
    private List<Integer> uploadTrafficSlot;

    public TrafficInfoBean() {
    }

    public TrafficInfoBean(String str, int i10, List<Integer> list, int i11, List<Integer> list2) {
        this.date = str;
        this.uploadTotalUsage = i10;
        this.uploadTrafficSlot = list;
        this.downloadTotalUsage = i11;
        this.downloadTrafficSlot = list2;
    }

    public String getDate() {
        return this.date;
    }

    public int getDownloadTotalUsage() {
        return this.downloadTotalUsage;
    }

    public List<Integer> getDownloadTrafficSlot() {
        return this.downloadTrafficSlot;
    }

    public int getUploadTotalUsage() {
        return this.uploadTotalUsage;
    }

    public List<Integer> getUploadTrafficSlot() {
        return this.uploadTrafficSlot;
    }

    public void setDate(String str) {
        this.date = str;
    }

    public void setDownloadTotalUsage(int i10) {
        this.downloadTotalUsage = i10;
    }

    public void setDownloadTrafficSlot(List<Integer> list) {
        this.downloadTrafficSlot = list;
    }

    public void setUploadTotalUsage(int i10) {
        this.uploadTotalUsage = i10;
    }

    public void setUploadTrafficSlot(List<Integer> list) {
        this.uploadTrafficSlot = list;
    }
}
