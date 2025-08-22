package androidx.camera.core.imagecapture;

import androidx.camera.core.imagecapture.n;
import androidx.camera.core.processing.l;
import androidx.camera.core.q1;

final class c extends n.b {

    /* renamed from: a  reason: collision with root package name */
    private final l<q1> f4021a;

    /* renamed from: b  reason: collision with root package name */
    private final l<c0> f4022b;

    /* renamed from: c  reason: collision with root package name */
    private final int f4023c;

    c(l<q1> lVar, l<c0> lVar2, int i10) {
        if (lVar != null) {
            this.f4021a = lVar;
            if (lVar2 != null) {
                this.f4022b = lVar2;
                this.f4023c = i10;
                return;
            }
            throw new NullPointerException("Null requestEdge");
        }
        throw new NullPointerException("Null imageEdge");
    }

    /* access modifiers changed from: package-private */
    public int a() {
        return this.f4023c;
    }

    /* access modifiers changed from: package-private */
    public l<q1> b() {
        return this.f4021a;
    }

    /* access modifiers changed from: package-private */
    public l<c0> c() {
        return this.f4022b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof n.b)) {
            return false;
        }
        n.b bVar = (n.b) obj;
        return this.f4021a.equals(bVar.b()) && this.f4022b.equals(bVar.c()) && this.f4023c == bVar.a();
    }

    public int hashCode() {
        return ((((this.f4021a.hashCode() ^ 1000003) * 1000003) ^ this.f4022b.hashCode()) * 1000003) ^ this.f4023c;
    }

    public String toString() {
        return "Out{imageEdge=" + this.f4021a + ", requestEdge=" + this.f4022b + ", format=" + this.f4023c + "}";
    }
}
