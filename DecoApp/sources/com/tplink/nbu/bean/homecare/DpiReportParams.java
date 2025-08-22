package com.tplink.nbu.bean.homecare;

import com.tplink.nbu.define.PeriodType;

public class DpiReportParams {
    private String deviceId;
    private DpiReportPeriod period;

    public static class DpiReportPeriod {
        private String endDate;
        @PeriodType
        private String periodType;
        private String startDate;

        public String getEndDate() {
            return this.endDate;
        }

        @PeriodType
        public String getPeriodType() {
            return this.periodType;
        }

        public String getStartDate() {
            return this.startDate;
        }

        public void setEndDate(String str) {
            this.endDate = str;
        }

        public void setPeriodType(@PeriodType String str) {
            this.periodType = str;
        }

        public void setStartDate(String str) {
            this.startDate = str;
        }
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public DpiReportPeriod getPeriod() {
        return this.period;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setPeriod(DpiReportPeriod dpiReportPeriod) {
        this.period = dpiReportPeriod;
    }
}
