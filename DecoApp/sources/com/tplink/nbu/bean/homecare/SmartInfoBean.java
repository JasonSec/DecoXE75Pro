package com.tplink.nbu.bean.homecare;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class SmartInfoBean implements Serializable {
    private int count;
    @SerializedName(alternate = {"taskId"}, value = "sceneId")
    private String smartId;
    @SerializedName(alternate = {"taskName"}, value = "sceneName")
    private String smartName;

    public int getCount() {
        return this.count;
    }

    public String getSmartId() {
        return this.smartId;
    }

    public String getSmartName() {
        return this.smartName;
    }

    public void setCount(int i10) {
        this.count = i10;
    }

    public void setSmartId(String str) {
        this.smartId = str;
    }

    public void setSmartName(String str) {
        this.smartName = str;
    }
}
