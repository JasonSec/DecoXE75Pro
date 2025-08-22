package com.tplink.tpm5.component.more.wireless.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

public class WirelessBandBean implements Serializable {
    @SerializedName("amazon_ffs")
    private WirelessFFSBean amazonFFS;
    private WirelessBackhaulBean backhaul;
    private WirelessGuestBean guest;
    private WirelessHostBean host;
    private WirelessIoTBean iot;
    private WirelessRadioBean radio;
    private transient long timestamp = System.currentTimeMillis();

    @Retention(RetentionPolicy.SOURCE)
    public @interface Encryption {
        public static final String NONE = "none";
        public static final String OWE = "owe";
        public static final String WPA2 = "wpa2";
        public static final String WPA2_WPA = "wpa2+wpa";
        public static final String WPA3 = "wpa3";
        public static final String WPA3_WPA2 = "wpa3+wpa2";
    }

    public static boolean enableIoTOnboardingEncryptionMode(String str) {
        return "none".equals(str) || "wpa2+wpa".equals(str) || "wpa2".equals(str) || "wpa3+wpa2".equals(str);
    }

    public WirelessFFSBean getAmazonFFS() {
        return this.amazonFFS;
    }

    public WirelessBackhaulBean getBackhaul() {
        return this.backhaul;
    }

    public WirelessGuestBean getGuest() {
        return this.guest;
    }

    public WirelessHostBean getHost() {
        return this.host;
    }

    public WirelessIoTBean getIot() {
        return this.iot;
    }

    public WirelessRadioBean getRadio() {
        return this.radio;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public boolean isGuestEnable() {
        WirelessGuestBean wirelessGuestBean = this.guest;
        return wirelessGuestBean != null && wirelessGuestBean.isEnable();
    }

    public boolean isHostEnable() {
        WirelessHostBean wirelessHostBean = this.host;
        return wirelessHostBean != null && wirelessHostBean.isEnable();
    }

    public boolean isIoTEnable() {
        WirelessIoTBean wirelessIoTBean = this.iot;
        return wirelessIoTBean != null && wirelessIoTBean.isEnable();
    }

    public boolean isWirelessBandEnable() {
        return isHostEnable() || isGuestEnable() || isIoTEnable();
    }

    public void setAmazonFFS(WirelessFFSBean wirelessFFSBean) {
        this.amazonFFS = wirelessFFSBean;
    }

    public void setBackhaul(WirelessBackhaulBean wirelessBackhaulBean) {
        this.backhaul = wirelessBackhaulBean;
    }

    public void setGuest(WirelessGuestBean wirelessGuestBean) {
        this.guest = wirelessGuestBean;
    }

    public void setHost(WirelessHostBean wirelessHostBean) {
        this.host = wirelessHostBean;
    }

    public void setIot(WirelessIoTBean wirelessIoTBean) {
        this.iot = wirelessIoTBean;
    }

    public void setRadio(WirelessRadioBean wirelessRadioBean) {
        this.radio = wirelessRadioBean;
    }

    public void setTimestamp(long j10) {
        this.timestamp = j10;
    }
}
