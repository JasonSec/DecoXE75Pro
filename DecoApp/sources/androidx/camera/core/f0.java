package androidx.camera.core;

import android.view.Display;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.b0;

@RequiresApi(21)
public final class f0 extends d2 {

    /* renamed from: b  reason: collision with root package name */
    private final float f3958b;

    /* renamed from: c  reason: collision with root package name */
    private final float f3959c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    private final Display f3960d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    private final CameraInfo f3961e;

    public f0(@NonNull Display display, @NonNull CameraInfo cameraInfo, float f10, float f11) {
        this.f3958b = f10;
        this.f3959c = f11;
        this.f3960d = display;
        this.f3961e = cameraInfo;
    }

    @Nullable
    private Integer e() {
        CameraInfo cameraInfo = this.f3961e;
        if (cameraInfo instanceof b0) {
            return ((b0) cameraInfo).d();
        }
        return null;
    }

    private int f(boolean z10) {
        try {
            int s10 = this.f3961e.s(this.f3960d.getRotation());
            return z10 ? (360 - s10) % 360 : s10;
        } catch (Exception unused) {
            return 0;
        }
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0038  */
    @androidx.annotation.NonNull
    @androidx.annotation.RestrictTo({androidx.annotation.RestrictTo.Scope.LIBRARY_GROUP})
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public android.graphics.PointF a(float r9, float r10) {
        /*
            r8 = this;
            float r0 = r8.f3958b
            float r1 = r8.f3959c
            java.lang.Integer r2 = r8.e()
            if (r2 == 0) goto L_0x0012
            int r2 = r2.intValue()
            if (r2 != 0) goto L_0x0012
            r2 = 1
            goto L_0x0013
        L_0x0012:
            r2 = 0
        L_0x0013:
            int r3 = r8.f(r2)
            r4 = 270(0x10e, float:3.78E-43)
            r5 = 90
            if (r3 == r5) goto L_0x0026
            if (r3 != r4) goto L_0x0020
            goto L_0x0026
        L_0x0020:
            r6 = r10
            r10 = r9
            r9 = r6
            r7 = r1
            r1 = r0
            r0 = r7
        L_0x0026:
            if (r3 == r5) goto L_0x0034
            r5 = 180(0xb4, float:2.52E-43)
            if (r3 == r5) goto L_0x0032
            if (r3 == r4) goto L_0x002f
            goto L_0x0036
        L_0x002f:
            float r10 = r1 - r10
            goto L_0x0036
        L_0x0032:
            float r10 = r1 - r10
        L_0x0034:
            float r9 = r0 - r9
        L_0x0036:
            if (r2 == 0) goto L_0x003a
            float r10 = r1 - r10
        L_0x003a:
            float r10 = r10 / r1
            float r9 = r9 / r0
            android.graphics.PointF r0 = new android.graphics.PointF
            r0.<init>(r10, r9)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.f0.a(float, float):android.graphics.PointF");
    }
}
