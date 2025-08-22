package com.tplink.tpm5.component.more.firmware.repository.bo;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.libtpnetwork.mesh.repository.bo.Base64TypeAdapter;
import java.io.Serializable;
import java.util.List;

public class LatestFirmwareBean implements Serializable {
    public static final int UPDATE_TYPE_EXTREMELY_IMPORTANT = 3;
    public static final int UPDATE_TYPE_IMPORTANT = 2;
    public static final int UPDATE_TYPE_NORMAL = 1;
    @SerializedName("device_id_list")
    private List<String> deviceIdList;
    @SerializedName("device_model")
    private String deviceModel;
    @SerializedName("file_size")
    private int fileSize;
    @SerializedName("hw_id")
    private String hwId;
    @SerializedName("is_deco_device")
    private Boolean isDecoDevice;
    @JsonAdapter(Base64TypeAdapter.class)
    private String name;
    @SerializedName("need_force_upgrade")
    private Boolean needForceUpgrade;
    @SerializedName("need_to_download")
    private Boolean needToDownload;
    @SerializedName("need_to_upgrade")
    private boolean needToUpgrade;
    @SerializedName("oem_id")
    private String oemId;
    @SerializedName("release_date")
    private String releaseDate;
    @SerializedName("release_note")
    @JsonAdapter(Base64TypeAdapter.class)
    private String releaseNote;
    @SerializedName("type")
    private int updateType;
    @JsonAdapter(Base64TypeAdapter.class)
    private String version;

    public Boolean getDecoDevice() {
        return this.isDecoDevice;
    }

    public List<String> getDeviceIdList() {
        return this.deviceIdList;
    }

    public String getDeviceModel() {
        return this.deviceModel;
    }

    public int getFileSize() {
        return this.fileSize;
    }

    public String getHwId() {
        return this.hwId;
    }

    public String getName() {
        return this.name;
    }

    public Boolean getNeedForceUpgrade() {
        return this.needForceUpgrade;
    }

    public Boolean getNeedToDownload() {
        return this.needToDownload;
    }

    public String getOemId() {
        return this.oemId;
    }

    public String getReleaseDate() {
        return this.releaseDate;
    }

    public String getReleaseNote() {
        return this.releaseNote;
    }

    public int getUpdateType() {
        return this.updateType;
    }

    public String getVersion() {
        return this.version;
    }

    public boolean isForceUpgradeNeeded() {
        return this.updateType >= 3;
    }

    public boolean isNeedForceUpgrade() {
        return Boolean.TRUE.equals(this.needForceUpgrade);
    }

    public boolean isNeedToDownload() {
        Boolean bool = this.needToDownload;
        return bool == null || Boolean.TRUE.equals(bool);
    }

    public boolean isNeedToUpgrade() {
        return this.needToUpgrade;
    }

    public void setDecoDevice(Boolean bool) {
        this.isDecoDevice = bool;
    }

    public void setDeviceIdList(List<String> list) {
        this.deviceIdList = list;
    }

    public void setDeviceModel(String str) {
        this.deviceModel = str;
    }

    public void setFileSize(int i10) {
        this.fileSize = i10;
    }

    public void setHwId(String str) {
        this.hwId = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setNeedForceUpgrade(Boolean bool) {
        this.needForceUpgrade = bool;
    }

    public void setNeedToDownload(Boolean bool) {
        this.needToDownload = bool;
    }

    public void setNeedToUpgrade(boolean z10) {
        this.needToUpgrade = z10;
    }

    public void setOemId(String str) {
        this.oemId = str;
    }

    public void setReleaseDate(String str) {
        this.releaseDate = str;
    }

    public void setReleaseNote(String str) {
        this.releaseNote = str;
    }

    public void setUpdateType(int i10) {
        this.updateType = i10;
    }

    public void setVersion(String str) {
        this.version = str;
    }
}
