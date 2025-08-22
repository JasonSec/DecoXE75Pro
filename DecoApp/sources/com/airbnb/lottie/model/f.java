package com.airbnb.lottie.model;

import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.collection.j;

@RestrictTo({RestrictTo.Scope.LIBRARY})
public class f {

    /* renamed from: b  reason: collision with root package name */
    private static final f f17008b = new f();

    /* renamed from: a  reason: collision with root package name */
    private final j<String, com.airbnb.lottie.f> f17009a = new j<>(20);

    @VisibleForTesting
    f() {
    }

    public static f c() {
        return f17008b;
    }

    public void a() {
        this.f17009a.evictAll();
    }

    @Nullable
    public com.airbnb.lottie.f b(@Nullable String str) {
        if (str == null) {
            return null;
        }
        return this.f17009a.get(str);
    }

    public void d(@Nullable String str, com.airbnb.lottie.f fVar) {
        if (str != null) {
            this.f17009a.put(str, fVar);
        }
    }

    public void e(int i10) {
        this.f17009a.resize(i10);
    }
}
