package com.tplink.tpm5.component.network.scan.repository.bo;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

public class WifiPwdStrengthBean {
    private String band;
    private boolean enable;
    private String encryption;
    private int strength;

    @Retention(RetentionPolicy.SOURCE)
    public @interface WifiPwdStrengthBand {
        public static final String PWD_STRENGTH_BAND_2_4 = "2.4G";
        public static final String PWD_STRENGTH_BAND_5 = "5G";
        public static final String PWD_STRENGTH_BAND_5_1 = "5G_1";
        public static final String PWD_STRENGTH_BAND_5_2 = "5G_2";
        public static final String PWD_STRENGTH_BAND_6 = "6G";
        public static final String PWD_STRENGTH_BAND_6_2 = "6G_2";
    }

    public String getBand() {
        return this.band;
    }

    public String getEncryption() {
        return this.encryption;
    }

    public int getStrength() {
        return this.strength;
    }

    public boolean isEnable() {
        return this.enable;
    }

    public void setBand(String str) {
        this.band = str;
    }

    public void setEnable(boolean z10) {
        this.enable = z10;
    }

    public void setEncryption(String str) {
        this.encryption = str;
    }

    public void setStrength(int i10) {
        this.strength = i10;
    }
}
