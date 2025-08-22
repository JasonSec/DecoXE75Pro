package com.tplink.libtpnetwork.mesh.repository.bo.device;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class TMPAgentBean extends TMPDeviceBaseBean implements Serializable {
    @SerializedName("is_third_part_device")
    private boolean isThirdPartDevice;
    @SerializedName("reboot_support")
    private boolean rebootSupport;
    @SerializedName("reset_support")
    private boolean resetSupport;

    public boolean isRebootSupport() {
        return this.rebootSupport;
    }

    public boolean isResetSupport() {
        return this.resetSupport;
    }

    public boolean isThirdPartDevice() {
        return this.isThirdPartDevice;
    }

    public void setRebootSupport(boolean z10) {
        this.rebootSupport = z10;
    }

    public void setResetSupport(boolean z10) {
        this.resetSupport = z10;
    }

    public void setThirdPartDevice(boolean z10) {
        this.isThirdPartDevice = z10;
    }
}
