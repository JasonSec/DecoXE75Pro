package com.tplink.tpm5.component.more.rebootschedule.repository.bo;

import java.io.Serializable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

public class RebootScheduleBean implements Serializable {
    private boolean enable;
    private ScheduleSetting setting;

    @Retention(RetentionPolicy.SOURCE)
    public @interface RepeatMode {
        public static final String EVERY_DAY = "every_day";
        public static final String EVERY_WEEK = "every_week";
    }

    public static class ScheduleSetting {
        private Integer day;
        private String mode;
        private int time;

        public Integer getDay() {
            return this.day;
        }

        public String getMode() {
            return this.mode;
        }

        public int getTime() {
            return this.time;
        }

        public void setDay(Integer num) {
            this.day = num;
        }

        public void setMode(String str) {
            this.mode = str;
        }

        public void setTime(int i10) {
            this.time = i10;
        }
    }

    public ScheduleSetting getSetting() {
        return this.setting;
    }

    public boolean isEnable() {
        return this.enable;
    }

    public void setEnable(boolean z10) {
        this.enable = z10;
    }

    public void setSetting(ScheduleSetting scheduleSetting) {
        this.setting = scheduleSetting;
    }
}
