package com.tplink.tpm5.component.more.firmware.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;

public class UpdateSyncBean implements Serializable {
    @SerializedName("failed_device_id_list")
    private List<String> failedDeviceIdList = new ArrayList();
    private String status;

    @Retention(RetentionPolicy.SOURCE)
    public @interface SyncStatus {
        public static final String IDLE = "idle";
        public static final String SYNC = "sync";
    }

    public List<String> getFailedDeviceIdList() {
        return this.failedDeviceIdList;
    }

    public String getStatus() {
        return this.status;
    }

    public void setFailedDeviceIdList(List<String> list) {
        this.failedDeviceIdList = list;
    }

    public void setStatus(String str) {
        this.status = str;
    }
}
