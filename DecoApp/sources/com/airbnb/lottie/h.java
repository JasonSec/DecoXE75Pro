package com.airbnb.lottie;

import android.graphics.Bitmap;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;

public class h {

    /* renamed from: a  reason: collision with root package name */
    private final int f16829a;

    /* renamed from: b  reason: collision with root package name */
    private final int f16830b;

    /* renamed from: c  reason: collision with root package name */
    private final String f16831c;

    /* renamed from: d  reason: collision with root package name */
    private final String f16832d;

    /* renamed from: e  reason: collision with root package name */
    private final String f16833e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private Bitmap f16834f;

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public h(int i10, int i11, String str, String str2, String str3) {
        this.f16829a = i10;
        this.f16830b = i11;
        this.f16831c = str;
        this.f16832d = str2;
        this.f16833e = str3;
    }

    @Nullable
    public Bitmap a() {
        return this.f16834f;
    }

    public String b() {
        return this.f16833e;
    }

    public String c() {
        return this.f16832d;
    }

    public int d() {
        return this.f16830b;
    }

    public String e() {
        return this.f16831c;
    }

    public int f() {
        return this.f16829a;
    }

    public void g(@Nullable Bitmap bitmap) {
        this.f16834f = bitmap;
    }
}
