package com.tplink.libtpanalytics.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import java.io.File;
import java.util.Map;

@SuppressLint({"CommitPrefEdits"})
public class m {

    /* renamed from: a  reason: collision with root package name */
    private SharedPreferences f55332a = null;

    /* renamed from: b  reason: collision with root package name */
    private SharedPreferences.Editor f55333b = null;

    public m(Context context, String str) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(str, 0);
        this.f55332a = sharedPreferences;
        this.f55333b = sharedPreferences.edit();
    }

    public static File g(Context context, String str) {
        File parentFile;
        File filesDir = context.getFilesDir();
        if (filesDir == null || !filesDir.exists() || (parentFile = filesDir.getParentFile()) == null || !parentFile.exists()) {
            return null;
        }
        return new File(parentFile, "/shared_prefs/" + str + ".xml");
    }

    public static boolean k(Context context, String str) {
        File g10 = g(context, str);
        if (g10 == null) {
            return false;
        }
        return g10.exists();
    }

    public boolean a(String str) {
        return this.f55332a.contains(str);
    }

    public boolean b(String str, boolean z10) {
        return this.f55332a.getBoolean(str, z10);
    }

    public SharedPreferences.Editor c() {
        return this.f55333b;
    }

    public float d(String str, float f10) {
        return this.f55332a.getFloat(str, f10);
    }

    public int e(String str, int i10) {
        return this.f55332a.getInt(str, i10);
    }

    public long f(String str, long j10) {
        return this.f55332a.getLong(str, j10);
    }

    public Map<String, ?> h() {
        return this.f55332a.getAll();
    }

    public String i(String str, String str2) {
        return this.f55332a.getString(str, str2);
    }

    public String j(String str, String str2) {
        return this.f55332a.getString(str, str2);
    }

    public void l(String str, boolean z10) {
        this.f55333b.putBoolean(str, z10);
        this.f55333b.commit();
    }

    public void m(String str, float f10) {
        this.f55333b.putFloat(str, f10);
        this.f55333b.commit();
    }

    public void n(String str, int i10) {
        this.f55333b.putInt(str, i10);
        this.f55333b.commit();
    }

    public void o(String str, long j10) {
        this.f55333b.putLong(str, j10);
        this.f55333b.commit();
    }

    public void p(String str, String str2) {
        this.f55333b.putString(str, str2);
        this.f55333b.commit();
    }

    public void q(String str, String str2) {
        this.f55333b.putString(str, str2);
        this.f55333b.commit();
    }

    public void r(String str) {
        this.f55333b.remove(str);
        this.f55333b.commit();
    }
}
