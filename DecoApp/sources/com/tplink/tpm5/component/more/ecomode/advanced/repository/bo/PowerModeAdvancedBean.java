package com.tplink.tpm5.component.more.ecomode.advanced.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class PowerModeAdvancedBean implements Serializable {
    @SerializedName("custom_time")
    private List<List<Short>> customTime;
    @SerializedName("daily_time")
    private List<Short> dailyTime;
    @SerializedName("schedule_mode")
    private String scheduleMode;
    private String type;
    @SerializedName("weekend_time")
    private List<Short> weekendTime;
    @SerializedName("workday_config")
    private Byte workdayConfigure;
    @SerializedName("workday_time")
    private List<Short> workdayTime;

    public PowerModeAdvancedBean() {
    }

    public PowerModeAdvancedBean(PowerModeAdvancedBean powerModeAdvancedBean) {
        this.type = powerModeAdvancedBean.getType();
        this.scheduleMode = powerModeAdvancedBean.getScheduleMode();
    }

    public PowerModeAdvancedBean(String str, String str2) {
        this.type = str;
        this.scheduleMode = str2;
    }

    public PowerModeAdvancedBean(String str, String str2, List<Short> list, Byte b10, List<Short> list2, List<Short> list3, List<List<Short>> list4) {
        this.type = str;
        this.scheduleMode = str2;
        this.dailyTime = list;
        this.workdayConfigure = b10;
        this.workdayTime = list2;
        this.weekendTime = list3;
        this.customTime = list4;
    }

    public List<List<Short>> getCustomTime() {
        return this.customTime;
    }

    public List<Short> getCustomTimeFromIndex(int i10) {
        List<List<Short>> list = this.customTime;
        return (list == null || list.size() <= i10) ? new ArrayList() : this.customTime.get(i10);
    }

    public List<Short> getDailyTime() {
        return this.dailyTime;
    }

    public String getScheduleMode() {
        return this.scheduleMode;
    }

    public String getType() {
        return this.type;
    }

    public List<Short> getWeekendTime() {
        return this.weekendTime;
    }

    public Byte getWorkdayConfigure() {
        return this.workdayConfigure;
    }

    public List<Short> getWorkdayTime() {
        return this.workdayTime;
    }

    public void merge(PowerModeAdvancedBean powerModeAdvancedBean) {
        if (powerModeAdvancedBean != null) {
            String str = powerModeAdvancedBean.type;
            if (str != null) {
                this.type = str;
            }
            String str2 = powerModeAdvancedBean.scheduleMode;
            if (str2 != null) {
                this.scheduleMode = str2;
            }
            List<Short> list = powerModeAdvancedBean.dailyTime;
            if (list != null) {
                this.dailyTime = list;
            }
            List<Short> list2 = powerModeAdvancedBean.weekendTime;
            if (list2 != null) {
                this.weekendTime = list2;
            }
            List<Short> list3 = powerModeAdvancedBean.workdayTime;
            if (list3 != null) {
                this.workdayTime = list3;
            }
            Byte b10 = powerModeAdvancedBean.workdayConfigure;
            if (b10 != null) {
                this.workdayConfigure = b10;
            }
            List<List<Short>> list4 = powerModeAdvancedBean.customTime;
            if (list4 != null) {
                this.customTime = list4;
            }
        }
    }

    public void setCustomTime(int i10, List<Short> list) {
        List<List<Short>> list2 = this.customTime;
        if (list2 == null || list2.isEmpty()) {
            ArrayList arrayList = new ArrayList(7);
            this.customTime = arrayList;
            arrayList.add(new ArrayList(Collections.nCopies(6, (short) 0)));
            this.customTime.add(new ArrayList(Collections.nCopies(6, (short) 0)));
            this.customTime.add(new ArrayList(Collections.nCopies(6, (short) 0)));
            this.customTime.add(new ArrayList(Collections.nCopies(6, (short) 0)));
            this.customTime.add(new ArrayList(Collections.nCopies(6, (short) 0)));
            this.customTime.add(new ArrayList(Collections.nCopies(6, (short) 0)));
            this.customTime.add(new ArrayList(Collections.nCopies(6, (short) 0)));
        }
        if (this.customTime.size() > i10) {
            this.customTime.get(i10).clear();
            this.customTime.get(i10).addAll(list);
        }
    }

    public void setCustomTime(List<List<Short>> list) {
        this.customTime = list;
    }

    public void setDailyTime(List<Short> list) {
        this.dailyTime = list;
    }

    public void setScheduleMode(String str) {
        this.scheduleMode = str;
    }

    public void setType(String str) {
        this.type = str;
    }

    public void setWeekendTime(List<Short> list) {
        this.weekendTime = list;
    }

    public void setWorkdayConfigure(Byte b10) {
        if (b10 != null && b10.byteValue() < 0) {
            b10 = Byte.valueOf((byte) (b10.byteValue() + 128));
        }
        this.workdayConfigure = b10;
    }

    public void setWorkdayTime(List<Short> list) {
        this.workdayTime = list;
    }
}
