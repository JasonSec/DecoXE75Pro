package androidx.camera.core;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;

@RequiresApi(21)
public final class i0 {

    /* renamed from: a  reason: collision with root package name */
    private boolean f3986a;

    private i0(boolean z10) {
        this.f3986a = z10;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static i0 a(boolean z10) {
        return new i0(z10);
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static i0 b() {
        return new i0(false);
    }

    public boolean c() {
        return this.f3986a;
    }
}
