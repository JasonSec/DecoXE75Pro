package com.tplink.tpm5.component.analysis.bean;

import androidx.annotation.NonNull;
import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.led.repository.bo.LEDBean;
import java.io.Serializable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;
import rd.b;

public class LedAnalysisBean implements Serializable {
    private static final long serialVersionUID = -7746480368714473650L;
    @SerializedName("led_control_mode")
    private String ledControlMode;
    @SerializedName("led_effect_mode")
    private String ledEffectMode;
    private List<LEDScheduleBean> schedule;
    @SerializedName("time_begin")
    private Integer timeBegin;
    @SerializedName("time_end")
    private Integer timeEnd;

    public static class LEDScheduleBean implements Serializable {
        private static final long serialVersionUID = 2346370916619941580L;
        @SerializedName("device_id")
        private String deviceId;
        @SerializedName("led_effect_mode")
        private String ledEffectMode;
        @SerializedName("time_begin")
        private Integer timeBegin;
        @SerializedName("time_end")
        private Integer timeEnd;

        public LEDScheduleBean() {
        }

        public LEDScheduleBean(LEDBean.LEDSchedule lEDSchedule) {
            String str;
            this.deviceId = lEDSchedule.getDeviceId();
            Boolean bool = Boolean.TRUE;
            if (!bool.equals(lEDSchedule.getEnable())) {
                str = LedEffectMode.ALWAYS_OFF;
            } else if (bool.equals(lEDSchedule.getEnableNightMode())) {
                this.ledEffectMode = LedEffectMode.SCHEDULED_OFF;
                this.timeBegin = lEDSchedule.getTimeBegin();
                this.timeEnd = lEDSchedule.getTimeEnd();
                return;
            } else {
                str = LedEffectMode.ALWAYS_ON;
            }
            this.ledEffectMode = str;
        }

        public String getDeviceId() {
            return this.deviceId;
        }

        public String getLedEffectMode() {
            return this.ledEffectMode;
        }

        public Integer getTimeBegin() {
            return this.timeBegin;
        }

        public Integer getTimeEnd() {
            return this.timeEnd;
        }

        public void setDeviceId(String str) {
            this.deviceId = str;
        }

        public void setLedEffectMode(String str) {
            this.ledEffectMode = str;
        }

        public void setTimeBegin(Integer num) {
            this.timeBegin = num;
        }

        public void setTimeEnd(Integer num) {
            this.timeEnd = num;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface LedControlMode {
        public static final String ALL = "all";
        public static final String INDIVIDUALLY = "individually";
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface LedEffectMode {
        public static final String ALWAYS_OFF = "always_off";
        public static final String ALWAYS_ON = "always_on";
        public static final String SCHEDULED_OFF = "scheduled_off";
    }

    public LedAnalysisBean() {
    }

    public LedAnalysisBean(boolean z10, boolean z11, LEDBean lEDBean) {
        if (z10) {
            initNewFirmwareData(lEDBean, z11);
        } else {
            initOldFirmwareData(lEDBean);
        }
    }

    private List<LEDScheduleBean> getLedScheduleList(LEDBean lEDBean) {
        List<LEDBean.LEDSchedule> schedule2 = lEDBean.getSchedule();
        ArrayList arrayList = new ArrayList();
        if (schedule2 == null) {
            return arrayList;
        }
        for (LEDBean.LEDSchedule lEDScheduleBean : schedule2) {
            arrayList.add(new LEDScheduleBean(lEDScheduleBean));
        }
        return arrayList;
    }

    private void initNewFirmwareData(LEDBean lEDBean, boolean z10) {
        if (!lEDBean.isLedIndividualControl() || !z10) {
            this.ledControlMode = "all";
            initOldFirmwareData(lEDBean);
            return;
        }
        this.ledControlMode = LedControlMode.INDIVIDUALLY;
        this.schedule = getLedScheduleList(lEDBean);
    }

    private void initOldFirmwareData(LEDBean lEDBean) {
        String str;
        Boolean bool = Boolean.TRUE;
        if (!bool.equals(lEDBean.getEnable())) {
            str = LedEffectMode.ALWAYS_OFF;
        } else if (bool.equals(lEDBean.getEnableNightMode())) {
            this.ledEffectMode = LedEffectMode.SCHEDULED_OFF;
            this.timeBegin = lEDBean.getTimeBegin();
            this.timeEnd = lEDBean.getTimeEnd();
            return;
        } else {
            str = LedEffectMode.ALWAYS_ON;
        }
        this.ledEffectMode = str;
    }

    public String getLedControlMode() {
        return this.ledControlMode;
    }

    public String getLedEffectMode() {
        return this.ledEffectMode;
    }

    public List<LEDScheduleBean> getSchedule() {
        return this.schedule;
    }

    public Integer getTimeBegin() {
        return this.timeBegin;
    }

    public Integer getTimeEnd() {
        return this.timeEnd;
    }

    public void setLedControlMode(String str) {
        this.ledControlMode = str;
    }

    public void setLedEffectMode(String str) {
        this.ledEffectMode = str;
    }

    public void setSchedule(List<LEDScheduleBean> list) {
        this.schedule = list;
    }

    public void setTimeBegin(Integer num) {
        this.timeBegin = num;
    }

    public void setTimeEnd(Integer num) {
        this.timeEnd = num;
    }

    @NonNull
    public String toString() {
        return b.a().z(this);
    }
}
