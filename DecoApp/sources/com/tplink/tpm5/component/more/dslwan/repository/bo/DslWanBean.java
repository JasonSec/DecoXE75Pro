package com.tplink.tpm5.component.more.dslwan.repository.bo;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsDslWanBean;

public class DslWanBean {
    @SerializedName("dsl_wan")
    private QsDslWanBean dslWan;
    @SerializedName("trained_xdsl_mode")
    private String trainedMode;

    public QsDslWanBean getDslWan() {
        return this.dslWan;
    }

    public String getTrainedMode() {
        return this.trainedMode;
    }

    public void setDslWan(QsDslWanBean qsDslWanBean) {
        this.dslWan = qsDslWanBean;
    }

    public void setTrainedMode(String str) {
        this.trainedMode = str;
    }
}
