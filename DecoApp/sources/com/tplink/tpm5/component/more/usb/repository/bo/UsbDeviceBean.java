package com.tplink.tpm5.component.more.usb.repository.bo;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.Base64TypeAdapter;
import java.util.List;

public class UsbDeviceBean {
    @SerializedName("available_space")
    private long availableSpace;
    @SerializedName("device_id")
    private String deviceId;

    /* renamed from: id  reason: collision with root package name */
    private String f65642id;
    @SerializedName("max_space")
    private long maxSpace;
    @JsonAdapter(Base64TypeAdapter.class)
    private String name;
    private List<PartitionBean> partitions;

    public static class PartitionBean {
        @SerializedName("available_space")
        private long availableSpace;
        @SerializedName("max_space")
        private long maxSpace;
        @JsonAdapter(Base64TypeAdapter.class)
        private String name;
        private String pid;

        public long getAvailableSpace() {
            return this.availableSpace;
        }

        public long getMaxSpace() {
            return this.maxSpace;
        }

        public String getName() {
            return this.name;
        }

        public String getPid() {
            return this.pid;
        }

        public void setAvailableSpace(long j10) {
            this.availableSpace = j10;
        }

        public void setMaxSpace(long j10) {
            this.maxSpace = j10;
        }

        public void setName(String str) {
            this.name = str;
        }

        public void setPid(String str) {
            this.pid = str;
        }
    }

    public long getAvailableSpace() {
        return this.availableSpace;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public String getId() {
        return this.f65642id;
    }

    public long getMaxSpace() {
        return this.maxSpace;
    }

    public String getName() {
        return this.name;
    }

    public List<PartitionBean> getPartitions() {
        return this.partitions;
    }

    public void setAvailableSpace(long j10) {
        this.availableSpace = j10;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setId(String str) {
        this.f65642id = str;
    }

    public void setMaxSpace(long j10) {
        this.maxSpace = j10;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setPartitions(List<PartitionBean> list) {
        this.partitions = list;
    }
}
