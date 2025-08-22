package androidx.camera.core;

import android.util.Rational;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;

@RequiresApi(21)
public class c2 {

    /* renamed from: a  reason: collision with root package name */
    private float f3918a;

    /* renamed from: b  reason: collision with root package name */
    private float f3919b;

    /* renamed from: c  reason: collision with root package name */
    private float f3920c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private Rational f3921d;

    c2(float f10, float f11, float f12, @Nullable Rational rational) {
        this.f3918a = f10;
        this.f3919b = f11;
        this.f3920c = f12;
        this.f3921d = rational;
    }

    public float a() {
        return this.f3920c;
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public Rational b() {
        return this.f3921d;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public float c() {
        return this.f3918a;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public float d() {
        return this.f3919b;
    }
}
