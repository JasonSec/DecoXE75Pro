package com.tplink.tpm5.component.more.configbackup.repository.bo.result;

import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode;
import com.tplink.tpm5.component.more.cpe.repository.bo.CpeProfileBean;
import com.tplink.tpm5.component.more.wan.repository.bo.params.WanIPv4Params;
import com.tplink.tpm5.component.more.wan.repository.bo.params.WanIPv6Params;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsIspBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsWirelessBean;
import java.io.Serializable;

public class ConfigBackupSetResult implements Serializable {
    private static final long serialVersionUID = -5425406921645168860L;
    @SerializedName("dial_setting")
    private CpeProfileBean cpeProfile;
    @SerializedName("enable_auto_backup")
    private Boolean enableAutoBackup;
    @SerializedName("enable_auto_update")
    private Boolean enableAutoUpdate;
    private WanIPv4Params ipv4;
    private WanIPv6Params ipv6;
    private QsIspBean isp;
    @SerializedName("operation_mode")
    private EnumOperationMode operationMode = EnumOperationMode.MODE_ROUTER;
    @SerializedName("re_count")
    private int reCount;
    private QsWirelessBean wireless;

    public CpeProfileBean getCpeProfile() {
        return this.cpeProfile;
    }

    public Boolean getEnableAutoBackup() {
        return this.enableAutoBackup;
    }

    public Boolean getEnableAutoUpdate() {
        return this.enableAutoUpdate;
    }

    public WanIPv4Params getIpv4() {
        return this.ipv4;
    }

    public WanIPv6Params getIpv6() {
        return this.ipv6;
    }

    public QsIspBean getIsp() {
        return this.isp;
    }

    public EnumOperationMode getOperationMode() {
        return this.operationMode;
    }

    public int getReCount() {
        return this.reCount;
    }

    public QsWirelessBean getWireless() {
        return this.wireless;
    }

    public void setCpeProfile(CpeProfileBean cpeProfileBean) {
        this.cpeProfile = cpeProfileBean;
    }

    public void setEnableAutoBackup(Boolean bool) {
        this.enableAutoBackup = bool;
    }

    public void setEnableAutoUpdate(Boolean bool) {
        this.enableAutoUpdate = bool;
    }

    public void setIpv4(WanIPv4Params wanIPv4Params) {
        this.ipv4 = wanIPv4Params;
    }

    public void setIpv6(WanIPv6Params wanIPv6Params) {
        this.ipv6 = wanIPv6Params;
    }

    public void setIsp(QsIspBean qsIspBean) {
        this.isp = qsIspBean;
    }

    public void setOperationMode(EnumOperationMode enumOperationMode) {
        this.operationMode = enumOperationMode;
    }

    public void setReCount(int i10) {
        this.reCount = i10;
    }

    public void setWireless(QsWirelessBean qsWirelessBean) {
        this.wireless = qsWirelessBean;
    }
}
