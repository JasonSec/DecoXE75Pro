package com.tplink.tmp.transport.tls.scp.bo;

import com.google.gson.annotations.SerializedName;

public class ScpControlParams {
    @SerializedName("file_status")
    private ScpFileStatusBean fileStatus;
    private String filename;
    private ScpFileOptionBean option;

    public ScpControlParams() {
    }

    public ScpControlParams(String str, ScpFileOptionBean scpFileOptionBean, ScpFileStatusBean scpFileStatusBean) {
        this.filename = str;
        this.option = scpFileOptionBean;
        this.fileStatus = scpFileStatusBean;
    }

    public ScpFileStatusBean getFileStatus() {
        return this.fileStatus;
    }

    public String getFilename() {
        return this.filename;
    }

    public ScpFileOptionBean getOption() {
        return this.option;
    }

    public void setFileStatus(ScpFileStatusBean scpFileStatusBean) {
        this.fileStatus = scpFileStatusBean;
    }

    public void setFilename(String str) {
        this.filename = str;
    }

    public void setOption(ScpFileOptionBean scpFileOptionBean) {
        this.option = scpFileOptionBean;
    }
}
