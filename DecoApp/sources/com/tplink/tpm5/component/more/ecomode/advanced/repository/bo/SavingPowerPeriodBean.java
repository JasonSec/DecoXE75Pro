package com.tplink.tpm5.component.more.ecomode.advanced.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class SavingPowerPeriodBean {
    @SerializedName("is_auto_mode")
    private Boolean isAutoMode;
    @SerializedName("saving_power_period")
    private List<Integer> savingPowerPeriod;
    @SerializedName("saving_power_period_auto")
    private List<Integer> savingPowerPeriodAuto;
    @SerializedName("saving_power_period_auto_max")
    private Integer savingPowerPeriodAutoMax;

    public Boolean getAutoMode() {
        return this.isAutoMode;
    }

    public List<Integer> getSavingPowerPeriod() {
        return this.savingPowerPeriod;
    }

    public List<Integer> getSavingPowerPeriodAuto() {
        return this.savingPowerPeriodAuto;
    }

    public Integer getSavingPowerPeriodAutoMax() {
        return this.savingPowerPeriodAutoMax;
    }

    public void setAutoMode(Boolean bool) {
        this.isAutoMode = bool;
    }

    public void setSavingPowerPeriod(List<Integer> list) {
        this.savingPowerPeriod = list;
    }

    public void setSavingPowerPeriodAuto(List<Integer> list) {
        this.savingPowerPeriodAuto = list;
    }

    public void setSavingPowerPeriodAutoMax(Integer num) {
        this.savingPowerPeriodAutoMax = num;
    }
}
