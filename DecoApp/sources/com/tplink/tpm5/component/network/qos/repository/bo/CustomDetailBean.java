package com.tplink.tpm5.component.network.qos.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class CustomDetailBean implements Serializable, Cloneable {
    private EnumQosCustomLevel chat;
    private EnumQosCustomLevel download;
    @SerializedName("file_transfer")
    private EnumQosCustomLevel fileTransfer;
    private EnumQosCustomLevel game;
    private EnumQosCustomLevel media;
    @SerializedName("online_conference")
    private EnumQosCustomLevel onlineConference;
    private EnumQosCustomLevel social;
    @SerializedName("streaming_media")
    private EnumQosCustomLevel streamingMedia;
    private EnumQosCustomLevel surf;

    public CustomDetailBean clone() {
        try {
            return (CustomDetailBean) super.clone();
        } catch (CloneNotSupportedException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public EnumQosCustomLevel getChat() {
        return this.chat;
    }

    public EnumQosCustomLevel getDownload() {
        return this.download;
    }

    public EnumQosCustomLevel getFileTransfer() {
        return this.fileTransfer;
    }

    public EnumQosCustomLevel getGame() {
        return this.game;
    }

    public EnumQosCustomLevel getMedia() {
        return this.media;
    }

    public EnumQosCustomLevel getOnlineConference() {
        return this.onlineConference;
    }

    public EnumQosCustomLevel getSocial() {
        return this.social;
    }

    public EnumQosCustomLevel getStreamingMedia() {
        return this.streamingMedia;
    }

    public EnumQosCustomLevel getSurf() {
        return this.surf;
    }

    public void setChat(EnumQosCustomLevel enumQosCustomLevel) {
        this.chat = enumQosCustomLevel;
    }

    public void setDownload(EnumQosCustomLevel enumQosCustomLevel) {
        this.download = enumQosCustomLevel;
    }

    public void setFileTransfer(EnumQosCustomLevel enumQosCustomLevel) {
        this.fileTransfer = enumQosCustomLevel;
    }

    public void setGame(EnumQosCustomLevel enumQosCustomLevel) {
        this.game = enumQosCustomLevel;
    }

    public void setMedia(EnumQosCustomLevel enumQosCustomLevel) {
        this.media = enumQosCustomLevel;
    }

    public void setOnlineConference(EnumQosCustomLevel enumQosCustomLevel) {
        this.onlineConference = enumQosCustomLevel;
    }

    public void setSocial(EnumQosCustomLevel enumQosCustomLevel) {
        this.social = enumQosCustomLevel;
    }

    public void setStreamingMedia(EnumQosCustomLevel enumQosCustomLevel) {
        this.streamingMedia = enumQosCustomLevel;
    }

    public void setSurf(EnumQosCustomLevel enumQosCustomLevel) {
        this.surf = enumQosCustomLevel;
    }
}
