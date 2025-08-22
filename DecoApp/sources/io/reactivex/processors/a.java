package io.reactivex.processors;

import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.annotations.NonNull;
import io.reactivex.annotations.Nullable;
import io.reactivex.j;
import io.reactivex.o;
import org.reactivestreams.n;

public abstract class a<T> extends j<T> implements n<T, T>, o<T> {
    @Nullable
    public abstract Throwable N8();

    public abstract boolean O8();

    public abstract boolean P8();

    public abstract boolean Q8();

    @CheckReturnValue
    @NonNull
    public final a<T> R8() {
        return this instanceof b ? this : new b(this);
    }
}
