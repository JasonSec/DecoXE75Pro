package androidx.camera.extensions.internal.sessionprocessor;

import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;

final class b extends j {

    /* renamed from: a  reason: collision with root package name */
    private final int f5086a;

    /* renamed from: b  reason: collision with root package name */
    private final int f5087b;

    /* renamed from: c  reason: collision with root package name */
    private final String f5088c;

    /* renamed from: d  reason: collision with root package name */
    private final List<e> f5089d;

    /* renamed from: e  reason: collision with root package name */
    private final Size f5090e;

    /* renamed from: f  reason: collision with root package name */
    private final int f5091f;

    /* renamed from: g  reason: collision with root package name */
    private final int f5092g;

    b(int i10, int i11, @Nullable String str, List<e> list, Size size, int i12, int i13) {
        this.f5086a = i10;
        this.f5087b = i11;
        this.f5088c = str;
        if (list != null) {
            this.f5089d = list;
            if (size != null) {
                this.f5090e = size;
                this.f5091f = i12;
                this.f5092g = i13;
                return;
            }
            throw new NullPointerException("Null size");
        }
        throw new NullPointerException("Null surfaceSharingOutputConfigs");
    }

    public int a() {
        return this.f5087b;
    }

    @Nullable
    public String b() {
        return this.f5088c;
    }

    @NonNull
    public List<e> c() {
        return this.f5089d;
    }

    /* access modifiers changed from: package-private */
    public int e() {
        return this.f5091f;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x001b, code lost:
        r1 = r4.f5088c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean equals(java.lang.Object r5) {
        /*
            r4 = this;
            r0 = 1
            if (r5 != r4) goto L_0x0004
            return r0
        L_0x0004:
            boolean r1 = r5 instanceof androidx.camera.extensions.internal.sessionprocessor.j
            r2 = 0
            if (r1 == 0) goto L_0x005b
            androidx.camera.extensions.internal.sessionprocessor.j r5 = (androidx.camera.extensions.internal.sessionprocessor.j) r5
            int r1 = r4.f5086a
            int r3 = r5.getId()
            if (r1 != r3) goto L_0x0059
            int r1 = r4.f5087b
            int r3 = r5.a()
            if (r1 != r3) goto L_0x0059
            java.lang.String r1 = r4.f5088c
            if (r1 != 0) goto L_0x0026
            java.lang.String r1 = r5.b()
            if (r1 != 0) goto L_0x0059
            goto L_0x0030
        L_0x0026:
            java.lang.String r3 = r5.b()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x0059
        L_0x0030:
            java.util.List<androidx.camera.extensions.internal.sessionprocessor.e> r1 = r4.f5089d
            java.util.List r3 = r5.c()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x0059
            android.util.Size r1 = r4.f5090e
            android.util.Size r3 = r5.g()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x0059
            int r1 = r4.f5091f
            int r3 = r5.e()
            if (r1 != r3) goto L_0x0059
            int r1 = r4.f5092g
            int r5 = r5.f()
            if (r1 != r5) goto L_0x0059
            goto L_0x005a
        L_0x0059:
            r0 = r2
        L_0x005a:
            return r0
        L_0x005b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.extensions.internal.sessionprocessor.b.equals(java.lang.Object):boolean");
    }

    /* access modifiers changed from: package-private */
    public int f() {
        return this.f5092g;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public Size g() {
        return this.f5090e;
    }

    public int getId() {
        return this.f5086a;
    }

    public int hashCode() {
        int i10 = (((this.f5086a ^ 1000003) * 1000003) ^ this.f5087b) * 1000003;
        String str = this.f5088c;
        return ((((((((i10 ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ this.f5089d.hashCode()) * 1000003) ^ this.f5090e.hashCode()) * 1000003) ^ this.f5091f) * 1000003) ^ this.f5092g;
    }

    public String toString() {
        return "ImageReaderOutputConfig{id=" + this.f5086a + ", surfaceGroupId=" + this.f5087b + ", physicalCameraId=" + this.f5088c + ", surfaceSharingOutputConfigs=" + this.f5089d + ", size=" + this.f5090e + ", imageFormat=" + this.f5091f + ", maxImages=" + this.f5092g + "}";
    }
}
