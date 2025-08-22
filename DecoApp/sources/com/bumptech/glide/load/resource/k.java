package com.bumptech.glide.load.resource;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.s;
import com.bumptech.glide.util.m;

public class k<T> implements s<T> {

    /* renamed from: a  reason: collision with root package name */
    protected final T f19519a;

    public k(@NonNull T t10) {
        this.f19519a = m.d(t10);
    }

    public final int a() {
        return 1;
    }

    public void c() {
    }

    @NonNull
    public Class<T> d() {
        return this.f19519a.getClass();
    }

    @NonNull
    public final T get() {
        return this.f19519a;
    }
}
