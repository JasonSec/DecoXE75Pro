package androidx.camera.core.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

@RequiresApi(21)
public class s1<T> extends g2<T> {
    private s1(@Nullable Object obj, boolean z10) {
        super(obj, z10);
    }

    @NonNull
    public static <T> s1<T> j(@NonNull Throwable th2) {
        return new s1<>(th2, true);
    }

    @NonNull
    public static <T> s1<T> k(@Nullable T t10) {
        return new s1<>(t10, false);
    }

    public void h(@NonNull Throwable th2) {
        f(th2);
    }

    public void i(@Nullable T t10) {
        e(t10);
    }
}
