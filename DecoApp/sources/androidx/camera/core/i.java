package androidx.camera.core;

import android.graphics.Rect;
import android.util.Size;
import androidx.annotation.NonNull;

final class i extends u2 {

    /* renamed from: a  reason: collision with root package name */
    private final Size f3983a;

    /* renamed from: b  reason: collision with root package name */
    private final Rect f3984b;

    /* renamed from: c  reason: collision with root package name */
    private final int f3985c;

    i(Size size, Rect rect, int i10) {
        if (size != null) {
            this.f3983a = size;
            if (rect != null) {
                this.f3984b = rect;
                this.f3985c = i10;
                return;
            }
            throw new NullPointerException("Null cropRect");
        }
        throw new NullPointerException("Null resolution");
    }

    @NonNull
    public Rect b() {
        return this.f3984b;
    }

    @NonNull
    public Size c() {
        return this.f3983a;
    }

    public int d() {
        return this.f3985c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof u2)) {
            return false;
        }
        u2 u2Var = (u2) obj;
        return this.f3983a.equals(u2Var.c()) && this.f3984b.equals(u2Var.b()) && this.f3985c == u2Var.d();
    }

    public int hashCode() {
        return ((((this.f3983a.hashCode() ^ 1000003) * 1000003) ^ this.f3984b.hashCode()) * 1000003) ^ this.f3985c;
    }

    public String toString() {
        return "ResolutionInfo{resolution=" + this.f3983a + ", cropRect=" + this.f3984b + ", rotationDegrees=" + this.f3985c + "}";
    }
}
