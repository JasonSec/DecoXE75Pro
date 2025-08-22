package io.reactivex.flowables;

import io.reactivex.annotations.Nullable;
import io.reactivex.j;

public abstract class b<K, T> extends j<T> {

    /* renamed from: b  reason: collision with root package name */
    final K f87943b;

    protected b(@Nullable K k10) {
        this.f87943b = k10;
    }

    @Nullable
    public K N8() {
        return this.f87943b;
    }
}
