package androidx.camera.core;

import android.graphics.Matrix;
import androidx.annotation.NonNull;
import androidx.camera.core.impl.j2;

final class h extends x1 {

    /* renamed from: a  reason: collision with root package name */
    private final j2 f3976a;

    /* renamed from: b  reason: collision with root package name */
    private final long f3977b;

    /* renamed from: c  reason: collision with root package name */
    private final int f3978c;

    /* renamed from: d  reason: collision with root package name */
    private final Matrix f3979d;

    h(j2 j2Var, long j10, int i10, Matrix matrix) {
        if (j2Var != null) {
            this.f3976a = j2Var;
            this.f3977b = j10;
            this.f3978c = i10;
            if (matrix != null) {
                this.f3979d = matrix;
                return;
            }
            throw new NullPointerException("Null sensorToBufferTransformMatrix");
        }
        throw new NullPointerException("Null tagBundle");
    }

    @NonNull
    public j2 b() {
        return this.f3976a;
    }

    public int c() {
        return this.f3978c;
    }

    public long d() {
        return this.f3977b;
    }

    @NonNull
    public Matrix e() {
        return this.f3979d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof x1)) {
            return false;
        }
        x1 x1Var = (x1) obj;
        return this.f3976a.equals(x1Var.b()) && this.f3977b == x1Var.d() && this.f3978c == x1Var.c() && this.f3979d.equals(x1Var.e());
    }

    public int hashCode() {
        long j10 = this.f3977b;
        return ((((((this.f3976a.hashCode() ^ 1000003) * 1000003) ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003) ^ this.f3978c) * 1000003) ^ this.f3979d.hashCode();
    }

    public String toString() {
        return "ImmutableImageInfo{tagBundle=" + this.f3976a + ", timestamp=" + this.f3977b + ", rotationDegrees=" + this.f3978c + ", sensorToBufferTransformMatrix=" + this.f3979d + "}";
    }
}
