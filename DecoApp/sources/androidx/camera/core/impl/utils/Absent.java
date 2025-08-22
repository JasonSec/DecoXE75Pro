package androidx.camera.core.impl.utils;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.util.g0;
import androidx.core.util.r;

@RequiresApi(21)
final class Absent<T> extends Optional<T> {

    /* renamed from: a  reason: collision with root package name */
    static final Absent<Object> f4349a = new Absent<>();
    private static final long serialVersionUID = 0;

    private Absent() {
    }

    static <T> Optional<T> a() {
        return f4349a;
    }

    private Object readResolve() {
        return f4349a;
    }

    public boolean equals(@Nullable Object obj) {
        return obj == this;
    }

    @NonNull
    public T get() {
        throw new IllegalStateException("Optional.get() cannot be called on an absent value");
    }

    public int hashCode() {
        return 2040732332;
    }

    public boolean isPresent() {
        return false;
    }

    @NonNull
    public Optional<T> or(@NonNull Optional<? extends T> optional) {
        return (Optional) r.l(optional);
    }

    @NonNull
    public T or(@NonNull g0<? extends T> g0Var) {
        return r.m(g0Var.get(), "use Optional.orNull() instead of a Supplier that returns null");
    }

    @NonNull
    public T or(@NonNull T t10) {
        return r.m(t10, "use Optional.orNull() instead of Optional.or(null)");
    }

    @Nullable
    public T orNull() {
        return null;
    }

    @NonNull
    public String toString() {
        return "Optional.absent()";
    }
}
