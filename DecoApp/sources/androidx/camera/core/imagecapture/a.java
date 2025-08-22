package androidx.camera.core.imagecapture;

import android.graphics.Bitmap;
import androidx.camera.core.imagecapture.i;
import androidx.camera.core.processing.t;

final class a extends i.a {

    /* renamed from: a  reason: collision with root package name */
    private final t<Bitmap> f4006a;

    /* renamed from: b  reason: collision with root package name */
    private final int f4007b;

    a(t<Bitmap> tVar, int i10) {
        if (tVar != null) {
            this.f4006a = tVar;
            this.f4007b = i10;
            return;
        }
        throw new NullPointerException("Null packet");
    }

    /* access modifiers changed from: package-private */
    public int a() {
        return this.f4007b;
    }

    /* access modifiers changed from: package-private */
    public t<Bitmap> b() {
        return this.f4006a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof i.a)) {
            return false;
        }
        i.a aVar = (i.a) obj;
        return this.f4006a.equals(aVar.b()) && this.f4007b == aVar.a();
    }

    public int hashCode() {
        return ((this.f4006a.hashCode() ^ 1000003) * 1000003) ^ this.f4007b;
    }

    public String toString() {
        return "In{packet=" + this.f4006a + ", jpegQuality=" + this.f4007b + "}";
    }
}
