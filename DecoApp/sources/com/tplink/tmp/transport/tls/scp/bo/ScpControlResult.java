package com.tplink.tmp.transport.tls.scp.bo;

import com.google.gson.annotations.SerializedName;

public class ScpControlResult {
    @SerializedName("file_status")
    private ScpFileStatusBean fileStatus;

    public ScpFileStatusBean getFileStatus() {
        return this.fileStatus;
    }

    public void setFileStatus(ScpFileStatusBean scpFileStatusBean) {
        this.fileStatus = scpFileStatusBean;
    }
}
