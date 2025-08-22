package com.tplink.nbu.bean.homecare;

import java.io.Serializable;
import java.util.List;

public class ElapsedTimeInfo implements Serializable {
    private int totalElapsedTime;
    private List<Integer> weekDayList;
    private List<Integer> weekEndList;

    public int getElapsedTimeInfo() {
        return this.totalElapsedTime;
    }

    public List<Integer> getWeekDayList() {
        return this.weekDayList;
    }

    public List<Integer> getWeekEndList() {
        return this.weekEndList;
    }

    public void setElapsedTimeInfo(int i10) {
        this.totalElapsedTime = i10;
    }

    public void setWeekDayList(List<Integer> list) {
        this.weekDayList = list;
    }

    public void setWeekEndList(List<Integer> list) {
        this.weekEndList = list;
    }
}
