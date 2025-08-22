package com.tplink.tpm5.component.analysis.bean;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.managers.repository.bo.ManagerRoleBean;
import java.util.List;
import rd.b;

public class ManagementModifyAnalysisBean {
    @SerializedName("client_manager")
    private boolean clientManager;
    @SerializedName("homecare_manager")
    private boolean homecareManager;
    @SerializedName("iot_manager")
    private boolean iotManager;
    @SerializedName("network_manager")
    private boolean networkManager;
    @SerializedName("parental_controls_manager")
    private boolean parentalControlsManager;
    private SaveResultType saveResult;

    public ManagementModifyAnalysisBean() {
    }

    public ManagementModifyAnalysisBean(List<ManagerRoleBean> list) {
        for (ManagerRoleBean next : list) {
            int value = next.getRole().getValue();
            if (value == 1) {
                this.networkManager = next.isEnable();
            } else if (value == 2) {
                this.clientManager = next.isEnable();
            } else if (value == 3) {
                this.iotManager = next.isEnable();
            } else if (value == 4) {
                this.homecareManager = next.isEnable();
            }
        }
    }

    public ManagementModifyAnalysisBean(List<ManagerRoleBean> list, SaveResultType saveResultType) {
        for (ManagerRoleBean next : list) {
            int value = next.getRole().getValue();
            if (value == 1) {
                this.networkManager = next.isEnable();
            } else if (value == 2) {
                this.clientManager = next.isEnable();
            } else if (value == 3) {
                this.iotManager = next.isEnable();
            } else if (value == 4) {
                this.homecareManager = next.isEnable();
            } else if (value == 5) {
                this.parentalControlsManager = next.isEnable();
            }
        }
        this.saveResult = saveResultType;
    }

    public SaveResultType getSaveResult() {
        return this.saveResult;
    }

    public boolean isClientManager() {
        return this.clientManager;
    }

    public boolean isHomecareManager() {
        return this.homecareManager;
    }

    public boolean isIotManager() {
        return this.iotManager;
    }

    public boolean isNetworkManager() {
        return this.networkManager;
    }

    public boolean isParentalControlsManager() {
        return this.parentalControlsManager;
    }

    public void setClientManager(boolean z10) {
        this.clientManager = z10;
    }

    public void setHomecareManager(boolean z10) {
        this.homecareManager = z10;
    }

    public void setIotManager(boolean z10) {
        this.iotManager = z10;
    }

    public void setNetworkManager(boolean z10) {
        this.networkManager = z10;
    }

    public void setParentalControlsManager(boolean z10) {
        this.parentalControlsManager = z10;
    }

    public void setSaveResult(SaveResultType saveResultType) {
        this.saveResult = saveResultType;
    }

    public String toString() {
        return b.a().z(this);
    }
}
