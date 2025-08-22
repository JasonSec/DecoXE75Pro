package com.tplink.nbu.bean.homecare;

import java.io.Serializable;
import java.util.List;

public class DpiAppUsagesInfo implements Serializable {
    private List<Integer> elapsedTimeList;
    private int totalElapsedTime;
    private long totalTraffic;

    public List<Integer> getElapsedTimeList() {
        return this.elapsedTimeList;
    }

    public int getTotalElapsedTime() {
        return this.totalElapsedTime;
    }

    public long getTotalTraffic() {
        return this.totalTraffic;
    }

    public void setElapsedTimeList(List<Integer> list) {
        this.elapsedTimeList = list;
    }

    public void setTotalElapsedTime(int i10) {
        this.totalElapsedTime = i10;
    }

    public void setTotalTraffic(long j10) {
        this.totalTraffic = j10;
    }
}
