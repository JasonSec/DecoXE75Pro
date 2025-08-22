package androidx.camera.core.imagecapture;

import androidx.camera.core.imagecapture.o;
import androidx.camera.core.processing.t;
import androidx.camera.core.q1;

final class d extends o.a {

    /* renamed from: a  reason: collision with root package name */
    private final t<q1> f4032a;

    /* renamed from: b  reason: collision with root package name */
    private final int f4033b;

    d(t<q1> tVar, int i10) {
        if (tVar != null) {
            this.f4032a = tVar;
            this.f4033b = i10;
            return;
        }
        throw new NullPointerException("Null packet");
    }

    /* access modifiers changed from: package-private */
    public int a() {
        return this.f4033b;
    }

    /* access modifiers changed from: package-private */
    public t<q1> b() {
        return this.f4032a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof o.a)) {
            return false;
        }
        o.a aVar = (o.a) obj;
        return this.f4032a.equals(aVar.b()) && this.f4033b == aVar.a();
    }

    public int hashCode() {
        return ((this.f4032a.hashCode() ^ 1000003) * 1000003) ^ this.f4033b;
    }

    public String toString() {
        return "In{packet=" + this.f4032a + ", jpegQuality=" + this.f4033b + "}";
    }
}
