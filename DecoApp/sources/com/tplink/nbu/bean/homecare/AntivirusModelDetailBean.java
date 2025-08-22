package com.tplink.nbu.bean.homecare;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

public class AntivirusModelDetailBean {
    private int countInRecent7days;
    @SerializedName("enabled")
    private boolean enable;
    private List<Integer> securityEvents = new ArrayList();
    private int total;

    public int getCountInRecent7days() {
        return this.countInRecent7days;
    }

    public List<Integer> getSecurityEvents() {
        return this.securityEvents;
    }

    public int getTotal() {
        return this.total;
    }

    public boolean isEnable() {
        return this.enable;
    }

    public void setCountInRecent7days(int i10) {
        this.countInRecent7days = i10;
    }

    public void setEnable(boolean z10) {
        this.enable = z10;
    }

    public void setSecurityEvents(List<Integer> list) {
        this.securityEvents = list;
    }

    public void setTotal(int i10) {
        this.total = i10;
    }
}
