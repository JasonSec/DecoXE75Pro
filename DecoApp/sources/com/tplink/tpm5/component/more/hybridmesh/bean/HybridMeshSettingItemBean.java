package com.tplink.tpm5.component.more.hybridmesh.bean;

public class HybridMeshSettingItemBean implements Comparable<HybridMeshSettingItemBean> {

    /* renamed from: a  reason: collision with root package name */
    private SettingCategory f63107a;

    /* renamed from: b  reason: collision with root package name */
    private SettingFeature f63108b;

    /* renamed from: c  reason: collision with root package name */
    private String f63109c;

    public enum SettingCategory {
        BACKUP,
        CONTROL
    }

    public enum SettingFeature {
        OFFLINE_DETECTION,
        BACKUP_DECO,
        INTERNET,
        DATA_SETTING,
        SMS,
        PIN_MANAGEMENT,
        EXTERNAL_ANTENNAS
    }

    public HybridMeshSettingItemBean(SettingCategory settingCategory, SettingFeature settingFeature) {
        this.f63109c = null;
        this.f63107a = settingCategory;
        this.f63108b = settingFeature;
    }

    public HybridMeshSettingItemBean(SettingCategory settingCategory, SettingFeature settingFeature, String str) {
        this.f63107a = settingCategory;
        this.f63108b = settingFeature;
        this.f63109c = str;
    }

    /* renamed from: a */
    public int compareTo(HybridMeshSettingItemBean hybridMeshSettingItemBean) {
        int ordinal;
        Enum enumR;
        SettingCategory settingCategory = this.f63107a;
        if (settingCategory == hybridMeshSettingItemBean.f63107a) {
            ordinal = this.f63108b.ordinal();
            enumR = hybridMeshSettingItemBean.f63108b;
        } else {
            ordinal = settingCategory.ordinal();
            enumR = hybridMeshSettingItemBean.f63107a;
        }
        return ordinal - enumR.ordinal();
    }

    public SettingCategory c() {
        return this.f63107a;
    }

    public String e() {
        return this.f63109c;
    }

    public SettingFeature g() {
        return this.f63108b;
    }

    public void h(SettingCategory settingCategory) {
        this.f63107a = settingCategory;
    }

    public void j(String str) {
        this.f63109c = str;
    }

    public void k(SettingFeature settingFeature) {
        this.f63108b = settingFeature;
    }
}
