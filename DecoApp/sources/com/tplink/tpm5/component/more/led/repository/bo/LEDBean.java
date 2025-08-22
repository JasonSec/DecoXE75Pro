package com.tplink.tpm5.component.more.led.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LEDBean implements Serializable {
    private static final long serialVersionUID = 8508199679107535319L;
    private Boolean enable;
    @SerializedName("enable_night_mode")
    private Boolean enableNightMode;
    @SerializedName("led_individual_control")
    private Boolean ledIndividualControl;
    private List<LEDSchedule> schedule;
    @SerializedName("time_begin")
    private Integer timeBegin;
    @SerializedName("time_end")
    private Integer timeEnd;

    public static class LEDSchedule implements Serializable {
        private static final long serialVersionUID = 5333828053344154374L;
        @SerializedName("device_id")
        private String deviceId;
        private Boolean enable;
        @SerializedName("enable_night_mode")
        private Boolean enableNightMode;
        @SerializedName("time_begin")
        private Integer timeBegin;
        @SerializedName("time_end")
        private Integer timeEnd;

        public LEDSchedule() {
        }

        public LEDSchedule(LEDSchedule lEDSchedule) {
            this.deviceId = lEDSchedule.getDeviceId();
            this.enable = lEDSchedule.getEnable();
            this.enableNightMode = lEDSchedule.getEnableNightMode();
            this.timeBegin = lEDSchedule.getTimeBegin();
            this.timeEnd = lEDSchedule.getTimeEnd();
        }

        public LEDSchedule(String str, Boolean bool, Boolean bool2, Integer num, Integer num2) {
            this.deviceId = str;
            this.enable = bool;
            this.enableNightMode = bool2;
            this.timeBegin = num;
            this.timeEnd = num2;
        }

        public LEDSchedule copy() {
            LEDSchedule lEDSchedule = new LEDSchedule();
            lEDSchedule.deviceId = this.deviceId;
            lEDSchedule.enable = this.enable;
            lEDSchedule.enableNightMode = this.enableNightMode;
            lEDSchedule.timeBegin = this.timeBegin;
            lEDSchedule.timeEnd = this.timeEnd;
            return lEDSchedule;
        }

        public String getDeviceId() {
            return this.deviceId;
        }

        public Boolean getEnable() {
            return this.enable;
        }

        public Boolean getEnableNightMode() {
            return this.enableNightMode;
        }

        public Integer getTimeBegin() {
            return this.timeBegin;
        }

        public int getTimeBeginOrDefault() {
            Integer num = this.timeBegin;
            if (num != null) {
                return num.intValue();
            }
            return -1;
        }

        public Integer getTimeEnd() {
            return this.timeEnd;
        }

        public int getTimeEndOrDefault() {
            Integer num = this.timeEnd;
            if (num != null) {
                return num.intValue();
            }
            return -1;
        }

        public void setDeviceId(String str) {
            this.deviceId = str;
        }

        public void setEnable(Boolean bool) {
            this.enable = bool;
        }

        public void setEnableNightMode(Boolean bool) {
            this.enableNightMode = bool;
        }

        public void setTimeBegin(Integer num) {
            this.timeBegin = num;
        }

        public void setTimeEnd(Integer num) {
            this.timeEnd = num;
        }

        public void updateSchedule(LEDSchedule lEDSchedule) {
            if (lEDSchedule.getEnable() != null) {
                this.enable = lEDSchedule.getEnable();
            }
            if (lEDSchedule.getEnableNightMode() != null) {
                this.enableNightMode = lEDSchedule.getEnableNightMode();
            }
            if (lEDSchedule.getTimeBegin() != null) {
                this.timeBegin = lEDSchedule.getTimeBegin();
            }
            if (lEDSchedule.getTimeEnd() != null) {
                this.timeEnd = lEDSchedule.getTimeEnd();
            }
        }
    }

    public LEDBean() {
    }

    public LEDBean(Boolean bool) {
        this.enable = bool;
    }

    public LEDBean(Boolean bool, Boolean bool2, Integer num, Integer num2) {
        this.enable = bool;
        this.enableNightMode = bool2;
        this.timeBegin = num;
        this.timeEnd = num2;
    }

    public LEDBean copy() {
        ArrayList arrayList;
        LEDBean lEDBean = new LEDBean();
        lEDBean.enable = this.enable;
        lEDBean.enableNightMode = this.enableNightMode;
        lEDBean.timeBegin = this.timeBegin;
        lEDBean.timeEnd = this.timeEnd;
        lEDBean.ledIndividualControl = this.ledIndividualControl;
        if (this.schedule == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            for (LEDSchedule copy : this.schedule) {
                arrayList.add(copy.copy());
            }
        }
        lEDBean.schedule = arrayList;
        return lEDBean;
    }

    public Boolean getEnable() {
        return this.enable;
    }

    public Boolean getEnableNightMode() {
        return this.enableNightMode;
    }

    public Boolean getLedIndividualControl() {
        return this.ledIndividualControl;
    }

    public List<LEDSchedule> getSchedule() {
        return this.schedule;
    }

    public Integer getTimeBegin() {
        return this.timeBegin;
    }

    public int getTimeBeginOrDefault() {
        Integer num = this.timeBegin;
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }

    public Integer getTimeEnd() {
        return this.timeEnd;
    }

    public int getTimeEndOrDefault() {
        Integer num = this.timeEnd;
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }

    public boolean isLedIndividualControl() {
        return Boolean.TRUE.equals(this.ledIndividualControl);
    }

    public void setEnable(Boolean bool) {
        this.enable = bool;
    }

    public void setEnableNightMode(Boolean bool) {
        this.enableNightMode = bool;
    }

    public void setLedIndividualControl(Boolean bool) {
        this.ledIndividualControl = bool;
    }

    public void setSchedule(List<LEDSchedule> list) {
        this.schedule = list;
    }

    public void setTimeBegin(Integer num) {
        this.timeBegin = num;
    }

    public void setTimeEnd(Integer num) {
        this.timeEnd = num;
    }

    public void updateSchedule(List<LEDSchedule> list) {
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        for (LEDSchedule next : list) {
            hashMap.put(next.getDeviceId(), next);
        }
        for (LEDSchedule next2 : this.schedule) {
            LEDSchedule lEDSchedule = (LEDSchedule) hashMap.get(next2.getDeviceId());
            if (lEDSchedule != null) {
                next2.updateSchedule(lEDSchedule);
                hashMap.remove(next2.getDeviceId());
            }
            arrayList.add(next2);
        }
        if (!hashMap.isEmpty()) {
            for (Map.Entry value : hashMap.entrySet()) {
                arrayList.add((LEDSchedule) value.getValue());
            }
        }
        this.schedule.clear();
        this.schedule.addAll(arrayList);
    }
}
