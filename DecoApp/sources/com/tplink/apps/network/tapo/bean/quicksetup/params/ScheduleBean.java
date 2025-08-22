package com.tplink.apps.network.tapo.bean.quicksetup.params;

import com.google.gson.annotations.SerializedName;

public class ScheduleBean {
    @SerializedName("set_overall_enable")
    private OverallBean overallEnable;

    public static class OverallBean {
        private Boolean enable;

        public OverallBean() {
        }

        public OverallBean(boolean z10) {
            this.enable = Boolean.valueOf(z10);
        }

        public Boolean getEnable() {
            return this.enable;
        }

        public void setEnable(Boolean bool) {
            this.enable = bool;
        }
    }

    public ScheduleBean() {
    }

    public ScheduleBean(OverallBean overallBean) {
        this.overallEnable = overallBean;
    }

    public OverallBean getOverallEnable() {
        return this.overallEnable;
    }

    public void setOverallEnable(OverallBean overallBean) {
        this.overallEnable = overallBean;
    }
}
