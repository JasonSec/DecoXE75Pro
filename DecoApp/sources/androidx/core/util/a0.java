package androidx.core.util;

import android.util.SizeF;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

public final class a0 {

    /* renamed from: a  reason: collision with root package name */
    private final float f9418a;

    /* renamed from: b  reason: collision with root package name */
    private final float f9419b;

    @RequiresApi(21)
    private static final class a {
        private a() {
        }

        @DoNotInline
        @NonNull
        static SizeF a(@NonNull a0 a0Var) {
            r.l(a0Var);
            return new SizeF(a0Var.b(), a0Var.a());
        }

        @DoNotInline
        @NonNull
        static a0 b(@NonNull SizeF sizeF) {
            r.l(sizeF);
            return new a0(sizeF.getWidth(), sizeF.getHeight());
        }
    }

    public a0(float f10, float f11) {
        this.f9418a = r.d(f10, "width");
        this.f9419b = r.d(f11, "height");
    }

    @RequiresApi(21)
    @NonNull
    public static a0 d(@NonNull SizeF sizeF) {
        return a.b(sizeF);
    }

    public float a() {
        return this.f9419b;
    }

    public float b() {
        return this.f9418a;
    }

    @RequiresApi(21)
    @NonNull
    public SizeF c() {
        return a.a(this);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) obj;
        return a0Var.f9418a == this.f9418a && a0Var.f9419b == this.f9419b;
    }

    public int hashCode() {
        return Float.floatToIntBits(this.f9418a) ^ Float.floatToIntBits(this.f9419b);
    }

    @NonNull
    public String toString() {
        return this.f9418a + "x" + this.f9419b;
    }
}
