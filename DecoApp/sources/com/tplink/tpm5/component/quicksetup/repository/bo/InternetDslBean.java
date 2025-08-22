package com.tplink.tpm5.component.quicksetup.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class InternetDslBean implements Serializable {
    private QsIspBean isp;
    @SerializedName("xdsl_mode")
    private String mode;
    @SerializedName("username_append_supported")
    private Boolean usernameAppendSupported;

    public QsIspBean getIsp() {
        return this.isp;
    }

    public String getMode() {
        return this.mode;
    }

    public Boolean getUsernameAppendSupported() {
        return this.usernameAppendSupported;
    }

    public void setIsp(QsIspBean qsIspBean) {
        this.isp = qsIspBean;
    }

    public void setMode(String str) {
        this.mode = str;
    }

    public void setUsernameAppendSupported(Boolean bool) {
        this.usernameAppendSupported = bool;
    }
}
