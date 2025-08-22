package com.tplink.tpm5.component.quicksetup.repository.bo.params;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsCloudAccountBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsReplaceFapDeviceBean;
import java.util.List;

public class QsReplaceFapParams {
    @SerializedName("cloud_account")
    private QsCloudAccountBean cloudAccount;
    @SerializedName("device_list")
    private List<QsReplaceFapDeviceBean> deviceList;

    public QsReplaceFapParams() {
    }

    public QsReplaceFapParams(List<QsReplaceFapDeviceBean> list, QsCloudAccountBean qsCloudAccountBean) {
        this.deviceList = list;
        this.cloudAccount = qsCloudAccountBean;
    }

    public QsCloudAccountBean getCloudAccount() {
        return this.cloudAccount;
    }

    public List<QsReplaceFapDeviceBean> getDeviceList() {
        return this.deviceList;
    }

    public void setCloudAccount(QsCloudAccountBean qsCloudAccountBean) {
        this.cloudAccount = qsCloudAccountBean;
    }

    public void setDeviceList(List<QsReplaceFapDeviceBean> list) {
        this.deviceList = list;
    }
}
