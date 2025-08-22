package com.tplink.tpm5.component.analysis.bean.functionusage;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.antivirus.tm.repository.bo.EnumTMPSecurityModuleStatus;
import com.tplink.tpm5.component.antivirus.tm.repository.bo.SettingModulesStatusBean;

public class AntivirusUsageLabel extends BaseUsageLabel {
    @SerializedName("infected_device_prevention_blocking")
    private boolean infectedDevicePreventionBlocking;
    @SerializedName("intrusion_prevention_system")
    private boolean intrusionPreventionSystem;
    @SerializedName("malicious_sites_blocking")
    private boolean maliciousSitesBlocking;

    public AntivirusUsageLabel(String str, String str2, UserRole userRole, SettingModulesStatusBean settingModulesStatusBean) {
        super(str, str2, userRole);
        EnumTMPSecurityModuleStatus maliciousSitesBlocking2 = settingModulesStatusBean.getMaliciousSitesBlocking();
        EnumTMPSecurityModuleStatus enumTMPSecurityModuleStatus = EnumTMPSecurityModuleStatus.ENABLE;
        boolean z10 = true;
        this.maliciousSitesBlocking = maliciousSitesBlocking2 == enumTMPSecurityModuleStatus;
        this.intrusionPreventionSystem = settingModulesStatusBean.getIntrusionPreventionSystem() == enumTMPSecurityModuleStatus;
        this.infectedDevicePreventionBlocking = settingModulesStatusBean.getInfectedDevicePreventionBlocking() != enumTMPSecurityModuleStatus ? false : z10;
    }

    public boolean isInfectedDevicePreventionBlocking() {
        return this.infectedDevicePreventionBlocking;
    }

    public boolean isIntrusionPreventionSystem() {
        return this.intrusionPreventionSystem;
    }

    public boolean isMaliciousSitesBlocking() {
        return this.maliciousSitesBlocking;
    }

    public void setInfectedDevicePreventionBlocking(boolean z10) {
        this.infectedDevicePreventionBlocking = z10;
    }

    public void setIntrusionPreventionSystem(boolean z10) {
        this.intrusionPreventionSystem = z10;
    }

    public void setMaliciousSitesBlocking(boolean z10) {
        this.maliciousSitesBlocking = z10;
    }
}
