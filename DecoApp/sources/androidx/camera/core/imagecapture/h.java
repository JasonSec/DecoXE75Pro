package androidx.camera.core.imagecapture;

import android.graphics.Matrix;
import android.graphics.Rect;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.impl.o;
import java.util.List;
import java.util.concurrent.Executor;

final class h extends r0 {

    /* renamed from: a  reason: collision with root package name */
    private final Executor f4059a;

    /* renamed from: b  reason: collision with root package name */
    private final ImageCapture.m f4060b;

    /* renamed from: c  reason: collision with root package name */
    private final ImageCapture.n f4061c;

    /* renamed from: d  reason: collision with root package name */
    private final ImageCapture.o f4062d;

    /* renamed from: e  reason: collision with root package name */
    private final Rect f4063e;

    /* renamed from: f  reason: collision with root package name */
    private final Matrix f4064f;

    /* renamed from: g  reason: collision with root package name */
    private final int f4065g;

    /* renamed from: h  reason: collision with root package name */
    private final int f4066h;

    /* renamed from: i  reason: collision with root package name */
    private final int f4067i;

    /* renamed from: j  reason: collision with root package name */
    private final List<o> f4068j;

    h(Executor executor, @Nullable ImageCapture.m mVar, @Nullable ImageCapture.n nVar, @Nullable ImageCapture.o oVar, Rect rect, Matrix matrix, int i10, int i11, int i12, List<o> list) {
        if (executor != null) {
            this.f4059a = executor;
            this.f4060b = mVar;
            this.f4061c = nVar;
            this.f4062d = oVar;
            if (rect != null) {
                this.f4063e = rect;
                if (matrix != null) {
                    this.f4064f = matrix;
                    this.f4065g = i10;
                    this.f4066h = i11;
                    this.f4067i = i12;
                    if (list != null) {
                        this.f4068j = list;
                        return;
                    }
                    throw new NullPointerException("Null sessionConfigCameraCaptureCallbacks");
                }
                throw new NullPointerException("Null sensorToBufferTransform");
            }
            throw new NullPointerException("Null cropRect");
        }
        throw new NullPointerException("Null appExecutor");
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public Executor d() {
        return this.f4059a;
    }

    /* access modifiers changed from: package-private */
    public int e() {
        return this.f4067i;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x002c, code lost:
        r1 = r4.f4061c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0041, code lost:
        r1 = r4.f4062d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0017, code lost:
        r1 = r4.f4060b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean equals(java.lang.Object r5) {
        /*
            r4 = this;
            r0 = 1
            if (r5 != r4) goto L_0x0004
            return r0
        L_0x0004:
            boolean r1 = r5 instanceof androidx.camera.core.imagecapture.r0
            r2 = 0
            if (r1 == 0) goto L_0x0095
            androidx.camera.core.imagecapture.r0 r5 = (androidx.camera.core.imagecapture.r0) r5
            java.util.concurrent.Executor r1 = r4.f4059a
            java.util.concurrent.Executor r3 = r5.d()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x0093
            androidx.camera.core.ImageCapture$m r1 = r4.f4060b
            if (r1 != 0) goto L_0x0022
            androidx.camera.core.ImageCapture$m r1 = r5.g()
            if (r1 != 0) goto L_0x0093
            goto L_0x002c
        L_0x0022:
            androidx.camera.core.ImageCapture$m r3 = r5.g()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x0093
        L_0x002c:
            androidx.camera.core.ImageCapture$n r1 = r4.f4061c
            if (r1 != 0) goto L_0x0037
            androidx.camera.core.ImageCapture$n r1 = r5.i()
            if (r1 != 0) goto L_0x0093
            goto L_0x0041
        L_0x0037:
            androidx.camera.core.ImageCapture$n r3 = r5.i()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x0093
        L_0x0041:
            androidx.camera.core.ImageCapture$o r1 = r4.f4062d
            if (r1 != 0) goto L_0x004c
            androidx.camera.core.ImageCapture$o r1 = r5.j()
            if (r1 != 0) goto L_0x0093
            goto L_0x0056
        L_0x004c:
            androidx.camera.core.ImageCapture$o r3 = r5.j()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x0093
        L_0x0056:
            android.graphics.Rect r1 = r4.f4063e
            android.graphics.Rect r3 = r5.f()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x0093
            android.graphics.Matrix r1 = r4.f4064f
            android.graphics.Matrix r3 = r5.l()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x0093
            int r1 = r4.f4065g
            int r3 = r5.k()
            if (r1 != r3) goto L_0x0093
            int r1 = r4.f4066h
            int r3 = r5.h()
            if (r1 != r3) goto L_0x0093
            int r1 = r4.f4067i
            int r3 = r5.e()
            if (r1 != r3) goto L_0x0093
            java.util.List<androidx.camera.core.impl.o> r1 = r4.f4068j
            java.util.List r5 = r5.m()
            boolean r5 = r1.equals(r5)
            if (r5 == 0) goto L_0x0093
            goto L_0x0094
        L_0x0093:
            r0 = r2
        L_0x0094:
            return r0
        L_0x0095:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.imagecapture.h.equals(java.lang.Object):boolean");
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public Rect f() {
        return this.f4063e;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public ImageCapture.m g() {
        return this.f4060b;
    }

    /* access modifiers changed from: package-private */
    @IntRange(from = 1, to = 100)
    public int h() {
        return this.f4066h;
    }

    public int hashCode() {
        int hashCode = (this.f4059a.hashCode() ^ 1000003) * 1000003;
        ImageCapture.m mVar = this.f4060b;
        int i10 = 0;
        int hashCode2 = (hashCode ^ (mVar == null ? 0 : mVar.hashCode())) * 1000003;
        ImageCapture.n nVar = this.f4061c;
        int hashCode3 = (hashCode2 ^ (nVar == null ? 0 : nVar.hashCode())) * 1000003;
        ImageCapture.o oVar = this.f4062d;
        if (oVar != null) {
            i10 = oVar.hashCode();
        }
        return ((((((((((((hashCode3 ^ i10) * 1000003) ^ this.f4063e.hashCode()) * 1000003) ^ this.f4064f.hashCode()) * 1000003) ^ this.f4065g) * 1000003) ^ this.f4066h) * 1000003) ^ this.f4067i) * 1000003) ^ this.f4068j.hashCode();
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public ImageCapture.n i() {
        return this.f4061c;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public ImageCapture.o j() {
        return this.f4062d;
    }

    /* access modifiers changed from: package-private */
    public int k() {
        return this.f4065g;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public Matrix l() {
        return this.f4064f;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public List<o> m() {
        return this.f4068j;
    }

    public String toString() {
        return "TakePictureRequest{appExecutor=" + this.f4059a + ", inMemoryCallback=" + this.f4060b + ", onDiskCallback=" + this.f4061c + ", outputFileOptions=" + this.f4062d + ", cropRect=" + this.f4063e + ", sensorToBufferTransform=" + this.f4064f + ", rotationDegrees=" + this.f4065g + ", jpegQuality=" + this.f4066h + ", captureMode=" + this.f4067i + ", sessionConfigCameraCaptureCallbacks=" + this.f4068j + "}";
    }
}
