package com.tplink.tpm5.component.account.notify.bean;

import com.tplink.apps.network.manager.model.GenericDevice;
import java.io.Serializable;

public class DeviceSelectBean implements Serializable {
    private boolean isSelected;
    private GenericDevice meshDevice;
    private String networkName;

    public DeviceSelectBean(GenericDevice genericDevice, boolean z10) {
        this.meshDevice = genericDevice;
        this.isSelected = z10;
    }

    public DeviceSelectBean(GenericDevice genericDevice, boolean z10, String str) {
        this.meshDevice = genericDevice;
        this.isSelected = z10;
        this.networkName = str;
    }

    public GenericDevice getMeshDevice() {
        return this.meshDevice;
    }

    public String getNetworkName() {
        return this.networkName;
    }

    public boolean isSelected() {
        return this.isSelected;
    }

    public void setMeshDevice(GenericDevice genericDevice) {
        this.meshDevice = genericDevice;
    }

    public void setNetworkName(String str) {
        this.networkName = str;
    }

    public void setSelected(boolean z10) {
        this.isSelected = z10;
    }
}
