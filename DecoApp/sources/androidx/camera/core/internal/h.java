package androidx.camera.core.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.b2;

@RequiresApi(21)
public interface h<T> extends b2 {
    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static final Config.a<String> A = Config.a.a("camerax.core.target.name", String.class);
    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static final Config.a<Class<?>> B = Config.a.a("camerax.core.target.class", Class.class);

    public interface a<T, B> {
        @NonNull
        B i(@NonNull String str);

        @NonNull
        B m(@NonNull Class<T> cls);
    }

    @Nullable
    Class<T> T(@Nullable Class<T> cls) {
        return (Class) i(B, cls);
    }

    @NonNull
    String Y() {
        return (String) c(A);
    }

    @NonNull
    Class<T> s() {
        return (Class) c(B);
    }

    @Nullable
    String w(@Nullable String str) {
        return (String) i(A, str);
    }
}
