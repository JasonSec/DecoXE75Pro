package com.tplink.tpm5.component.network.message.repository.bo.content;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class LatestFirmwareContentV2 implements Serializable {
    @SerializedName("device_model")
    private String deviceModel;
    @SerializedName("file_size")
    private String fileSize;
    @SerializedName("hw_id")
    private String hardwareId;
    @SerializedName("name")
    private String name;
    @SerializedName("need_force_upgrade")
    private boolean needForceUpgrade;
    @SerializedName("need_to_download")
    private boolean needToDownload;
    @SerializedName("need_to_upgrade")
    private boolean needToUpgrade;
    @SerializedName("oem_id")
    private String oemId;
    @SerializedName("release_note")
    private String releaseNote;
    @SerializedName("version")
    private String version;

    public LatestFirmwareContentV2(String str, String str2, String str3) {
        this.releaseNote = str;
        this.deviceModel = str2;
        this.version = str3;
    }

    public String getDeviceModel() {
        return this.deviceModel;
    }

    public String getFileSize() {
        return this.fileSize;
    }

    public String getHardwareId() {
        return this.hardwareId;
    }

    public String getName() {
        return this.name;
    }

    public String getOemId() {
        return this.oemId;
    }

    public String getReleaseNote() {
        return this.releaseNote;
    }

    public String getVersion() {
        return this.version;
    }

    public boolean isNeedForceUpgrade() {
        return this.needForceUpgrade;
    }

    public boolean isNeedToDownload() {
        return this.needToDownload;
    }

    public boolean isNeedToUpgrade() {
        return this.needToUpgrade;
    }

    public void setDeviceModel(String str) {
        this.deviceModel = str;
    }

    public void setFileSize(String str) {
        this.fileSize = str;
    }

    public void setHardwareId(String str) {
        this.hardwareId = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setNeedForceUpgrade(boolean z10) {
        this.needForceUpgrade = z10;
    }

    public void setNeedToDownload(boolean z10) {
        this.needToDownload = z10;
    }

    public void setNeedToUpgrade(boolean z10) {
        this.needToUpgrade = z10;
    }

    public void setOemId(String str) {
        this.oemId = str;
    }

    public void setReleaseNote(String str) {
        this.releaseNote = str;
    }

    public void setVersion(String str) {
        this.version = str;
    }
}
