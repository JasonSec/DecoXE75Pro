package com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result;

import com.google.gson.annotations.SerializedName;

public class VoiceDownloadResult {
    @SerializedName("audio_file")
    private String audioFile;
    @SerializedName("iv_key")
    private String ivKey;
    @SerializedName("port")
    private Integer port;
    @SerializedName("protocol")
    private String protocol;
    @SerializedName("raw_key")
    private String rawKey;

    public VoiceDownloadResult() {
    }

    public VoiceDownloadResult(String str, String str2, String str3) {
        this.audioFile = str;
        this.rawKey = str2;
        this.ivKey = str3;
    }

    public String getAudioFile() {
        return this.audioFile;
    }

    public String getIvKey() {
        return this.ivKey;
    }

    public Integer getPort() {
        return this.port;
    }

    public String getProtocol() {
        return this.protocol;
    }

    public String getRawKey() {
        return this.rawKey;
    }

    public void setAudioFile(String str) {
        this.audioFile = str;
    }

    public void setIvKey(String str) {
        this.ivKey = str;
    }

    public void setPort(Integer num) {
        this.port = num;
    }

    public void setProtocol(String str) {
        this.protocol = str;
    }

    public void setRawKey(String str) {
        this.rawKey = str;
    }
}
