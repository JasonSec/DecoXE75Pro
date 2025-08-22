package androidx.camera.core.imagecapture;

import androidx.camera.core.imagecapture.b0;
import androidx.camera.core.processing.l;

final class f extends b0.a {

    /* renamed from: a  reason: collision with root package name */
    private final l<b0.b> f4042a;

    /* renamed from: b  reason: collision with root package name */
    private final int f4043b;

    f(l<b0.b> lVar, int i10) {
        if (lVar != null) {
            this.f4042a = lVar;
            this.f4043b = i10;
            return;
        }
        throw new NullPointerException("Null edge");
    }

    /* access modifiers changed from: package-private */
    public l<b0.b> a() {
        return this.f4042a;
    }

    /* access modifiers changed from: package-private */
    public int b() {
        return this.f4043b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b0.a)) {
            return false;
        }
        b0.a aVar = (b0.a) obj;
        return this.f4042a.equals(aVar.a()) && this.f4043b == aVar.b();
    }

    public int hashCode() {
        return ((this.f4042a.hashCode() ^ 1000003) * 1000003) ^ this.f4043b;
    }

    public String toString() {
        return "In{edge=" + this.f4042a + ", format=" + this.f4043b + "}";
    }
}
