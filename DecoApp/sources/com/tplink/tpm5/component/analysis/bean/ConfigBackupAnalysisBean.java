package com.tplink.tpm5.component.analysis.bean;

import com.google.gson.annotations.SerializedName;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import rd.b;

public class ConfigBackupAnalysisBean {
    @SerializedName("device_backup_support")
    private boolean deviceBackupSupport;
    private String entry;

    @Retention(RetentionPolicy.SOURCE)
    public @interface ConfigBackupEntry {
        public static final String BACKUP = "backup";
        public static final String DELETE_NETWORK = "deleteNetwork";
    }

    public ConfigBackupAnalysisBean(boolean z10) {
        this.deviceBackupSupport = z10;
    }

    public ConfigBackupAnalysisBean(boolean z10, String str) {
        this.deviceBackupSupport = z10;
        this.entry = str;
    }

    public String getEntry() {
        return this.entry;
    }

    public boolean isDeviceBackupSupport() {
        return this.deviceBackupSupport;
    }

    public void setDeviceBackupSupport(boolean z10) {
        this.deviceBackupSupport = z10;
    }

    public void setEntry(String str) {
        this.entry = str;
    }

    public String toString() {
        return b.a().z(this);
    }
}
