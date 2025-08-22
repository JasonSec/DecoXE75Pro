package com.tplink.tpresourceupdate.utils;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.c;
import java.security.MessageDigest;

public class l implements c {

    /* renamed from: f  reason: collision with root package name */
    private static final String f80162f = "@#&=*+-_.,:!?()/~'%;$";
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private String f80163c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private volatile byte[] f80164d;

    /* renamed from: e  reason: collision with root package name */
    private int f80165e;

    public l(@Nullable String str) {
        this.f80163c = str;
    }

    private byte[] d() {
        if (this.f80164d == null) {
            this.f80164d = c().getBytes(c.f18634b);
        }
        return this.f80164d;
    }

    @Nullable
    private String e() {
        return this.f80163c;
    }

    public void b(@NonNull MessageDigest messageDigest) {
        messageDigest.update(d());
    }

    public String c() {
        return this.f80163c;
    }

    public boolean equals(Object obj) {
        if (obj instanceof l) {
            return c().equals(((l) obj).c());
        }
        return false;
    }

    public String f() {
        return e();
    }

    public int hashCode() {
        if (this.f80165e == 0) {
            this.f80165e = c().hashCode() * 31;
        }
        return this.f80165e;
    }

    public String toString() {
        return c();
    }
}
