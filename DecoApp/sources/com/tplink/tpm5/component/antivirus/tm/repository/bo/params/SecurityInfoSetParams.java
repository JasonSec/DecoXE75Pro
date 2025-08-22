package com.tplink.tpm5.component.antivirus.tm.repository.bo.params;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.antivirus.tm.repository.bo.EnumTMPSecurityModuleStatus;
import com.tplink.tpm5.component.antivirus.tm.repository.bo.SettingModulesStatusBean;

public class SecurityInfoSetParams {
    @SerializedName("modules_status")
    private SettingModulesStatusBean modulesStatus;

    public SecurityInfoSetParams() {
        this.modulesStatus = new SettingModulesStatusBean();
    }

    public SecurityInfoSetParams(EnumTMPSecurityModuleStatus enumTMPSecurityModuleStatus, EnumTMPSecurityModuleStatus enumTMPSecurityModuleStatus2, EnumTMPSecurityModuleStatus enumTMPSecurityModuleStatus3) {
        this.modulesStatus = new SettingModulesStatusBean(enumTMPSecurityModuleStatus, enumTMPSecurityModuleStatus2, enumTMPSecurityModuleStatus3);
    }

    public SettingModulesStatusBean getModulesStatus() {
        return this.modulesStatus;
    }

    public void setModulesStatus(SettingModulesStatusBean settingModulesStatusBean) {
        this.modulesStatus = settingModulesStatusBean;
    }
}
