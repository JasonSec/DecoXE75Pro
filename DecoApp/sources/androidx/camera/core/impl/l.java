package androidx.camera.core.impl;

import android.util.Size;
import androidx.annotation.NonNull;

final class l extends i2 {

    /* renamed from: a  reason: collision with root package name */
    private final Size f4289a;

    /* renamed from: b  reason: collision with root package name */
    private final Size f4290b;

    /* renamed from: c  reason: collision with root package name */
    private final Size f4291c;

    l(Size size, Size size2, Size size3) {
        if (size != null) {
            this.f4289a = size;
            if (size2 != null) {
                this.f4290b = size2;
                if (size3 != null) {
                    this.f4291c = size3;
                    return;
                }
                throw new NullPointerException("Null recordSize");
            }
            throw new NullPointerException("Null previewSize");
        }
        throw new NullPointerException("Null analysisSize");
    }

    @NonNull
    public Size b() {
        return this.f4289a;
    }

    @NonNull
    public Size c() {
        return this.f4290b;
    }

    @NonNull
    public Size d() {
        return this.f4291c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof i2)) {
            return false;
        }
        i2 i2Var = (i2) obj;
        return this.f4289a.equals(i2Var.b()) && this.f4290b.equals(i2Var.c()) && this.f4291c.equals(i2Var.d());
    }

    public int hashCode() {
        return ((((this.f4289a.hashCode() ^ 1000003) * 1000003) ^ this.f4290b.hashCode()) * 1000003) ^ this.f4291c.hashCode();
    }

    public String toString() {
        return "SurfaceSizeDefinition{analysisSize=" + this.f4289a + ", previewSize=" + this.f4290b + ", recordSize=" + this.f4291c + "}";
    }
}
