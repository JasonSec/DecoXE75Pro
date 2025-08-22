package com.tplink.tpm5.component.network.message.bean;

import com.tplink.tpm5.component.more.firmware.repository.bo.LatestFirmwareBean;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType;
import java.io.Serializable;

public class CenterMessage implements Serializable {
    private String attackType;
    private String clientType;
    private String content;
    private String entryContent;
    private String exceptionDeviceId;
    private int extraTime;
    private ClientBean freshClient;
    private boolean hasRead = false;
    private boolean isApproveLoading;
    private boolean isApproved;
    private boolean isClosed;
    private boolean isProcessed;
    private boolean isRejectLoading;
    private LatestFirmwareBean latestFirmware;
    private String mac;
    private String messageId;
    private EnumTMPMessageType messageType = null;
    private String networkExceptionType = "";
    private String ownerId;
    private String ownerName;
    private String recvTime;
    private String reportWeeklyRange;
    private String someErrorType = "";
    private String taskId;
    private String website;

    public String getAttackType() {
        return this.attackType;
    }

    public String getClientType() {
        return this.clientType;
    }

    public String getContent() {
        return this.content;
    }

    public String getEntryContent() {
        return this.entryContent;
    }

    public String getExceptionDeviceId() {
        return this.exceptionDeviceId;
    }

    public int getExtraTime() {
        return this.extraTime;
    }

    public ClientBean getFreshClient() {
        return this.freshClient;
    }

    public LatestFirmwareBean getLatestFirmware() {
        return this.latestFirmware;
    }

    public String getMac() {
        return this.mac;
    }

    public String getMessageId() {
        return this.messageId;
    }

    public EnumTMPMessageType getMessageType() {
        return this.messageType;
    }

    public String getNetworkExceptionType() {
        return this.networkExceptionType;
    }

    public String getOwnerId() {
        return this.ownerId;
    }

    public String getOwnerName() {
        return this.ownerName;
    }

    public String getRecvTime() {
        return this.recvTime;
    }

    public String getReportWeeklyRange() {
        return this.reportWeeklyRange;
    }

    public String getSomeErrorType() {
        return this.someErrorType;
    }

    public String getTaskId() {
        return this.taskId;
    }

    public String getWebsite() {
        return this.website;
    }

    public boolean isApproveLoading() {
        return this.isApproveLoading;
    }

    public boolean isApproved() {
        return this.isApproved;
    }

    public boolean isClosed() {
        return this.isClosed;
    }

    public boolean isHasRead() {
        return this.hasRead;
    }

    public boolean isProcessed() {
        return this.isProcessed;
    }

    public boolean isRejectLoading() {
        return this.isRejectLoading;
    }

    public void setApproveLoading(boolean z10) {
        this.isApproveLoading = z10;
    }

    public void setApproved(boolean z10) {
        this.isApproved = z10;
    }

    public void setAttackType(String str) {
        this.attackType = str;
    }

    public void setClientType(String str) {
        this.clientType = str;
    }

    public void setClosed(boolean z10) {
        this.isClosed = z10;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setEntryContent(String str) {
        this.entryContent = str;
    }

    public void setExceptionDeviceId(String str) {
        this.exceptionDeviceId = str;
    }

    public void setExtraTime(int i10) {
        this.extraTime = i10;
    }

    public void setFreshClient(ClientBean clientBean) {
        this.freshClient = clientBean;
    }

    public void setHasRead(boolean z10) {
        this.hasRead = z10;
    }

    public void setLatestFirmware(LatestFirmwareBean latestFirmwareBean) {
        this.latestFirmware = latestFirmwareBean;
    }

    public void setMac(String str) {
        this.mac = str;
    }

    public void setMessageId(String str) {
        this.messageId = str;
    }

    public void setMessageType(EnumTMPMessageType enumTMPMessageType) {
        this.messageType = enumTMPMessageType;
    }

    public void setNetworkExceptionType(String str) {
        this.networkExceptionType = str;
    }

    public void setOwnerId(String str) {
        this.ownerId = str;
    }

    public void setOwnerName(String str) {
        this.ownerName = str;
    }

    public void setProcessed(boolean z10) {
        this.isProcessed = z10;
    }

    public void setRecvTime(String str) {
        this.recvTime = str;
    }

    public void setRejectLoading(boolean z10) {
        this.isRejectLoading = z10;
    }

    public void setReportWeeklyRange(String str) {
        this.reportWeeklyRange = str;
    }

    public void setSomeErrorType(String str) {
        this.someErrorType = str;
    }

    public void setTaskId(String str) {
        this.taskId = str;
    }

    public void setWebsite(String str) {
        this.website = str;
    }
}
