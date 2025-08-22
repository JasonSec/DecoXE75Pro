package androidx.camera.extensions.internal.sessionprocessor;

import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;

final class d extends p {

    /* renamed from: a  reason: collision with root package name */
    private final int f5099a;

    /* renamed from: b  reason: collision with root package name */
    private final int f5100b;

    /* renamed from: c  reason: collision with root package name */
    private final String f5101c;

    /* renamed from: d  reason: collision with root package name */
    private final List<e> f5102d;

    /* renamed from: e  reason: collision with root package name */
    private final Surface f5103e;

    d(int i10, int i11, @Nullable String str, List<e> list, Surface surface) {
        this.f5099a = i10;
        this.f5100b = i11;
        this.f5101c = str;
        if (list != null) {
            this.f5102d = list;
            if (surface != null) {
                this.f5103e = surface;
                return;
            }
            throw new NullPointerException("Null surface");
        }
        throw new NullPointerException("Null surfaceSharingOutputConfigs");
    }

    public int a() {
        return this.f5100b;
    }

    @Nullable
    public String b() {
        return this.f5101c;
    }

    @NonNull
    public List<e> c() {
        return this.f5102d;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public Surface e() {
        return this.f5103e;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x001b, code lost:
        r1 = r4.f5101c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean equals(java.lang.Object r5) {
        /*
            r4 = this;
            r0 = 1
            if (r5 != r4) goto L_0x0004
            return r0
        L_0x0004:
            boolean r1 = r5 instanceof androidx.camera.extensions.internal.sessionprocessor.p
            r2 = 0
            if (r1 == 0) goto L_0x004b
            androidx.camera.extensions.internal.sessionprocessor.p r5 = (androidx.camera.extensions.internal.sessionprocessor.p) r5
            int r1 = r4.f5099a
            int r3 = r5.getId()
            if (r1 != r3) goto L_0x0049
            int r1 = r4.f5100b
            int r3 = r5.a()
            if (r1 != r3) goto L_0x0049
            java.lang.String r1 = r4.f5101c
            if (r1 != 0) goto L_0x0026
            java.lang.String r1 = r5.b()
            if (r1 != 0) goto L_0x0049
            goto L_0x0030
        L_0x0026:
            java.lang.String r3 = r5.b()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x0049
        L_0x0030:
            java.util.List<androidx.camera.extensions.internal.sessionprocessor.e> r1 = r4.f5102d
            java.util.List r3 = r5.c()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x0049
            android.view.Surface r1 = r4.f5103e
            android.view.Surface r5 = r5.e()
            boolean r5 = r1.equals(r5)
            if (r5 == 0) goto L_0x0049
            goto L_0x004a
        L_0x0049:
            r0 = r2
        L_0x004a:
            return r0
        L_0x004b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.extensions.internal.sessionprocessor.d.equals(java.lang.Object):boolean");
    }

    public int getId() {
        return this.f5099a;
    }

    public int hashCode() {
        int i10 = (((this.f5099a ^ 1000003) * 1000003) ^ this.f5100b) * 1000003;
        String str = this.f5101c;
        return ((((i10 ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ this.f5102d.hashCode()) * 1000003) ^ this.f5103e.hashCode();
    }

    public String toString() {
        return "SurfaceOutputConfig{id=" + this.f5099a + ", surfaceGroupId=" + this.f5100b + ", physicalCameraId=" + this.f5101c + ", surfaceSharingOutputConfigs=" + this.f5102d + ", surface=" + this.f5103e + "}";
    }
}
