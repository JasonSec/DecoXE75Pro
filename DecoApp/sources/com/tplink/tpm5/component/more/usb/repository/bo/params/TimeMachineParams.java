package com.tplink.tpm5.component.more.usb.repository.bo.params;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

public class TimeMachineParams {
    private boolean enable = false;
    @SerializedName("time_machine_list")
    private List<TimeMachinePartitionBean> timeMachineList = new ArrayList();

    public static class TimeMachinePartitionBean {
        @SerializedName("device_id")
        private String deviceId;
        private boolean enable;

        /* renamed from: id  reason: collision with root package name */
        private String f65643id;
        @SerializedName("storage_limit")
        private long storageLimit;
        private String uuid;

        public String getDeviceId() {
            return this.deviceId;
        }

        public String getId() {
            return this.f65643id;
        }

        public long getStorageLimit() {
            return this.storageLimit;
        }

        public String getUuid() {
            return this.uuid;
        }

        public boolean isEnable() {
            return this.enable;
        }

        public void setDeviceId(String str) {
            this.deviceId = str;
        }

        public void setEnable(boolean z10) {
            this.enable = z10;
        }

        public void setId(String str) {
            this.f65643id = str;
        }

        public void setStorageLimit(long j10) {
            this.storageLimit = j10;
        }

        public void setUuid(String str) {
            this.uuid = str;
        }
    }

    public List<TimeMachinePartitionBean> getTimeMachineList() {
        return this.timeMachineList;
    }

    public boolean isEnable() {
        return this.enable;
    }

    public void setEnable(boolean z10) {
        this.enable = z10;
    }

    public void setTimeMachineList(List<TimeMachinePartitionBean> list) {
        this.timeMachineList = list;
    }
}
