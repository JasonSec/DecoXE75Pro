package io.reactivex.observables;

import io.reactivex.annotations.Nullable;
import io.reactivex.z;

public abstract class b<K, T> extends z<T> {

    /* renamed from: a  reason: collision with root package name */
    final K f90359a;

    protected b(@Nullable K k10) {
        this.f90359a = k10;
    }

    @Nullable
    public K f() {
        return this.f90359a;
    }
}
