package com.tplink.tpm5.component.network.qos.bean;

import com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode;
import java.io.Serializable;

public class QoSModeBean implements Serializable {
    private boolean isSelect;
    private EnumQosMode qosMode;

    public QoSModeBean() {
    }

    public QoSModeBean(EnumQosMode enumQosMode, boolean z10) {
        this.qosMode = enumQosMode;
        this.isSelect = z10;
    }

    public EnumQosMode getQosMode() {
        return this.qosMode;
    }

    public boolean isSelect() {
        return this.isSelect;
    }

    public void setQosMode(EnumQosMode enumQosMode) {
        this.qosMode = enumQosMode;
    }

    public void setSelect(boolean z10) {
        this.isSelect = z10;
    }
}
