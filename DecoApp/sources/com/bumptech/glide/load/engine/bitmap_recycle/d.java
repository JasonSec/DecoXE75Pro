package com.bumptech.glide.load.engine.bitmap_recycle;

import com.bumptech.glide.load.engine.bitmap_recycle.m;
import com.bumptech.glide.util.n;
import java.util.Queue;

abstract class d<T extends m> {

    /* renamed from: b  reason: collision with root package name */
    private static final int f18773b = 20;

    /* renamed from: a  reason: collision with root package name */
    private final Queue<T> f18774a = n.f(20);

    d() {
    }

    /* access modifiers changed from: package-private */
    public abstract T a();

    /* access modifiers changed from: package-private */
    public T b() {
        T t10 = (m) this.f18774a.poll();
        return t10 == null ? a() : t10;
    }

    public void c(T t10) {
        if (this.f18774a.size() < 20) {
            this.f18774a.offer(t10);
        }
    }
}
