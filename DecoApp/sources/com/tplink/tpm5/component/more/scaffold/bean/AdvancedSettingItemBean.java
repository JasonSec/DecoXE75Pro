package com.tplink.tpm5.component.more.scaffold.bean;

import androidx.annotation.NonNull;

public class AdvancedSettingItemBean implements Comparable<AdvancedSettingItemBean> {

    /* renamed from: a  reason: collision with root package name */
    private final SettingCategory f64742a;

    /* renamed from: b  reason: collision with root package name */
    private final MoreFunctionComponent f64743b;

    /* renamed from: c  reason: collision with root package name */
    private final int f64744c;

    /* renamed from: d  reason: collision with root package name */
    private String f64745d;

    public enum SettingCategory {
        NETWORK,
        IP,
        LAN,
        CONTROL,
        PORT
    }

    public AdvancedSettingItemBean(SettingCategory settingCategory, MoreFunctionComponent moreFunctionComponent) {
        this(settingCategory, moreFunctionComponent, -1);
    }

    public AdvancedSettingItemBean(SettingCategory settingCategory, MoreFunctionComponent moreFunctionComponent, int i10) {
        this.f64742a = settingCategory;
        this.f64743b = moreFunctionComponent;
        this.f64744c = i10;
    }

    /* renamed from: a */
    public int compareTo(@NonNull AdvancedSettingItemBean advancedSettingItemBean) {
        int ordinal;
        Enum enumR;
        SettingCategory settingCategory = this.f64742a;
        if (settingCategory == advancedSettingItemBean.f64742a) {
            ordinal = this.f64743b.ordinal();
            enumR = advancedSettingItemBean.f64743b;
        } else {
            ordinal = settingCategory.ordinal();
            enumR = advancedSettingItemBean.f64742a;
        }
        return ordinal - enumR.ordinal();
    }

    public SettingCategory c() {
        return this.f64742a;
    }

    public MoreFunctionComponent e() {
        return this.f64743b;
    }

    public String g() {
        return this.f64745d;
    }

    public int h() {
        return this.f64744c;
    }

    public void j(String str) {
        this.f64745d = str;
    }
}
