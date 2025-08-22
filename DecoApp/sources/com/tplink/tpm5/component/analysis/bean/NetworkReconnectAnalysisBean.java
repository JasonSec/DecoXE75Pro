package com.tplink.tpm5.component.analysis.bean;

import com.google.gson.annotations.SerializedName;

public class NetworkReconnectAnalysisBean {
    @SerializedName("connect_result")
    private ConnectResultType connectResult;
    @SerializedName("connect_time")
    private long connectTime;
    @SerializedName("connect_type")
    private ConnectionType connectionType;
    @SerializedName("reconnect_type")
    private ReconnectType reconnectType;

    public NetworkReconnectAnalysisBean() {
    }

    public NetworkReconnectAnalysisBean(ReconnectType reconnectType2, ConnectionType connectionType2, long j10, ConnectResultType connectResultType) {
        this.reconnectType = reconnectType2;
        this.connectionType = connectionType2;
        this.connectTime = j10;
        this.connectResult = connectResultType;
    }

    public ConnectResultType getConnectResult() {
        return this.connectResult;
    }

    public long getConnectTime() {
        return this.connectTime;
    }

    public ConnectionType getConnectionType() {
        return this.connectionType;
    }

    public ReconnectType getReconnectType() {
        return this.reconnectType;
    }

    public void setConnectResult(ConnectResultType connectResultType) {
        this.connectResult = connectResultType;
    }

    public void setConnectTime(long j10) {
        this.connectTime = j10;
    }

    public void setConnectionType(ConnectionType connectionType2) {
        this.connectionType = connectionType2;
    }

    public void setReconnectType(ReconnectType reconnectType2) {
        this.reconnectType = reconnectType2;
    }
}
