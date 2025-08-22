package androidx.camera.core;

import androidx.camera.core.r1;

final class g extends r1.a {

    /* renamed from: a  reason: collision with root package name */
    private final int f3968a;

    /* renamed from: b  reason: collision with root package name */
    private final int f3969b;

    g(int i10, int i11) {
        this.f3968a = i10;
        this.f3969b = i11;
    }

    /* access modifiers changed from: package-private */
    public int b() {
        return this.f3969b;
    }

    /* access modifiers changed from: package-private */
    public int c() {
        return this.f3968a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof r1.a)) {
            return false;
        }
        r1.a aVar = (r1.a) obj;
        return this.f3968a == aVar.c() && this.f3969b == aVar.b();
    }

    public int hashCode() {
        return ((this.f3968a ^ 1000003) * 1000003) ^ this.f3969b;
    }

    public String toString() {
        return "FormatCombo{imageCaptureFormat=" + this.f3968a + ", imageAnalysisFormat=" + this.f3969b + "}";
    }
}
