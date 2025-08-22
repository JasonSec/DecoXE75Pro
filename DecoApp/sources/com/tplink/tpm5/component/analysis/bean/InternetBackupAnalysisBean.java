package com.tplink.tpm5.component.analysis.bean;

import androidx.annotation.NonNull;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import rd.b;

public class InternetBackupAnalysisBean {
    public static final String BACKUP_MODE_CPE = "cpe_backup";
    public static final String BACKUP_MODE_HOTSPOT = "hotspot_backup";
    public static final String BACKUP_MODE_HYBRID_MESH = "hybrid_mesh";
    public static final String ENTRANCE_ADVANCED = "advanced";
    public static final String ENTRANCE_INTERNET = "internet_connection";
    public static final String ENTRANCE_INTERNET_V2 = "internet_connection_v2";
    public static final String ENTRANCE_TROUBLE_SHOOTING = "trouble_shooting";
    @SerializedName("backup_list")
    private List<String> backupList;
    @SerializedName("enabled_backup")
    private String enabledBackup;
    private String entrance;
    @SerializedName("go_to_set")
    private Boolean gotoSet;
    private String mode;
    private String reason;
    @SerializedName("test_connection")
    private Boolean testConnection;

    public InternetBackupAnalysisBean() {
    }

    public InternetBackupAnalysisBean(int i10) {
        this.reason = i10 != 2 ? i10 != 4 ? "connect_hotspot_failed" : "internet_connection_failed" : "password_incorrect";
    }

    public InternetBackupAnalysisBean(String str) {
        this.entrance = str;
    }

    public InternetBackupAnalysisBean(boolean z10) {
        this.gotoSet = Boolean.valueOf(z10);
    }

    public InternetBackupAnalysisBean(boolean z10, Boolean bool) {
        this.mode = z10 ? "manual" : "scan";
        this.testConnection = bool;
    }

    public InternetBackupAnalysisBean(boolean z10, boolean z11, boolean z12) {
        ArrayList arrayList = new ArrayList();
        this.backupList = arrayList;
        if (z10) {
            arrayList.add(BACKUP_MODE_CPE);
        }
        if (z11) {
            this.backupList.add(BACKUP_MODE_HYBRID_MESH);
        }
        if (z12) {
            this.backupList.add(BACKUP_MODE_HYBRID_MESH);
        }
    }

    public List<String> getBackupList() {
        return this.backupList;
    }

    public String getEnabledBackup() {
        return this.enabledBackup;
    }

    public String getEntrance() {
        return this.entrance;
    }

    public Boolean getGotoSet() {
        return this.gotoSet;
    }

    public String getMode() {
        return this.mode;
    }

    public String getReason() {
        return this.reason;
    }

    public Boolean getTestConnection() {
        return this.testConnection;
    }

    public void setBackupList(List<String> list) {
        this.backupList = list;
    }

    public void setEnabledBackup(String str) {
        this.enabledBackup = str;
    }

    public void setEntrance(String str) {
        this.entrance = str;
    }

    public void setGotoSet(Boolean bool) {
        this.gotoSet = bool;
    }

    public void setMode(String str) {
        this.mode = str;
    }

    public void setReason(String str) {
        this.reason = str;
    }

    public void setTestConnection(Boolean bool) {
        this.testConnection = bool;
    }

    @NonNull
    public String toString() {
        return b.a().z(this);
    }
}
