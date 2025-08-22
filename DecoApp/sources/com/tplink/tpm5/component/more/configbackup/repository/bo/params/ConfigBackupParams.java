package com.tplink.tpm5.component.more.configbackup.repository.bo.params;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.Base64TypeAdapter;

public class ConfigBackupParams {
    @SerializedName("config_file")
    private String configFile;
    @JsonAdapter(Base64TypeAdapter.class)
    private String pin;

    public ConfigBackupParams(String str) {
        this.pin = str;
    }

    public ConfigBackupParams(String str, String str2) {
        this.pin = str;
        this.configFile = str2;
    }

    public String getConfigFile() {
        return this.configFile;
    }

    public String getPin() {
        return this.pin;
    }

    public void setConfigFile(String str) {
        this.configFile = str;
    }

    public void setPin(String str) {
        this.pin = str;
    }
}
