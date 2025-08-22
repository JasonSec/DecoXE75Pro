package com.tplink.tpm5.component.more.usb.repository.bo;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.Base64TypeAdapter;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class TimeMachineUsbBean implements Serializable {

    /* renamed from: id  reason: collision with root package name */
    private String f65641id;
    @JsonAdapter(Base64TypeAdapter.class)
    private String name;
    private List<PartitionBean> partitions = new ArrayList();

    public static class PartitionBean implements Serializable {
        @SerializedName("available_space")
        private long availableSpace;
        @SerializedName("max_space")
        private long maxSpace;
        private String mntdir;
        @JsonAdapter(Base64TypeAdapter.class)
        private String name;
        private String pid;
        private String uuid;

        public long getAvailableSpace() {
            return this.availableSpace;
        }

        public long getMaxSpace() {
            return this.maxSpace;
        }

        public String getMntdir() {
            return this.mntdir;
        }

        public String getName() {
            return this.name;
        }

        public String getPid() {
            return this.pid;
        }

        public String getUuid() {
            return this.uuid;
        }

        public void merge(PartitionBean partitionBean) {
            String str = partitionBean.uuid;
            if (str != null) {
                this.uuid = str;
            }
            String str2 = partitionBean.pid;
            if (str2 != null) {
                this.pid = str2;
            }
            String str3 = partitionBean.mntdir;
            if (str3 != null) {
                this.mntdir = str3;
            }
            String str4 = partitionBean.name;
            if (str4 != null) {
                this.name = str4;
            }
            this.maxSpace = partitionBean.maxSpace;
            this.availableSpace = partitionBean.availableSpace;
        }

        public void setAvailableSpace(long j10) {
            this.availableSpace = j10;
        }

        public void setMaxSpace(long j10) {
            this.maxSpace = j10;
        }

        public void setMntdir(String str) {
            this.mntdir = str;
        }

        public void setName(String str) {
            this.name = str;
        }

        public void setPid(String str) {
            this.pid = str;
        }

        public void setUuid(String str) {
            this.uuid = str;
        }
    }

    public String getId() {
        return this.f65641id;
    }

    public String getName() {
        return this.name;
    }

    public PartitionBean getPartition(String str) {
        List<PartitionBean> list = this.partitions;
        if (list == null || list.isEmpty()) {
            return null;
        }
        if (str != null) {
            for (PartitionBean next : this.partitions) {
                if (str.equals(next.getUuid())) {
                    return next;
                }
            }
        }
        return this.partitions.get(0);
    }

    public List<PartitionBean> getPartitions() {
        return this.partitions;
    }

    public void merge(TimeMachineUsbBean timeMachineUsbBean) {
        String str = timeMachineUsbBean.f65641id;
        if (str != null) {
            this.f65641id = str;
        }
        String str2 = timeMachineUsbBean.name;
        if (str2 != null) {
            this.name = str2;
        }
        HashMap hashMap = new HashMap(this.partitions.size());
        for (PartitionBean next : this.partitions) {
            hashMap.put(next.getUuid(), next);
        }
        for (PartitionBean next2 : timeMachineUsbBean.partitions) {
            PartitionBean partitionBean = (PartitionBean) hashMap.get(next2.getUuid());
            if (partitionBean != null) {
                partitionBean.merge(next2);
            }
        }
    }

    public void setId(String str) {
        this.f65641id = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setPartitions(List<PartitionBean> list) {
        this.partitions = list;
    }
}
