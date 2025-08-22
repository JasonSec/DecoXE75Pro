package com.bumptech.glide.request.transition;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.request.transition.j;

public class i<R> implements g<R> {

    /* renamed from: a  reason: collision with root package name */
    private final j.a f19797a;

    /* renamed from: b  reason: collision with root package name */
    private j<R> f19798b;

    public i(j.a aVar) {
        this.f19797a = aVar;
    }

    public f<R> a(DataSource dataSource, boolean z10) {
        if (dataSource == DataSource.MEMORY_CACHE || !z10) {
            return e.b();
        }
        if (this.f19798b == null) {
            this.f19798b = new j<>(this.f19797a);
        }
        return this.f19798b;
    }
}
