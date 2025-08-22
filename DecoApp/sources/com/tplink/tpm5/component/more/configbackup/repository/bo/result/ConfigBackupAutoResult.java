package com.tplink.tpm5.component.more.configbackup.repository.bo.result;

public class ConfigBackupAutoResult {
    private Boolean enable;

    public ConfigBackupAutoResult() {
    }

    public ConfigBackupAutoResult(Boolean bool) {
        this.enable = bool;
    }

    public Boolean getEnable() {
        return this.enable;
    }

    public boolean isEnable() {
        return Boolean.TRUE.equals(this.enable);
    }

    public void setEnable(Boolean bool) {
        this.enable = bool;
    }
}
