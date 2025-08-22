package com.tplink.apps.feature.parentalcontrols.athome.bean;

import java.io.Serializable;

public class InsightsDateBean implements Serializable {
    private String dateMode;
    private int month;
    private long selectDay;
    private long selectMonth;
    private long selectWeekEnd;
    private long selectWeekStart;
    private int year;

    public InsightsDateBean() {
    }

    public InsightsDateBean(String str, long j10, long j11, long j12, long j13) {
        this.dateMode = str;
        this.selectDay = j10;
        this.selectWeekStart = j11;
        this.selectWeekEnd = j12;
        this.selectMonth = j13;
    }

    public String getDateMode() {
        return this.dateMode;
    }

    public int getMonth() {
        return this.month;
    }

    public long getSelectDay() {
        return this.selectDay;
    }

    public long getSelectMonth() {
        return this.selectMonth;
    }

    public long getSelectWeekEnd() {
        return this.selectWeekEnd;
    }

    public long getSelectWeekStart() {
        return this.selectWeekStart;
    }

    public int getYear() {
        return this.year;
    }

    public void merge(InsightsDateBean insightsDateBean) {
        this.dateMode = insightsDateBean.dateMode;
        this.selectDay = insightsDateBean.selectDay;
        this.selectWeekStart = insightsDateBean.selectWeekStart;
        this.selectWeekEnd = insightsDateBean.selectWeekEnd;
        this.selectMonth = insightsDateBean.selectMonth;
        this.year = insightsDateBean.year;
        this.month = insightsDateBean.month;
    }

    public void setDateMode(String str) {
        this.dateMode = str;
    }

    public void setMonth(int i10) {
        this.month = i10;
    }

    public void setSelectDay(long j10) {
        this.selectDay = j10;
    }

    public void setSelectMonth(long j10) {
        this.selectMonth = j10;
    }

    public void setSelectWeekEnd(long j10) {
        this.selectWeekEnd = j10;
    }

    public void setSelectWeekStart(long j10) {
        this.selectWeekStart = j10;
    }

    public void setYear(int i10) {
        this.year = i10;
    }
}
