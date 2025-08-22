package androidx.camera.core.processing;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.core.impl.q;
import androidx.camera.core.impl.utils.m;

final class b<T> extends t<T> {

    /* renamed from: a  reason: collision with root package name */
    private final T f4736a;

    /* renamed from: b  reason: collision with root package name */
    private final m f4737b;

    /* renamed from: c  reason: collision with root package name */
    private final int f4738c;

    /* renamed from: d  reason: collision with root package name */
    private final Size f4739d;

    /* renamed from: e  reason: collision with root package name */
    private final Rect f4740e;

    /* renamed from: f  reason: collision with root package name */
    private final int f4741f;

    /* renamed from: g  reason: collision with root package name */
    private final Matrix f4742g;

    /* renamed from: h  reason: collision with root package name */
    private final q f4743h;

    b(T t10, @Nullable m mVar, int i10, Size size, Rect rect, int i11, Matrix matrix, q qVar) {
        if (t10 != null) {
            this.f4736a = t10;
            this.f4737b = mVar;
            this.f4738c = i10;
            if (size != null) {
                this.f4739d = size;
                if (rect != null) {
                    this.f4740e = rect;
                    this.f4741f = i11;
                    if (matrix != null) {
                        this.f4742g = matrix;
                        if (qVar != null) {
                            this.f4743h = qVar;
                            return;
                        }
                        throw new NullPointerException("Null cameraCaptureResult");
                    }
                    throw new NullPointerException("Null sensorToBufferTransform");
                }
                throw new NullPointerException("Null cropRect");
            }
            throw new NullPointerException("Null size");
        }
        throw new NullPointerException("Null data");
    }

    @NonNull
    public q a() {
        return this.f4743h;
    }

    @NonNull
    public Rect b() {
        return this.f4740e;
    }

    @NonNull
    public T c() {
        return this.f4736a;
    }

    @Nullable
    public m d() {
        return this.f4737b;
    }

    public int e() {
        return this.f4738c;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0017, code lost:
        r1 = r4.f4737b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean equals(java.lang.Object r5) {
        /*
            r4 = this;
            r0 = 1
            if (r5 != r4) goto L_0x0004
            return r0
        L_0x0004:
            boolean r1 = r5 instanceof androidx.camera.core.processing.t
            r2 = 0
            if (r1 == 0) goto L_0x006f
            androidx.camera.core.processing.t r5 = (androidx.camera.core.processing.t) r5
            T r1 = r4.f4736a
            java.lang.Object r3 = r5.c()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x006d
            androidx.camera.core.impl.utils.m r1 = r4.f4737b
            if (r1 != 0) goto L_0x0022
            androidx.camera.core.impl.utils.m r1 = r5.d()
            if (r1 != 0) goto L_0x006d
            goto L_0x002c
        L_0x0022:
            androidx.camera.core.impl.utils.m r3 = r5.d()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x006d
        L_0x002c:
            int r1 = r4.f4738c
            int r3 = r5.e()
            if (r1 != r3) goto L_0x006d
            android.util.Size r1 = r4.f4739d
            android.util.Size r3 = r5.h()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x006d
            android.graphics.Rect r1 = r4.f4740e
            android.graphics.Rect r3 = r5.b()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x006d
            int r1 = r4.f4741f
            int r3 = r5.f()
            if (r1 != r3) goto L_0x006d
            android.graphics.Matrix r1 = r4.f4742g
            android.graphics.Matrix r3 = r5.g()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x006d
            androidx.camera.core.impl.q r1 = r4.f4743h
            androidx.camera.core.impl.q r5 = r5.a()
            boolean r5 = r1.equals(r5)
            if (r5 == 0) goto L_0x006d
            goto L_0x006e
        L_0x006d:
            r0 = r2
        L_0x006e:
            return r0
        L_0x006f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.processing.b.equals(java.lang.Object):boolean");
    }

    public int f() {
        return this.f4741f;
    }

    @NonNull
    public Matrix g() {
        return this.f4742g;
    }

    @NonNull
    public Size h() {
        return this.f4739d;
    }

    public int hashCode() {
        int hashCode = (this.f4736a.hashCode() ^ 1000003) * 1000003;
        m mVar = this.f4737b;
        return ((((((((((((hashCode ^ (mVar == null ? 0 : mVar.hashCode())) * 1000003) ^ this.f4738c) * 1000003) ^ this.f4739d.hashCode()) * 1000003) ^ this.f4740e.hashCode()) * 1000003) ^ this.f4741f) * 1000003) ^ this.f4742g.hashCode()) * 1000003) ^ this.f4743h.hashCode();
    }

    public String toString() {
        return "Packet{data=" + this.f4736a + ", exif=" + this.f4737b + ", format=" + this.f4738c + ", size=" + this.f4739d + ", cropRect=" + this.f4740e + ", rotationDegrees=" + this.f4741f + ", sensorToBufferTransform=" + this.f4742g + ", cameraCaptureResult=" + this.f4743h + "}";
    }
}
