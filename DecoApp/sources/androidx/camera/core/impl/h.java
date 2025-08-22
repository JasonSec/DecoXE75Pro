package androidx.camera.core.impl;

import android.util.Size;
import android.view.Surface;
import androidx.annotation.NonNull;

final class h extends x1 {

    /* renamed from: a  reason: collision with root package name */
    private final Surface f4249a;

    /* renamed from: b  reason: collision with root package name */
    private final Size f4250b;

    /* renamed from: c  reason: collision with root package name */
    private final int f4251c;

    h(Surface surface, Size size, int i10) {
        if (surface != null) {
            this.f4249a = surface;
            if (size != null) {
                this.f4250b = size;
                this.f4251c = i10;
                return;
            }
            throw new NullPointerException("Null size");
        }
        throw new NullPointerException("Null surface");
    }

    public int b() {
        return this.f4251c;
    }

    @NonNull
    public Size c() {
        return this.f4250b;
    }

    @NonNull
    public Surface d() {
        return this.f4249a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof x1)) {
            return false;
        }
        x1 x1Var = (x1) obj;
        return this.f4249a.equals(x1Var.d()) && this.f4250b.equals(x1Var.c()) && this.f4251c == x1Var.b();
    }

    public int hashCode() {
        return ((((this.f4249a.hashCode() ^ 1000003) * 1000003) ^ this.f4250b.hashCode()) * 1000003) ^ this.f4251c;
    }

    public String toString() {
        return "OutputSurface{surface=" + this.f4249a + ", size=" + this.f4250b + ", imageFormat=" + this.f4251c + "}";
    }
}
