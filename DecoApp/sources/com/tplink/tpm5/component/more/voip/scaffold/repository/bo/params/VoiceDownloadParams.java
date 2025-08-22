package com.tplink.tpm5.component.more.voip.scaffold.repository.bo.params;

import com.google.gson.annotations.SerializedName;

public class VoiceDownloadParams {
    @SerializedName("audio_file_id")
    private String audioFileId;
    @SerializedName("remote_access")
    boolean remoteAccess;

    public VoiceDownloadParams() {
    }

    public VoiceDownloadParams(String str, boolean z10) {
        this.audioFileId = str;
        this.remoteAccess = z10;
    }

    public String getAudioFileId() {
        return this.audioFileId;
    }

    public boolean isRemoteAccess() {
        return this.remoteAccess;
    }

    public void setAudioFileId(String str) {
        this.audioFileId = str;
    }

    public void setRemoteAccess(boolean z10) {
        this.remoteAccess = z10;
    }
}
