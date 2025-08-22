package androidx.camera.core.impl.utils;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.util.g0;
import androidx.core.util.r;
import java.io.Serializable;

@RequiresApi(21)
public abstract class Optional<T> implements Serializable {
    private static final long serialVersionUID = 0;

    Optional() {
    }

    @NonNull
    public static <T> Optional<T> absent() {
        return Absent.a();
    }

    @NonNull
    public static <T> Optional<T> fromNullable(@Nullable T t10) {
        return t10 == null ? absent() : new Present(t10);
    }

    @NonNull
    public static <T> Optional<T> of(@NonNull T t10) {
        return new Present(r.l(t10));
    }

    public abstract boolean equals(@Nullable Object obj);

    @NonNull
    public abstract T get();

    public abstract int hashCode();

    public abstract boolean isPresent();

    @NonNull
    public abstract Optional<T> or(@NonNull Optional<? extends T> optional);

    @NonNull
    public abstract T or(@NonNull g0<? extends T> g0Var);

    @NonNull
    public abstract T or(@NonNull T t10);

    @Nullable
    public abstract T orNull();

    @NonNull
    public abstract String toString();
}
