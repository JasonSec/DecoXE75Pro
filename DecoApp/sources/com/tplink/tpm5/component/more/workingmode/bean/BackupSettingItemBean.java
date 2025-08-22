package com.tplink.tpm5.component.more.workingmode.bean;

public class BackupSettingItemBean implements Comparable<BackupSettingItemBean> {

    /* renamed from: a  reason: collision with root package name */
    private SettingCategory f71939a;

    /* renamed from: b  reason: collision with root package name */
    private SettingFeature f71940b;

    /* renamed from: c  reason: collision with root package name */
    private String f71941c;

    public enum SettingCategory {
        BACKUP,
        CONTROL,
        WAN_PORT
    }

    public enum SettingFeature {
        OFFLINE_DETECTION,
        INTERNET,
        DATA_SETTING,
        SMS,
        PIN_MANAGEMENT,
        EXTERNAL_ANTENNAS,
        FIXED_WAN_PORT
    }

    public BackupSettingItemBean(SettingCategory settingCategory, SettingFeature settingFeature) {
        this.f71941c = null;
        this.f71939a = settingCategory;
        this.f71940b = settingFeature;
    }

    public BackupSettingItemBean(SettingCategory settingCategory, SettingFeature settingFeature, String str) {
        this.f71939a = settingCategory;
        this.f71940b = settingFeature;
        this.f71941c = str;
    }

    /* renamed from: a */
    public int compareTo(BackupSettingItemBean backupSettingItemBean) {
        int ordinal;
        Enum enumR;
        SettingCategory settingCategory = this.f71939a;
        if (settingCategory == backupSettingItemBean.f71939a) {
            ordinal = this.f71940b.ordinal();
            enumR = backupSettingItemBean.f71940b;
        } else {
            ordinal = settingCategory.ordinal();
            enumR = backupSettingItemBean.f71939a;
        }
        return ordinal - enumR.ordinal();
    }

    public SettingCategory c() {
        return this.f71939a;
    }

    public String e() {
        return this.f71941c;
    }

    public SettingFeature g() {
        return this.f71940b;
    }

    public void h(SettingCategory settingCategory) {
        this.f71939a = settingCategory;
    }

    public void j(String str) {
        this.f71941c = str;
    }

    public void k(SettingFeature settingFeature) {
        this.f71940b = settingFeature;
    }
}
