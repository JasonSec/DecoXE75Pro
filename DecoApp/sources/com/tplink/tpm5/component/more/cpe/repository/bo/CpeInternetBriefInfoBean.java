package com.tplink.tpm5.component.more.cpe.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class CpeInternetBriefInfoBean implements Serializable {
    @SerializedName("data_roaming")
    private Boolean dataRoaming;
    @SerializedName("location_optimize")
    private Boolean locationOptimize;
    @SerializedName("network_nr_mode_type")
    private String networkNrModeType;
    @SerializedName("network_type")
    private String networkType;
    private OperatorBean operator;
    @SerializedName("roaming_status")
    private Boolean roamingStatus;
    @SerializedName("signal_strength")
    private Integer signalStrength;
    @SerializedName("signal_strength_lte")
    private Integer signalStrengthLte;
    @SerializedName("signal_strength_nr")
    private Integer signalStrengthNr;
    @SerializedName("sim_status")
    private String simStatus;
    @SerializedName("voice_status")
    private String voiceStatus;

    public Boolean getDataRoaming() {
        return this.dataRoaming;
    }

    public Boolean getLocationOptimize() {
        return this.locationOptimize;
    }

    public String getNetworkNrModeType() {
        return this.networkNrModeType;
    }

    public String getNetworkType() {
        return this.networkType;
    }

    public OperatorBean getOperator() {
        return this.operator;
    }

    public Boolean getRoamingStatus() {
        return this.roamingStatus;
    }

    public Integer getSignalStrength() {
        return this.signalStrength;
    }

    public Integer getSignalStrengthLte() {
        return this.signalStrengthLte;
    }

    public Integer getSignalStrengthNr() {
        return this.signalStrengthNr;
    }

    public String getSimStatus() {
        return this.simStatus;
    }

    public String getVoiceStatus() {
        return this.voiceStatus;
    }

    public boolean isCpeSignalWeak() {
        Integer num = this.signalStrength;
        return num != null && num.intValue() <= 20;
    }

    public void setDataRoaming(Boolean bool) {
        this.dataRoaming = bool;
    }

    public void setLocationOptimize(Boolean bool) {
        this.locationOptimize = bool;
    }

    public void setNetworkNrModeType(String str) {
        this.networkNrModeType = str;
    }

    public void setNetworkType(String str) {
        this.networkType = str;
    }

    public void setOperator(OperatorBean operatorBean) {
        this.operator = operatorBean;
    }

    public void setRoamingStatus(Boolean bool) {
        this.roamingStatus = bool;
    }

    public void setSignalStrength(Integer num) {
        this.signalStrength = num;
    }

    public void setSignalStrengthLte(Integer num) {
        this.signalStrengthLte = num;
    }

    public void setSignalStrengthNr(Integer num) {
        this.signalStrengthNr = num;
    }

    public void setSimStatus(String str) {
        this.simStatus = str;
    }

    public void setVoiceStatus(String str) {
        this.voiceStatus = str;
    }
}
