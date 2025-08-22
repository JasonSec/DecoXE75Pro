package com.tplink.tpm5.component.more.dslwan.repository.bo.params;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsDslWanBean;

public class DslWanParams {
    @SerializedName("dsl_wan")
    private QsDslWanBean dslWan;

    public DslWanParams() {
    }

    public DslWanParams(QsDslWanBean qsDslWanBean) {
        this.dslWan = qsDslWanBean;
    }

    public QsDslWanBean getDslWan() {
        return this.dslWan;
    }

    public void setDslWan(QsDslWanBean qsDslWanBean) {
        this.dslWan = qsDslWanBean;
    }
}
