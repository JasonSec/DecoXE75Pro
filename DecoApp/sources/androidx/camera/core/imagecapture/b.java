package androidx.camera.core.imagecapture;

import android.util.Size;
import androidx.annotation.NonNull;
import androidx.camera.core.imagecapture.n;
import androidx.camera.core.processing.l;

final class b extends n.a {

    /* renamed from: c  reason: collision with root package name */
    private final Size f4010c;

    /* renamed from: d  reason: collision with root package name */
    private final int f4011d;

    /* renamed from: e  reason: collision with root package name */
    private final l<c0> f4012e;

    b(Size size, int i10, l<c0> lVar) {
        if (size != null) {
            this.f4010c = size;
            this.f4011d = i10;
            if (lVar != null) {
                this.f4012e = lVar;
                return;
            }
            throw new NullPointerException("Null requestEdge");
        }
        throw new NullPointerException("Null size");
    }

    /* access modifiers changed from: package-private */
    public int c() {
        return this.f4011d;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public l<c0> d() {
        return this.f4012e;
    }

    /* access modifiers changed from: package-private */
    public Size e() {
        return this.f4010c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof n.a)) {
            return false;
        }
        n.a aVar = (n.a) obj;
        return this.f4010c.equals(aVar.e()) && this.f4011d == aVar.c() && this.f4012e.equals(aVar.d());
    }

    public int hashCode() {
        return ((((this.f4010c.hashCode() ^ 1000003) * 1000003) ^ this.f4011d) * 1000003) ^ this.f4012e.hashCode();
    }

    public String toString() {
        return "In{size=" + this.f4010c + ", format=" + this.f4011d + ", requestEdge=" + this.f4012e + "}";
    }
}
