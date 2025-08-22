package com.tplink.apps.network.tapo.bean.quicksetup.params;

import com.google.gson.annotations.SerializedName;

public class TimeZoneBean {
    @SerializedName("set_timezone")
    private TimeZoneInfoBean setTimeZone;

    public static class TimeZoneInfoBean {
        private Integer hour;
        private Integer index;
        private Integer mday;
        private Integer min;
        private Integer month;
        private Integer sec;
        private Integer year;

        public TimeZoneInfoBean() {
        }

        public TimeZoneInfoBean(Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7) {
            this.index = num;
            this.year = num2;
            this.month = num3;
            this.mday = num4;
            this.hour = num5;
            this.min = num6;
            this.sec = num7;
        }

        public Integer getHour() {
            return this.hour;
        }

        public Integer getIndex() {
            return this.index;
        }

        public Integer getMday() {
            return this.mday;
        }

        public Integer getMin() {
            return this.min;
        }

        public Integer getMonth() {
            return this.month;
        }

        public Integer getSec() {
            return this.sec;
        }

        public Integer getYear() {
            return this.year;
        }

        public void setHour(Integer num) {
            this.hour = num;
        }

        public void setIndex(Integer num) {
            this.index = num;
        }

        public void setMday(Integer num) {
            this.mday = num;
        }

        public void setMin(Integer num) {
            this.min = num;
        }

        public void setMonth(Integer num) {
            this.month = num;
        }

        public void setSec(Integer num) {
            this.sec = num;
        }

        public void setYear(Integer num) {
            this.year = num;
        }
    }

    public TimeZoneBean() {
    }

    public TimeZoneBean(TimeZoneInfoBean timeZoneInfoBean) {
        this.setTimeZone = timeZoneInfoBean;
    }

    public TimeZoneInfoBean getSetTimeZone() {
        return this.setTimeZone;
    }

    public void setSetTimeZone(TimeZoneInfoBean timeZoneInfoBean) {
        this.setTimeZone = timeZoneInfoBean;
    }
}
