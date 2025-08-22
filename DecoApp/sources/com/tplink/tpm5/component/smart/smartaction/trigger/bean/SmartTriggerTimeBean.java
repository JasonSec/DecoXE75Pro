package com.tplink.tpm5.component.smart.smartaction.trigger.bean;

import java.io.Serializable;

public class SmartTriggerTimeBean implements Serializable {
    private int fromTime;
    private int repeatTime;
    private String repeatWeek;
    private String taskMode;
    private int toTime;
    private String triggerName;

    public SmartTriggerTimeBean() {
    }

    public SmartTriggerTimeBean(String str, int i10, int i11, int i12) {
        this.taskMode = str;
        this.fromTime = i10;
        this.toTime = i11;
        this.repeatTime = i12;
    }

    public int getFromTime() {
        return this.fromTime;
    }

    public int getRepeatTime() {
        return this.repeatTime;
    }

    public String getRepeatWeek() {
        return this.repeatWeek;
    }

    public String getTaskMode() {
        return this.taskMode;
    }

    public int getToTime() {
        return this.toTime;
    }

    public String getTriggerName() {
        return this.triggerName;
    }

    public void setFromTime(int i10) {
        this.fromTime = i10;
    }

    public void setRepeatTime(int i10) {
        this.repeatTime = i10;
    }

    public void setRepeatWeek(String str) {
        this.repeatWeek = str;
    }

    public void setTaskMode(String str) {
        this.taskMode = str;
    }

    public void setToTime(int i10) {
        this.toTime = i10;
    }

    public void setTriggerName(String str) {
        this.triggerName = str;
    }
}
