package androidx.camera.core.impl.utils;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.util.g0;
import androidx.core.util.r;

@RequiresApi(21)
final class Present<T> extends Optional<T> {
    private static final long serialVersionUID = 0;
    private final T mReference;

    Present(T t10) {
        this.mReference = t10;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof Present) {
            return this.mReference.equals(((Present) obj).mReference);
        }
        return false;
    }

    @NonNull
    public T get() {
        return this.mReference;
    }

    public int hashCode() {
        return this.mReference.hashCode() + 1502476572;
    }

    public boolean isPresent() {
        return true;
    }

    @NonNull
    public Optional<T> or(@NonNull Optional<? extends T> optional) {
        r.l(optional);
        return this;
    }

    @NonNull
    public T or(@NonNull g0<? extends T> g0Var) {
        r.l(g0Var);
        return this.mReference;
    }

    @NonNull
    public T or(@NonNull T t10) {
        r.m(t10, "use Optional.orNull() instead of Optional.or(null)");
        return this.mReference;
    }

    public T orNull() {
        return this.mReference;
    }

    @NonNull
    public String toString() {
        return "Optional.of(" + this.mReference + ")";
    }
}
