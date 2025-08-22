package com.tplink.apps.network.kasa.base.client.klap;

import androidx.annotation.NonNull;
import java.io.IOException;
import okhttp3.d0;
import okhttp3.w;

public class p implements w {

    /* renamed from: b  reason: collision with root package name */
    private static final String f44140b = "User-Agent";

    /* renamed from: c  reason: collision with root package name */
    private static final String f44141c = "Mozilla/4.0";

    /* renamed from: d  reason: collision with root package name */
    private static final String f44142d = "Referer";

    /* renamed from: e  reason: collision with root package name */
    private static final String f44143e = "Accept";

    /* renamed from: f  reason: collision with root package name */
    private static final String f44144f = "*/*";

    /* renamed from: g  reason: collision with root package name */
    private static final String f44145g = "Connection";

    /* renamed from: h  reason: collision with root package name */
    private static final String f44146h = "Keep-Alive";

    /* renamed from: a  reason: collision with root package name */
    private final String f44147a;

    public p(String str) {
        this.f44147a = str;
    }

    @NonNull
    public d0 intercept(@NonNull w.a aVar) throws IOException {
        return aVar.c(aVar.m().h().a("User-Agent", f44141c).a("Referer", this.f44147a).a("Accept", f44144f).a("Connection", f44146h).b());
    }
}
