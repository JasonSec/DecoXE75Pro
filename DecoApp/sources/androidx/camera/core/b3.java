package androidx.camera.core;

import android.graphics.PointF;
import android.util.Rational;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;

@RequiresApi(21)
public class b3 extends d2 {

    /* renamed from: b  reason: collision with root package name */
    private final float f3910b;

    /* renamed from: c  reason: collision with root package name */
    private final float f3911c;

    public b3(float f10, float f11) {
        this.f3910b = f10;
        this.f3911c = f11;
    }

    public b3(float f10, float f11, @NonNull UseCase useCase) {
        super(e(useCase));
        this.f3910b = f10;
        this.f3911c = f11;
    }

    @Nullable
    private static Rational e(@Nullable UseCase useCase) {
        if (useCase == null) {
            return null;
        }
        Size c10 = useCase.c();
        if (c10 != null) {
            return new Rational(c10.getWidth(), c10.getHeight());
        }
        throw new IllegalStateException("UseCase " + useCase + " is not bound.");
    }

    /* access modifiers changed from: protected */
    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public PointF a(float f10, float f11) {
        return new PointF(f10 / this.f3910b, f11 / this.f3911c);
    }
}
