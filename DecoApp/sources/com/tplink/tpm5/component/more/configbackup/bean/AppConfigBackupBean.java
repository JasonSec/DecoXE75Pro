package com.tplink.tpm5.component.more.configbackup.bean;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.configbackup.repository.bo.result.ConfigBackupSetResult;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsNickNameBean;

public class AppConfigBackupBean extends ConfigBackupSetResult {
    private static final long serialVersionUID = -3348489706819379982L;
    @SerializedName("nickname")
    QsNickNameBean nickNameBean;

    public QsNickNameBean getNickNameBean() {
        return this.nickNameBean;
    }

    public void setNickNameBean(QsNickNameBean qsNickNameBean) {
        this.nickNameBean = qsNickNameBean;
    }
}
