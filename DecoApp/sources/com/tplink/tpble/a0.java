package com.tplink.tpble;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.SharedPreferences;

@SuppressLint({"CommitPrefEdits"})
class a0 {

    /* renamed from: c  reason: collision with root package name */
    private static final String f58120c = "sp_file";

    /* renamed from: a  reason: collision with root package name */
    private SharedPreferences f58121a;

    /* renamed from: b  reason: collision with root package name */
    private SharedPreferences.Editor f58122b;

    private static class a {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public static final a0 f58123a = new a0();

        private a() {
        }
    }

    a0() {
    }

    public static a0 a() {
        return a.f58123a;
    }

    public int b(String str, int i10) {
        return this.f58121a.getInt(str, i10);
    }

    /* access modifiers changed from: package-private */
    public void c(Application application) {
        SharedPreferences sharedPreferences = application.getSharedPreferences(f58120c, 0);
        this.f58121a = sharedPreferences;
        this.f58122b = sharedPreferences.edit();
    }

    public void d(String str, int i10) {
        this.f58122b.putInt(str, i10);
        this.f58122b.commit();
    }
}
