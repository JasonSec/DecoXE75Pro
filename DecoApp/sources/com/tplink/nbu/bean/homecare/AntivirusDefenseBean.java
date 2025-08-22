package com.tplink.nbu.bean.homecare;

import java.io.Serializable;
import java.util.List;

public class AntivirusDefenseBean implements Serializable {
    private List<Integer> dailyCountList;
    private int lastTotalCount;
    private int totalCount;

    public List<Integer> getDailyCountList() {
        return this.dailyCountList;
    }

    public int getLastTotalCount() {
        return this.lastTotalCount;
    }

    public int getTotalCount() {
        return this.totalCount;
    }

    public void setDailyCountList(List<Integer> list) {
        this.dailyCountList = list;
    }

    public void setLastTotalCount(int i10) {
        this.lastTotalCount = i10;
    }

    public void setTotalCount(int i10) {
        this.totalCount = i10;
    }
}
