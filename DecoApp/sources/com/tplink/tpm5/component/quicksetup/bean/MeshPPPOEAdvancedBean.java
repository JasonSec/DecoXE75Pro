package com.tplink.tpm5.component.quicksetup.bean;

import java.io.Serializable;

public class MeshPPPOEAdvancedBean implements Serializable {
    private boolean isAdvancedEnable;
    private String serverName;
    private String serviceName;

    public MeshPPPOEAdvancedBean() {
    }

    public MeshPPPOEAdvancedBean(boolean z10, String str, String str2) {
        this.isAdvancedEnable = z10;
        this.serviceName = str;
        this.serverName = str2;
    }

    public String getServerName() {
        return this.serverName;
    }

    public String getServiceName() {
        return this.serviceName;
    }

    public boolean isAdvancedEnable() {
        return this.isAdvancedEnable;
    }

    public void setAdvancedEnable(boolean z10) {
        this.isAdvancedEnable = z10;
    }

    public void setServerName(String str) {
        this.serverName = str;
    }

    public void setServiceName(String str) {
        this.serviceName = str;
    }
}
