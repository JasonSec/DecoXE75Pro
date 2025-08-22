package com.tplink.tpm5.component.network.device.bean;

import java.io.Serializable;
import java.util.List;

public class DeviceStatusBean implements Serializable {
    private int statusComment;
    private List<Integer> statusCommentList;
    private List<DeviceStatusMessage> statusMessages;
    private int statusTitle;
    private int statusType;

    public int getStatusComment() {
        return this.statusComment;
    }

    public List<Integer> getStatusCommentList() {
        return this.statusCommentList;
    }

    public List<DeviceStatusMessage> getStatusMessages() {
        return this.statusMessages;
    }

    public int getStatusTitle() {
        return this.statusTitle;
    }

    public int getStatusType() {
        return this.statusType;
    }

    public void setStatusComment(int i10) {
        this.statusComment = i10;
    }

    public void setStatusCommentList(List<Integer> list) {
        this.statusCommentList = list;
    }

    public void setStatusMessages(List<DeviceStatusMessage> list) {
        this.statusMessages = list;
    }

    public void setStatusTitle(int i10) {
        this.statusTitle = i10;
    }

    public void setStatusType(int i10) {
        this.statusType = i10;
    }
}
