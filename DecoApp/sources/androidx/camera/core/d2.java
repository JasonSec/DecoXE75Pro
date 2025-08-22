package androidx.camera.core;

import android.graphics.PointF;
import android.util.Rational;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;

@RequiresApi(21)
public abstract class d2 {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private Rational f3930a;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public d2() {
        this((Rational) null);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public d2(@Nullable Rational rational) {
        this.f3930a = rational;
    }

    public static float d() {
        return 0.15f;
    }

    /* access modifiers changed from: protected */
    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public abstract PointF a(float f10, float f11);

    @NonNull
    public final c2 b(float f10, float f11) {
        return c(f10, f11, d());
    }

    @NonNull
    public final c2 c(float f10, float f11, float f12) {
        PointF a10 = a(f10, f11);
        return new c2(a10.x, a10.y, f12, this.f3930a);
    }
}
