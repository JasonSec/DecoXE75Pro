package androidx.camera.core.imagecapture;

import android.graphics.Matrix;
import android.graphics.Rect;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.impl.i0;
import androidx.camera.core.impl.l0;
import androidx.camera.core.q1;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@RequiresApi(api = 21)
class c0 {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final ImageCapture.o f4024a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final Rect f4025b;

    /* renamed from: c  reason: collision with root package name */
    private final int f4026c;

    /* renamed from: d  reason: collision with root package name */
    private final int f4027d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    private final Matrix f4028e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    private final j0 f4029f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    private final String f4030g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    private final List<Integer> f4031h = new ArrayList();

    c0(@NonNull i0 i0Var, @Nullable ImageCapture.o oVar, @NonNull Rect rect, int i10, int i11, @NonNull Matrix matrix, @NonNull j0 j0Var) {
        this.f4024a = oVar;
        this.f4027d = i11;
        this.f4026c = i10;
        this.f4025b = rect;
        this.f4028e = matrix;
        this.f4029f = j0Var;
        this.f4030g = String.valueOf(i0Var.hashCode());
        List<l0> c10 = i0Var.c();
        Objects.requireNonNull(c10);
        for (l0 id2 : c10) {
            this.f4031h.add(Integer.valueOf(id2.getId()));
        }
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public Rect a() {
        return this.f4025b;
    }

    /* access modifiers changed from: package-private */
    public int b() {
        return this.f4027d;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public ImageCapture.o c() {
        return this.f4024a;
    }

    /* access modifiers changed from: package-private */
    public int d() {
        return this.f4026c;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public Matrix e() {
        return this.f4028e;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public List<Integer> f() {
        return this.f4031h;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public String g() {
        return this.f4030g;
    }

    /* access modifiers changed from: package-private */
    public boolean h() {
        return this.f4029f.d();
    }

    /* access modifiers changed from: package-private */
    public boolean i() {
        return c() == null;
    }

    /* access modifiers changed from: package-private */
    @MainThread
    public void j(@NonNull ImageCapture.p pVar) {
        this.f4029f.a(pVar);
    }

    /* access modifiers changed from: package-private */
    @MainThread
    public void k(@NonNull q1 q1Var) {
        this.f4029f.c(q1Var);
    }

    /* access modifiers changed from: package-private */
    @MainThread
    public void l() {
        this.f4029f.f();
    }

    /* access modifiers changed from: package-private */
    @MainThread
    public void m(@NonNull ImageCaptureException imageCaptureException) {
        this.f4029f.b(imageCaptureException);
    }
}
