package com.tplink.tpm5.component.analysis.bean;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import rd.b;

public class RatingPushAnalysisBean {
    private String attitude;
    @SerializedName("device_model")
    private String deviceModel;
    private String function;
    private boolean isPurchased;
    @SerializedName("selected_options")
    private List<String> options;
    private Integer rate;
    private String suggestions;
    private String type;

    public RatingPushAnalysisBean(boolean z10, String str, String str2, String str3) {
        this.isPurchased = z10;
        this.function = str;
        this.type = str2;
        this.deviceModel = str3;
    }

    public RatingPushAnalysisBean(boolean z10, String str, String str2, String str3, Integer num, String str4, List<String> list, String str5) {
        this.isPurchased = z10;
        this.function = str;
        this.type = str2;
        this.deviceModel = str3;
        this.rate = num;
        this.attitude = str4;
        this.options = list;
        this.suggestions = str5;
    }

    public String getAttitude() {
        return this.attitude;
    }

    public String getDeviceModel() {
        return this.deviceModel;
    }

    public String getFunction() {
        return this.function;
    }

    public List<String> getOptions() {
        return this.options;
    }

    public Integer getRate() {
        return this.rate;
    }

    public String getSuggestions() {
        return this.suggestions;
    }

    public String getType() {
        return this.type;
    }

    public boolean isPurchased() {
        return this.isPurchased;
    }

    public void setAttitude(String str) {
        this.attitude = str;
    }

    public void setDeviceModel(String str) {
        this.deviceModel = str;
    }

    public void setFunction(String str) {
        this.function = str;
    }

    public void setOptions(List<String> list) {
        this.options = list;
    }

    public void setPurchased(boolean z10) {
        this.isPurchased = z10;
    }

    public void setRate(Integer num) {
        this.rate = num;
    }

    public void setSuggestions(String str) {
        this.suggestions = str;
    }

    public void setType(String str) {
        this.type = str;
    }

    public String toString() {
        return b.a().z(this);
    }
}
