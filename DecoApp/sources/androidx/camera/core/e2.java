package androidx.camera.core;

import android.graphics.Matrix;
import android.media.ImageReader;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.j2;

@RequiresApi(21)
class e2 extends d {

    /* renamed from: d  reason: collision with root package name */
    private volatile j2 f3950d = null;

    /* renamed from: e  reason: collision with root package name */
    private volatile Long f3951e = null;

    /* renamed from: f  reason: collision with root package name */
    private volatile Integer f3952f = null;

    /* renamed from: g  reason: collision with root package name */
    private volatile Matrix f3953g = null;

    e2(@NonNull ImageReader imageReader) {
        super(imageReader);
    }

    private q1 m(q1 q1Var) {
        m1 e32 = q1Var.e3();
        return new y2(q1Var, x1.f(this.f3950d != null ? this.f3950d : e32.b(), this.f3951e != null ? this.f3951e.longValue() : e32.d(), this.f3952f != null ? this.f3952f.intValue() : e32.c(), this.f3953g != null ? this.f3953g : e32.e()));
    }

    @Nullable
    public q1 b() {
        return m(super.h());
    }

    @Nullable
    public q1 h() {
        return m(super.h());
    }

    /* access modifiers changed from: package-private */
    public void n(int i10) {
        this.f3952f = Integer.valueOf(i10);
    }

    /* access modifiers changed from: package-private */
    public void o(@NonNull Matrix matrix) {
        this.f3953g = matrix;
    }

    /* access modifiers changed from: package-private */
    public void p(@NonNull j2 j2Var) {
        this.f3950d = j2Var;
    }

    /* access modifiers changed from: package-private */
    public void q(long j10) {
        this.f3951e = Long.valueOf(j10);
    }
}
