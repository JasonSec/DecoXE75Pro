package com.tplink.tpm5.component.more.report.tm.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class AppWebsiteBean implements Serializable, Comparable<AppWebsiteBean> {
    @SerializedName("online_duration")
    private int onlineDuration;
    private String url;

    public int compareTo(AppWebsiteBean appWebsiteBean) {
        if (this.onlineDuration == appWebsiteBean.getOnlineDuration()) {
            return 0;
        }
        if (this.onlineDuration < 0) {
            return 1;
        }
        return (appWebsiteBean.getOnlineDuration() >= 0 && this.onlineDuration <= appWebsiteBean.getOnlineDuration()) ? 1 : -1;
    }

    public int getOnlineDuration() {
        return this.onlineDuration;
    }

    public String getUrl() {
        return this.url;
    }

    public void setOnlineDuration(int i10) {
        this.onlineDuration = i10;
    }

    public void setUrl(String str) {
        this.url = str;
    }
}
