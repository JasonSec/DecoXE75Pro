package com.tplink.tpm5.component.more.configbackup.repository.bo.result;

import com.google.gson.annotations.SerializedName;

public class ConfigBackupFileResult {
    @SerializedName("config_file")
    private String configFile;

    public String getConfigFile() {
        return this.configFile;
    }

    public void setConfigFile(String str) {
        this.configFile = str;
    }
}
