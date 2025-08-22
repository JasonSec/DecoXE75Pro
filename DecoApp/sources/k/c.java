package k;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.util.r;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class c {

    /* renamed from: b  reason: collision with root package name */
    private static final int f16215b = 0;

    /* renamed from: a  reason: collision with root package name */
    private final String f16216a;

    public c(@NonNull String str) {
        this.f16216a = (String) r.l(str);
    }

    public boolean a() {
        return false;
    }

    public void b(@NonNull String str) {
        d(str, (Object) null, (Object) null);
    }

    public void c(@NonNull String str, @Nullable Object obj) {
        d(str, obj, (Object) null);
    }

    public void d(@NonNull String str, @Nullable Object obj, @Nullable Object obj2) {
    }
}
