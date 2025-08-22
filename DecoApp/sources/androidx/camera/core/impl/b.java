package androidx.camera.core.impl;

import android.util.Range;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

final class b extends a {

    /* renamed from: a  reason: collision with root package name */
    private final SurfaceConfig f4181a;

    /* renamed from: b  reason: collision with root package name */
    private final int f4182b;

    /* renamed from: c  reason: collision with root package name */
    private final Size f4183c;

    /* renamed from: d  reason: collision with root package name */
    private final Range<Integer> f4184d;

    b(SurfaceConfig surfaceConfig, int i10, Size size, @Nullable Range<Integer> range) {
        if (surfaceConfig != null) {
            this.f4181a = surfaceConfig;
            this.f4182b = i10;
            if (size != null) {
                this.f4183c = size;
                this.f4184d = range;
                return;
            }
            throw new NullPointerException("Null size");
        }
        throw new NullPointerException("Null surfaceConfig");
    }

    public int b() {
        return this.f4182b;
    }

    @NonNull
    public Size c() {
        return this.f4183c;
    }

    @NonNull
    public SurfaceConfig d() {
        return this.f4181a;
    }

    @Nullable
    public Range<Integer> e() {
        return this.f4184d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f4181a.equals(aVar.d()) && this.f4182b == aVar.b() && this.f4183c.equals(aVar.c())) {
            Range<Integer> range = this.f4184d;
            Range<Integer> e10 = aVar.e();
            if (range == null) {
                if (e10 == null) {
                    return true;
                }
            } else if (range.equals(e10)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int hashCode = (((((this.f4181a.hashCode() ^ 1000003) * 1000003) ^ this.f4182b) * 1000003) ^ this.f4183c.hashCode()) * 1000003;
        Range<Integer> range = this.f4184d;
        return hashCode ^ (range == null ? 0 : range.hashCode());
    }

    public String toString() {
        return "AttachedSurfaceInfo{surfaceConfig=" + this.f4181a + ", imageFormat=" + this.f4182b + ", size=" + this.f4183c + ", targetFrameRate=" + this.f4184d + "}";
    }
}
