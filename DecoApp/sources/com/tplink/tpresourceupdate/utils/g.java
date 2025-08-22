package com.tplink.tpresourceupdate.utils;

import android.content.SharedPreferences;
import android.text.TextUtils;

public class g {

    /* renamed from: b  reason: collision with root package name */
    private static g f80156b = null;

    /* renamed from: c  reason: collision with root package name */
    private static final String f80157c = "ntc_tools_sp";

    /* renamed from: a  reason: collision with root package name */
    private SharedPreferences f80158a;

    private g(h hVar) {
        if (hVar != null && hVar.a() != null) {
            this.f80158a = TextUtils.isEmpty(hVar.b()) ? hVar.a().getSharedPreferences(f80157c, 0) : hVar.a().getSharedPreferences(hVar.b(), 0);
        }
    }

    public static g c(h hVar) {
        if (f80156b == null) {
            synchronized (g.class) {
                if (f80156b == null) {
                    f80156b = new g(hVar);
                }
            }
        }
        return f80156b;
    }

    /* access modifiers changed from: package-private */
    public boolean a(String str) {
        return this.f80158a.getBoolean(str, false);
    }

    /* access modifiers changed from: package-private */
    public boolean b(String str, boolean z10) {
        return this.f80158a.getBoolean(str, z10);
    }

    /* access modifiers changed from: package-private */
    public int d(String str) {
        return this.f80158a.getInt(str, 0);
    }

    /* access modifiers changed from: package-private */
    public long e(String str) {
        return this.f80158a.getLong(str, 0);
    }

    /* access modifiers changed from: package-private */
    public String f(String str) {
        return this.f80158a.getString(str, (String) null);
    }

    /* access modifiers changed from: package-private */
    public void g(String str, boolean z10) {
        this.f80158a.edit().putBoolean(str, z10).apply();
    }

    /* access modifiers changed from: package-private */
    public void h(String str, int i10) {
        this.f80158a.edit().putInt(str, i10).apply();
    }

    /* access modifiers changed from: package-private */
    public void i(String str, Long l10) {
        this.f80158a.edit().putLong(str, l10.longValue()).apply();
    }

    /* access modifiers changed from: package-private */
    public void j(String str, String str2) {
        this.f80158a.edit().putString(str, str2).apply();
    }
}
