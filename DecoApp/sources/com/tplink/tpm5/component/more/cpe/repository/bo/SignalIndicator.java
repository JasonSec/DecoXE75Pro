package com.tplink.tpm5.component.more.cpe.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class SignalIndicator implements Serializable {
    private String band;
    @SerializedName("is_primary_cell")
    private boolean isPrimaryCell;
    @SerializedName("network_type")
    private String networkType;
    private Integer rsrp;
    private Integer rsrq;
    private Integer rssi;
    @SerializedName("signal_strength")
    private Integer signalStrength;
    private Float snr;
    @SerializedName("tx_power")
    private Integer txPower;

    public String getBand() {
        return this.band;
    }

    public String getNetworkType() {
        return this.networkType;
    }

    public Integer getRsrp() {
        return this.rsrp;
    }

    public Integer getRsrq() {
        return this.rsrq;
    }

    public Integer getRssi() {
        return this.rssi;
    }

    public Integer getSignalStrength() {
        return this.signalStrength;
    }

    public Float getSnr() {
        return this.snr;
    }

    public Integer getTxPower() {
        return this.txPower;
    }

    public boolean isPrimaryCell() {
        return this.isPrimaryCell;
    }

    public void setBand(String str) {
        this.band = str;
    }

    public void setNetworkType(String str) {
        this.networkType = str;
    }

    public void setPrimaryCell(boolean z10) {
        this.isPrimaryCell = z10;
    }

    public void setRsrp(Integer num) {
        this.rsrp = num;
    }

    public void setRsrq(Integer num) {
        this.rsrq = num;
    }

    public void setRssi(Integer num) {
        this.rssi = num;
    }

    public void setSignalStrength(Integer num) {
        this.signalStrength = num;
    }

    public void setSnr(Float f10) {
        this.snr = f10;
    }

    public void setTxPower(Integer num) {
        this.txPower = num;
    }
}
