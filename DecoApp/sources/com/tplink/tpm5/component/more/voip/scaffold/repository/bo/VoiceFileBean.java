package com.tplink.tpm5.component.more.voip.scaffold.repository.bo;

public class VoiceFileBean {
    private String audioId;
    private int errorCode;
    private String voiceFilePath;

    public VoiceFileBean() {
        this.errorCode = 0;
    }

    public VoiceFileBean(String str, int i10) {
        this.audioId = str;
        this.errorCode = i10;
    }

    public VoiceFileBean(String str, String str2) {
        this.errorCode = 0;
        this.audioId = str;
        this.voiceFilePath = str2;
    }

    public String getAudioId() {
        return this.audioId;
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public String getVoiceFilePath() {
        return this.voiceFilePath;
    }

    public void setAudioId(String str) {
        this.audioId = str;
    }

    public void setErrorCode(int i10) {
        this.errorCode = i10;
    }

    public void setVoiceFilePath(String str) {
        this.voiceFilePath = str;
    }
}
