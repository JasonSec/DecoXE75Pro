package com.tplink.tpm5.component.more.trafficusage.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

public class AppCategoryTrafficUsageBean {
    @SerializedName("app_id")
    private String appId;
    @SerializedName("category_id")
    private String categoryId;
    @SerializedName("traffic_usage_download")
    private long trafficUsageDownload;
    @SerializedName("traffic_usage_upload")
    private long trafficUsageUpload;
    @SerializedName("traffic_used_list_download")
    private List<Long> trafficUsedListDownload;
    @SerializedName("traffic_used_list_upload")
    private List<Long> trafficUsedListUpload;

    public AppCategoryTrafficUsageBean() {
        this.trafficUsedListDownload = new ArrayList();
        this.trafficUsedListUpload = new ArrayList();
    }

    public AppCategoryTrafficUsageBean(String str, String str2, long j10, long j11, List<Long> list, List<Long> list2) {
        this.appId = str;
        this.categoryId = str2;
        this.trafficUsageDownload = j10;
        this.trafficUsageUpload = j11;
        this.trafficUsedListDownload = list;
        this.trafficUsedListUpload = list2;
    }

    public String getAppId() {
        return this.appId;
    }

    public String getCategoryId() {
        return this.categoryId;
    }

    public long getTrafficUsageDownload() {
        return this.trafficUsageDownload;
    }

    public long getTrafficUsageUpload() {
        return this.trafficUsageUpload;
    }

    public List<Long> getTrafficUsedListDownload() {
        return this.trafficUsedListDownload;
    }

    public List<Long> getTrafficUsedListUpload() {
        return this.trafficUsedListUpload;
    }

    public AppCategoryTrafficUsageBean mergeDay(AppCategoryTrafficUsageBean appCategoryTrafficUsageBean, int i10) {
        List<Long> list;
        long j10;
        List<Long> list2;
        Long l10;
        AppCategoryTrafficUsageBean appCategoryTrafficUsageBean2 = new AppCategoryTrafficUsageBean();
        appCategoryTrafficUsageBean2.appId = this.appId;
        appCategoryTrafficUsageBean2.categoryId = this.categoryId;
        appCategoryTrafficUsageBean2.trafficUsageDownload = this.trafficUsageDownload + appCategoryTrafficUsageBean.trafficUsageDownload;
        appCategoryTrafficUsageBean2.trafficUsageUpload = this.trafficUsageUpload + appCategoryTrafficUsageBean.trafficUsageUpload;
        for (int i11 = 0; i11 < 7; i11++) {
            int i12 = i10 - 1;
            long j11 = 0;
            if (i11 == i12) {
                list = appCategoryTrafficUsageBean2.trafficUsedListDownload;
                j10 = Long.valueOf(appCategoryTrafficUsageBean.trafficUsageDownload);
            } else if (i11 + 1 < this.trafficUsedListDownload.size()) {
                list = appCategoryTrafficUsageBean2.trafficUsedListDownload;
                j10 = this.trafficUsedListDownload.get(i11);
            } else {
                list = appCategoryTrafficUsageBean2.trafficUsedListDownload;
                j10 = 0L;
            }
            list.add(j10);
            if (i11 == i12) {
                list2 = appCategoryTrafficUsageBean2.trafficUsedListUpload;
                j11 = appCategoryTrafficUsageBean.trafficUsageUpload;
            } else if (i11 + 1 < this.trafficUsedListUpload.size()) {
                list2 = appCategoryTrafficUsageBean2.trafficUsedListUpload;
                l10 = this.trafficUsedListUpload.get(i11);
                list2.add(l10);
            } else {
                list2 = appCategoryTrafficUsageBean2.trafficUsedListUpload;
            }
            l10 = Long.valueOf(j11);
            list2.add(l10);
        }
        return appCategoryTrafficUsageBean2;
    }

    public void setAppId(String str) {
        this.appId = str;
    }

    public void setCategoryId(String str) {
        this.categoryId = str;
    }

    public void setTrafficUsageDownload(long j10) {
        this.trafficUsageDownload = j10;
    }

    public void setTrafficUsageUpload(long j10) {
        this.trafficUsageUpload = j10;
    }

    public void setTrafficUsedListDownload(List<Long> list) {
        this.trafficUsedListDownload = list;
    }

    public void setTrafficUsedListUpload(List<Long> list) {
        this.trafficUsedListUpload = list;
    }
}
