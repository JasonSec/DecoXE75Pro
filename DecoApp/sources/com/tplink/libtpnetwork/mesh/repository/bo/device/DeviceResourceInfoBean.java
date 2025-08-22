package com.tplink.libtpnetwork.mesh.repository.bo.device;

import com.google.gson.annotations.SerializedName;

public class DeviceResourceInfoBean {
    @SerializedName("cpu_usage")
    private Integer cpuUsage;
    @SerializedName("device_id")
    private String deviceId;
    @SerializedName("memory_total")
    private Long memoryTotal;
    @SerializedName("memory_usage")
    private Long memoryUsage;

    public Integer getCpuUsage() {
        return this.cpuUsage;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public Long getMemoryTotal() {
        return this.memoryTotal;
    }

    public Long getMemoryUsage() {
        return this.memoryUsage;
    }

    public boolean isInfoEmpty() {
        return this.cpuUsage == null && this.memoryTotal == null && this.memoryUsage == null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r4.memoryTotal;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean isMemoryInfoAvailable() {
        /*
            r4 = this;
            java.lang.Long r0 = r4.memoryUsage
            if (r0 == 0) goto L_0x0014
            java.lang.Long r0 = r4.memoryTotal
            if (r0 == 0) goto L_0x0014
            long r0 = r0.longValue()
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L_0x0014
            r0 = 1
            goto L_0x0015
        L_0x0014:
            r0 = 0
        L_0x0015:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceResourceInfoBean.isMemoryInfoAvailable():boolean");
    }

    public void setCpuUsage(Integer num) {
        this.cpuUsage = num;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setMemoryTotal(Long l10) {
        this.memoryTotal = l10;
    }

    public void setMemoryUsage(Long l10) {
        this.memoryUsage = l10;
    }
}
