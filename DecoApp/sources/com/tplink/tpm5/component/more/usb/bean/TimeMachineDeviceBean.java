package com.tplink.tpm5.component.more.usb.bean;

import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.tpm5.component.more.usb.repository.bo.TimeMachineBean;
import com.tplink.tpm5.component.more.usb.repository.bo.TimeMachineUsbBean;
import java.io.Serializable;

public class TimeMachineDeviceBean implements Serializable {
    private boolean enable;
    private GenericDevice meshDevice;
    private String selectedId;
    private TimeMachineUsbBean selectedUsbBean;
    private String selectedUuid;
    private long storageLimit;
    private TimeMachineBean timeMachineBean;

    public TimeMachineDeviceBean() {
    }

    public TimeMachineDeviceBean(GenericDevice genericDevice, TimeMachineBean timeMachineBean2) {
        TimeMachineUsbBean timeMachineUsbBean;
        this.meshDevice = genericDevice;
        this.timeMachineBean = timeMachineBean2;
        this.enable = timeMachineBean2.isEnable();
        this.storageLimit = timeMachineBean2.getStorageLimit();
        this.selectedId = (timeMachineBean2.getId() != null || timeMachineBean2.getUsbList() == null || timeMachineBean2.getUsbList().isEmpty()) ? timeMachineBean2.getId() : timeMachineBean2.getUsbList().get(0).getId();
        this.selectedUsbBean = selectUsbBean(this.selectedId);
        this.selectedUuid = (timeMachineBean2.getUuid() != null || (timeMachineUsbBean = this.selectedUsbBean) == null || timeMachineUsbBean.getPartitions() == null || this.selectedUsbBean.getPartitions().isEmpty()) ? timeMachineBean2.getUuid() : this.selectedUsbBean.getPartitions().get(0).getUuid();
    }

    private TimeMachineUsbBean selectUsbBean(String str) {
        if (this.timeMachineBean.getUsbList() != null && !this.timeMachineBean.getUsbList().isEmpty()) {
            if (str == null && this.timeMachineBean.getUsbList() != null && !this.timeMachineBean.getUsbList().isEmpty()) {
                return this.timeMachineBean.getUsbList().get(0);
            }
            for (TimeMachineUsbBean next : this.timeMachineBean.getUsbList()) {
                if (next.getId().equals(str)) {
                    return next;
                }
            }
        }
        return null;
    }

    public GenericDevice getMeshDevice() {
        return this.meshDevice;
    }

    public String getSelectedId() {
        return this.selectedId;
    }

    public TimeMachineUsbBean.PartitionBean getSelectedPartition() {
        TimeMachineUsbBean timeMachineUsbBean = this.selectedUsbBean;
        if (timeMachineUsbBean == null) {
            return null;
        }
        return timeMachineUsbBean.getPartition(this.selectedUuid);
    }

    public TimeMachineUsbBean getSelectedUsbBean() {
        return this.selectedUsbBean;
    }

    public String getSelectedUuid() {
        return this.selectedUuid;
    }

    public long getStorageLimit() {
        return this.storageLimit;
    }

    public TimeMachineBean getTimeMachineBean() {
        return this.timeMachineBean;
    }

    public boolean isEnable() {
        return this.enable;
    }

    public void selectUsbPartition(String str, String str2, long j10) {
        if (str != null) {
            this.selectedUsbBean = selectUsbBean(str);
        }
        if (str2 != null) {
            this.selectedUuid = str2;
        }
        this.storageLimit = j10;
    }

    public void setEnable(boolean z10) {
        this.enable = z10;
    }
}
