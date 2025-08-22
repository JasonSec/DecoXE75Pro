package io.reactivex.subjects;

import io.reactivex.annotations.NonNull;
import io.reactivex.annotations.Nullable;
import io.reactivex.g0;
import io.reactivex.z;

public abstract class c<T> extends z<T> implements g0<T> {
    @Nullable
    public abstract Throwable f();

    public abstract boolean g();

    public abstract boolean h();

    public abstract boolean i();

    @NonNull
    public final c<T> j() {
        return this instanceof b ? this : new b(this);
    }
}
