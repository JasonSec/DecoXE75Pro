package com.tplink.tpm5.component.antivirus.tm.repository.bo.result;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.antivirus.tm.repository.bo.SettingDatabaseUpdateBean;
import com.tplink.tpm5.component.antivirus.tm.repository.bo.SettingModulesStatusBean;
import java.io.Serializable;

public class SettingInfoResult implements Serializable {
    @SerializedName("db_update")
    private SettingDatabaseUpdateBean dbUpdate;
    @SerializedName("modules_status")
    private SettingModulesStatusBean modulesStatus;
    @SerializedName("protected_days")
    private int protectedDays;
    private transient long timestamp = System.currentTimeMillis();

    public SettingDatabaseUpdateBean getDbUpdate() {
        return this.dbUpdate;
    }

    public SettingModulesStatusBean getModulesStatus() {
        return this.modulesStatus;
    }

    public int getProtectedDays() {
        return this.protectedDays;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public void setDbUpdate(SettingDatabaseUpdateBean settingDatabaseUpdateBean) {
        this.dbUpdate = settingDatabaseUpdateBean;
    }

    public void setModulesStatus(SettingModulesStatusBean settingModulesStatusBean) {
        this.modulesStatus = settingModulesStatusBean;
    }

    public void setProtectedDays(int i10) {
        this.protectedDays = i10;
    }

    public void setTimestamp(long j10) {
        this.timestamp = j10;
    }
}
