package androidx.camera.extensions.internal.sessionprocessor;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;

final class c extends l {

    /* renamed from: a  reason: collision with root package name */
    private final int f5093a;

    /* renamed from: b  reason: collision with root package name */
    private final int f5094b;

    /* renamed from: c  reason: collision with root package name */
    private final String f5095c;

    /* renamed from: d  reason: collision with root package name */
    private final List<e> f5096d;

    /* renamed from: e  reason: collision with root package name */
    private final int f5097e;

    /* renamed from: f  reason: collision with root package name */
    private final int f5098f;

    c(int i10, int i11, @Nullable String str, List<e> list, int i12, int i13) {
        this.f5093a = i10;
        this.f5094b = i11;
        this.f5095c = str;
        if (list != null) {
            this.f5096d = list;
            this.f5097e = i12;
            this.f5098f = i13;
            return;
        }
        throw new NullPointerException("Null surfaceSharingOutputConfigs");
    }

    public int a() {
        return this.f5094b;
    }

    @Nullable
    public String b() {
        return this.f5095c;
    }

    @NonNull
    public List<e> c() {
        return this.f5096d;
    }

    /* access modifiers changed from: package-private */
    public int e() {
        return this.f5097e;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x001b, code lost:
        r1 = r4.f5095c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean equals(java.lang.Object r5) {
        /*
            r4 = this;
            r0 = 1
            if (r5 != r4) goto L_0x0004
            return r0
        L_0x0004:
            boolean r1 = r5 instanceof androidx.camera.extensions.internal.sessionprocessor.l
            r2 = 0
            if (r1 == 0) goto L_0x004f
            androidx.camera.extensions.internal.sessionprocessor.l r5 = (androidx.camera.extensions.internal.sessionprocessor.l) r5
            int r1 = r4.f5093a
            int r3 = r5.getId()
            if (r1 != r3) goto L_0x004d
            int r1 = r4.f5094b
            int r3 = r5.a()
            if (r1 != r3) goto L_0x004d
            java.lang.String r1 = r4.f5095c
            if (r1 != 0) goto L_0x0026
            java.lang.String r1 = r5.b()
            if (r1 != 0) goto L_0x004d
            goto L_0x0030
        L_0x0026:
            java.lang.String r3 = r5.b()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x004d
        L_0x0030:
            java.util.List<androidx.camera.extensions.internal.sessionprocessor.e> r1 = r4.f5096d
            java.util.List r3 = r5.c()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x004d
            int r1 = r4.f5097e
            int r3 = r5.e()
            if (r1 != r3) goto L_0x004d
            int r1 = r4.f5098f
            int r5 = r5.f()
            if (r1 != r5) goto L_0x004d
            goto L_0x004e
        L_0x004d:
            r0 = r2
        L_0x004e:
            return r0
        L_0x004f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.extensions.internal.sessionprocessor.c.equals(java.lang.Object):boolean");
    }

    /* access modifiers changed from: package-private */
    public int f() {
        return this.f5098f;
    }

    public int getId() {
        return this.f5093a;
    }

    public int hashCode() {
        int i10 = (((this.f5093a ^ 1000003) * 1000003) ^ this.f5094b) * 1000003;
        String str = this.f5095c;
        return ((((((i10 ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ this.f5096d.hashCode()) * 1000003) ^ this.f5097e) * 1000003) ^ this.f5098f;
    }

    public String toString() {
        return "MultiResolutionImageReaderOutputConfig{id=" + this.f5093a + ", surfaceGroupId=" + this.f5094b + ", physicalCameraId=" + this.f5095c + ", surfaceSharingOutputConfigs=" + this.f5096d + ", imageFormat=" + this.f5097e + ", maxImages=" + this.f5098f + "}";
    }
}
