package com.tplink.tpm5.component.more.wireless.bean;

import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessGuestBean;
import java.io.Serializable;
import java.util.List;

public class WirelessSettingAdvancedBean implements Serializable {
    private static final long serialVersionUID = -6704477594331722543L;
    private List<String> band;
    private List<List<String>> bandList;
    private WirelessGuestBean.BandwidthLimit bandwidthLimit;
    private int currentNetworkMode;
    private Boolean enable2G4;
    private Boolean enable5G1;
    private Boolean enable5G2;
    private Boolean enable6G1;
    private Boolean enable6G2;
    private String encryptionMode;
    private Boolean hideSSID;
    private Boolean isCombineAdvance;
    private Boolean isGuestNetwork;
    private Boolean isHostNetwork;
    private Boolean isIsolation;
    private Integer vlanID;

    public List<String> getBand() {
        return this.band;
    }

    public List<List<String>> getBandList() {
        return this.bandList;
    }

    public WirelessGuestBean.BandwidthLimit getBandwidthLimit() {
        return this.bandwidthLimit;
    }

    public Boolean getCombineAdvance() {
        return this.isCombineAdvance;
    }

    public int getCurrentNetworkMode() {
        return this.currentNetworkMode;
    }

    public Boolean getEnable2G4() {
        return this.enable2G4;
    }

    public Boolean getEnable5G1() {
        return this.enable5G1;
    }

    public Boolean getEnable5G2() {
        return this.enable5G2;
    }

    public Boolean getEnable6G1() {
        return this.enable6G1;
    }

    public Boolean getEnable6G2() {
        return this.enable6G2;
    }

    public String getEncryptionMode() {
        return this.encryptionMode;
    }

    public Boolean getGuestNetwork() {
        return this.isGuestNetwork;
    }

    public Boolean getHideSSID() {
        return this.hideSSID;
    }

    public Boolean getHostNetwork() {
        return this.isHostNetwork;
    }

    public Boolean getIsolation() {
        return this.isIsolation;
    }

    public Integer getVlanID() {
        return this.vlanID;
    }

    public boolean isCombineAdvance() {
        return Boolean.TRUE.equals(this.isCombineAdvance);
    }

    public boolean isEnable2G4() {
        return Boolean.TRUE.equals(this.enable2G4);
    }

    public boolean isEnable5G1() {
        return Boolean.TRUE.equals(this.enable5G1);
    }

    public boolean isEnable5G2() {
        return Boolean.TRUE.equals(this.enable5G2);
    }

    public boolean isEnable6G1() {
        return Boolean.TRUE.equals(this.enable6G1);
    }

    public boolean isEnable6G2() {
        return Boolean.TRUE.equals(this.enable6G2);
    }

    public boolean isGuestNetwork() {
        Boolean bool = this.isGuestNetwork;
        return bool != null && bool.booleanValue();
    }

    public boolean isHideSSID() {
        Boolean bool = this.hideSSID;
        return bool != null && bool.booleanValue();
    }

    public boolean isHostNetwork() {
        Boolean bool = this.isHostNetwork;
        return bool != null && bool.booleanValue();
    }

    public void setBand(List<String> list) {
        this.band = list;
    }

    public void setBandList(List<List<String>> list) {
        this.bandList = list;
    }

    public void setBandwidthLimit(WirelessGuestBean.BandwidthLimit bandwidthLimit2) {
        this.bandwidthLimit = bandwidthLimit2;
    }

    public void setCombineAdvance(Boolean bool) {
        this.isCombineAdvance = bool;
    }

    public void setCurrentNetworkMode(int i10) {
        this.currentNetworkMode = i10;
    }

    public void setEnable2G4(Boolean bool) {
        this.enable2G4 = bool;
    }

    public void setEnable5G1(Boolean bool) {
        this.enable5G1 = bool;
    }

    public void setEnable5G2(Boolean bool) {
        this.enable5G2 = bool;
    }

    public void setEnable6G1(Boolean bool) {
        this.enable6G1 = bool;
    }

    public void setEnable6G2(Boolean bool) {
        this.enable6G2 = bool;
    }

    public void setEncryptionMode(String str) {
        this.encryptionMode = str;
    }

    public void setGuestNetwork(Boolean bool) {
        this.isGuestNetwork = bool;
    }

    public void setHideSSID(boolean z10) {
        this.hideSSID = Boolean.valueOf(z10);
    }

    public void setHostNetwork(Boolean bool) {
        this.isHostNetwork = bool;
    }

    public void setIsolation(Boolean bool) {
        this.isIsolation = bool;
    }

    public void setVlanID(Integer num) {
        this.vlanID = num;
    }
}
