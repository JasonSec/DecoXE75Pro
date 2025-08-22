package com.tplink.tpm5.component.more.workingmode.repository.bo;

import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class WorkingModeBean implements Serializable {
    @SerializedName("backup_list")
    private List<BackupBean> backupList = new ArrayList();
    private EnumOperationMode mode;
    private List<EnumOperationMode> modeList = new ArrayList();
    @SerializedName("recommend_mode")
    private EnumOperationMode recommendMode;

    public List<BackupBean> getBackupList() {
        return this.backupList;
    }

    public EnumOperationMode getMode() {
        return this.mode;
    }

    public List<EnumOperationMode> getModeList() {
        return this.modeList;
    }

    public EnumOperationMode getRecommendMode() {
        return this.recommendMode;
    }

    public void setBackupList(List<BackupBean> list) {
        this.backupList = list;
    }

    public void setMode(EnumOperationMode enumOperationMode) {
        this.mode = enumOperationMode;
    }

    public void setModeList(List<EnumOperationMode> list) {
        this.modeList = list;
    }

    public void setRecommendMode(EnumOperationMode enumOperationMode) {
        this.recommendMode = enumOperationMode;
    }
}
