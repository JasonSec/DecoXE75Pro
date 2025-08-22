package com.tplink.tpm5.component.quicksetup.repository.bo.params;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.firmware.repository.bo.AutoUpdateBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsCloudAccountBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsDateTimeBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsNickNameBean;

public class QsEasyMeshAgentParams {
    @SerializedName("firmware")
    private AutoUpdateBean autoUpdate;
    @SerializedName("cloud_account")
    private QsCloudAccountBean cloudAccount;
    @SerializedName("date_time")
    private QsDateTimeBean dateTime;
    private QsNickNameBean nickname;

    public QsEasyMeshAgentParams() {
    }

    public QsEasyMeshAgentParams(QsNickNameBean qsNickNameBean, QsDateTimeBean qsDateTimeBean, AutoUpdateBean autoUpdateBean, QsCloudAccountBean qsCloudAccountBean) {
        this.nickname = qsNickNameBean;
        this.dateTime = qsDateTimeBean;
        this.autoUpdate = autoUpdateBean;
        this.cloudAccount = qsCloudAccountBean;
    }

    public AutoUpdateBean getAutoUpdate() {
        return this.autoUpdate;
    }

    public QsCloudAccountBean getCloudAccount() {
        return this.cloudAccount;
    }

    public QsDateTimeBean getDateTime() {
        return this.dateTime;
    }

    public QsNickNameBean getNickname() {
        return this.nickname;
    }

    public void setAutoUpdate(AutoUpdateBean autoUpdateBean) {
        this.autoUpdate = autoUpdateBean;
    }

    public void setCloudAccount(QsCloudAccountBean qsCloudAccountBean) {
        this.cloudAccount = qsCloudAccountBean;
    }

    public void setDateTime(QsDateTimeBean qsDateTimeBean) {
        this.dateTime = qsDateTimeBean;
    }

    public void setNickname(QsNickNameBean qsNickNameBean) {
        this.nickname = qsNickNameBean;
    }
}
