package com.tplink.tpm5.component.more.voip.scaffold.repository.bo;

import com.google.gson.annotations.SerializedName;

public class DndBean {
    private boolean enable;
    @SerializedName("weekday_enable")
    private Boolean weekdayEnable;
    @SerializedName("weekday_time_begin")
    private Integer weekdayTimeBegin;
    @SerializedName("weekday_time_end")
    private Integer weekdayTimeEnd;
    private Byte weekdays;
    @SerializedName("weekend_enable")
    private Boolean weekendEnable;
    @SerializedName("weekend_time_begin")
    private Integer weekendTimeBegin;
    @SerializedName("weekend_time_end")
    private Integer weekendTimeEnd;
    private Byte weekends;

    public DndBean() {
    }

    public DndBean(boolean z10, boolean z11, boolean z12, int i10, int i11, int i12, int i13, byte b10, byte b11) {
        this.enable = z10;
        this.weekdayEnable = Boolean.valueOf(z11);
        this.weekendEnable = Boolean.valueOf(z12);
        this.weekdayTimeBegin = Integer.valueOf(i10);
        this.weekdayTimeEnd = Integer.valueOf(i11);
        this.weekendTimeBegin = Integer.valueOf(i12);
        this.weekendTimeEnd = Integer.valueOf(i13);
        this.weekdays = Byte.valueOf(b10);
        this.weekends = Byte.valueOf(b11);
    }

    public Boolean getWeekdayEnable() {
        return this.weekdayEnable;
    }

    public Integer getWeekdayTimeBegin() {
        return this.weekdayTimeBegin;
    }

    public Integer getWeekdayTimeEnd() {
        return this.weekdayTimeEnd;
    }

    public Byte getWeekdays() {
        return this.weekdays;
    }

    public Boolean getWeekendEnable() {
        return this.weekendEnable;
    }

    public Integer getWeekendTimeBegin() {
        return this.weekendTimeBegin;
    }

    public Integer getWeekendTimeEnd() {
        return this.weekendTimeEnd;
    }

    public Byte getWeekends() {
        return this.weekends;
    }

    public boolean isEnable() {
        return this.enable;
    }

    public void setEnable(boolean z10) {
        this.enable = z10;
    }

    public void setWeekdayEnable(Boolean bool) {
        this.weekdayEnable = bool;
    }

    public void setWeekdayTimeBegin(Integer num) {
        this.weekdayTimeBegin = num;
    }

    public void setWeekdayTimeEnd(Integer num) {
        this.weekdayTimeEnd = num;
    }

    public void setWeekdays(Byte b10) {
        this.weekdays = b10;
    }

    public void setWeekendEnable(Boolean bool) {
        this.weekendEnable = bool;
    }

    public void setWeekendTimeBegin(Integer num) {
        this.weekendTimeBegin = num;
    }

    public void setWeekendTimeEnd(Integer num) {
        this.weekendTimeEnd = num;
    }

    public void setWeekends(Byte b10) {
        this.weekends = b10;
    }
}
