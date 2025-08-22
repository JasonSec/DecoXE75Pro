package com.tplink.base.util;

import android.content.SharedPreferences;
import android.text.TextUtils;
import bb.e;

public class w {

    /* renamed from: b  reason: collision with root package name */
    private static w f45517b = null;

    /* renamed from: c  reason: collision with root package name */
    private static final String f45518c = "ntc_tools_sp";

    /* renamed from: a  reason: collision with root package name */
    private SharedPreferences f45519a;

    private w(e eVar) {
        if (eVar != null && eVar.a() != null) {
            this.f45519a = TextUtils.isEmpty(eVar.b()) ? eVar.a().getSharedPreferences(f45518c, 0) : eVar.a().getSharedPreferences(eVar.b(), 0);
        }
    }

    public static w c(e eVar) {
        if (f45517b == null) {
            synchronized (w.class) {
                if (f45517b == null) {
                    f45517b = new w(eVar);
                }
            }
        }
        return f45517b;
    }

    /* access modifiers changed from: package-private */
    public boolean a(String str) {
        return this.f45519a.getBoolean(str, false);
    }

    /* access modifiers changed from: package-private */
    public boolean b(String str, boolean z10) {
        return this.f45519a.getBoolean(str, z10);
    }

    /* access modifiers changed from: package-private */
    public int d(String str) {
        return this.f45519a.getInt(str, 0);
    }

    /* access modifiers changed from: package-private */
    public long e(String str) {
        return this.f45519a.getLong(str, 0);
    }

    /* access modifiers changed from: package-private */
    public <T> T f(String str, Class<T> cls) {
        String string = this.f45519a.getString(str, (String) null);
        if (TextUtils.isEmpty(string)) {
            this.f45519a.edit().clear().apply();
            return null;
        }
        try {
            return q.f(string, cls);
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    /* access modifiers changed from: package-private */
    public String g(String str) {
        return this.f45519a.getString(str, (String) null);
    }

    /* access modifiers changed from: package-private */
    public void h(String str, boolean z10) {
        this.f45519a.edit().putBoolean(str, z10).apply();
    }

    /* access modifiers changed from: package-private */
    public void i(String str, int i10) {
        this.f45519a.edit().putInt(str, i10).apply();
    }

    /* access modifiers changed from: package-private */
    public void j(String str, Long l10) {
        this.f45519a.edit().putLong(str, l10.longValue()).apply();
    }

    /* access modifiers changed from: package-private */
    public void k(String str, String str2) {
        this.f45519a.edit().putString(str, str2).apply();
    }
}
