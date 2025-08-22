package com.tplink.tpm5.component.quicksetup.bean;

import java.io.Serializable;

public class MeshISPInfoBean implements Serializable {
    private OnboardingDeviceModel ispDeviceModel;
    private String ispDisplayName;
    private String ispName;
    private String ispPassword;
    private String ispSSID;

    public MeshISPInfoBean() {
    }

    public MeshISPInfoBean(OnboardingDeviceModel onboardingDeviceModel, String str, String str2, String str3) {
        this.ispDeviceModel = onboardingDeviceModel;
        this.ispSSID = str;
        this.ispName = str2;
        this.ispDisplayName = str3;
    }

    public OnboardingDeviceModel getIspDeviceModel() {
        return this.ispDeviceModel;
    }

    public String getIspDisplayName() {
        return this.ispDisplayName;
    }

    public String getIspName() {
        return this.ispName;
    }

    public String getIspPassword() {
        return this.ispPassword;
    }

    public String getIspSSID() {
        return this.ispSSID;
    }

    public void setIspDeviceModel(OnboardingDeviceModel onboardingDeviceModel) {
        this.ispDeviceModel = onboardingDeviceModel;
    }

    public void setIspDisplayName(String str) {
        this.ispDisplayName = str;
    }

    public void setIspName(String str) {
        this.ispName = str;
    }

    public void setIspPassword(String str) {
        this.ispPassword = str;
    }

    public void setIspSSID(String str) {
        this.ispSSID = str;
    }
}
