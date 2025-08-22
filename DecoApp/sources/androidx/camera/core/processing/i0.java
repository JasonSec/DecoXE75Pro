package androidx.camera.core.processing;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Size;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.SurfaceOutput;
import androidx.camera.core.SurfaceRequest;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.utils.futures.c;
import androidx.camera.core.impl.utils.futures.f;
import androidx.camera.core.impl.utils.t;
import androidx.camera.core.impl.utils.u;
import androidx.core.util.r;
import java.util.Collections;

@RequiresApi(api = 21)
public class i0 implements q<b0, b0> {

    /* renamed from: a  reason: collision with root package name */
    private final SurfaceOutput.GlTransformOptions f4783a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    final f0 f4784b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    final CameraInternal f4785c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private b0 f4786d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private b0 f4787e;

    class a implements c<SurfaceOutput> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SurfaceRequest f4788a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ z f4789b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ z f4790c;

        a(SurfaceRequest surfaceRequest, z zVar, z zVar2) {
            this.f4788a = surfaceRequest;
            this.f4789b = zVar;
            this.f4790c = zVar2;
        }

        public void a(@NonNull Throwable th2) {
            this.f4788a.A();
        }

        /* renamed from: b */
        public void onSuccess(@Nullable SurfaceOutput surfaceOutput) {
            r.l(surfaceOutput);
            i0.this.f4784b.b(surfaceOutput);
            i0.this.f4784b.a(this.f4788a);
            i0.this.h(this.f4789b, this.f4788a, this.f4790c, surfaceOutput);
        }
    }

    static /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f4792a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|6) */
        /* JADX WARNING: Code restructure failed: missing block: B:7:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        static {
            /*
                androidx.camera.core.SurfaceOutput$GlTransformOptions[] r0 = androidx.camera.core.SurfaceOutput.GlTransformOptions.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f4792a = r0
                androidx.camera.core.SurfaceOutput$GlTransformOptions r1 = androidx.camera.core.SurfaceOutput.GlTransformOptions.APPLY_CROP_ROTATE_AND_MIRRORING     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f4792a     // Catch:{ NoSuchFieldError -> 0x001d }
                androidx.camera.core.SurfaceOutput$GlTransformOptions r1 = androidx.camera.core.SurfaceOutput.GlTransformOptions.USE_SURFACE_TEXTURE_TRANSFORM     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.processing.i0.b.<clinit>():void");
        }
    }

    public i0(@NonNull CameraInternal cameraInternal, @NonNull SurfaceOutput.GlTransformOptions glTransformOptions, @NonNull f0 f0Var) {
        this.f4785c = cameraInternal;
        this.f4783a = glTransformOptions;
        this.f4784b = f0Var;
    }

    @NonNull
    private z d(@NonNull z zVar) {
        int i10 = b.f4792a[this.f4783a.ordinal()];
        if (i10 == 1) {
            Size C = zVar.C();
            Rect x10 = zVar.x();
            int A = zVar.A();
            boolean z10 = zVar.z();
            Size size = u.g(A) ? new Size(x10.height(), x10.width()) : u.k(x10);
            Matrix matrix = new Matrix(zVar.B());
            matrix.postConcat(u.e(u.r(C), new RectF(x10), A, z10));
            return new z(zVar.D(), size, zVar.y(), matrix, false, u.p(size), 0, false);
        } else if (i10 == 2) {
            return new z(zVar.D(), zVar.C(), zVar.y(), zVar.B(), false, zVar.x(), zVar.A(), zVar.z());
        } else {
            throw new AssertionError("Unknown GlTransformOptions: " + this.f4783a);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e() {
        b0 b0Var = this.f4786d;
        if (b0Var != null) {
            for (z c10 : b0Var.b()) {
                c10.c();
            }
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void f(SurfaceOutput surfaceOutput, z zVar, z zVar2, SurfaceRequest.e eVar) {
        int b10 = eVar.b() - surfaceOutput.c();
        if (zVar.z()) {
            b10 = -b10;
        }
        zVar2.M(u.w(b10));
    }

    private void g(@NonNull z zVar, @NonNull z zVar2) {
        z zVar3 = zVar2;
        f.b(zVar3.u(this.f4783a, zVar.C(), zVar.x(), zVar.A(), zVar.z()), new a(zVar.v(this.f4785c), zVar, zVar2), androidx.camera.core.impl.utils.executor.a.e());
    }

    /* access modifiers changed from: package-private */
    public void h(@NonNull z zVar, @NonNull SurfaceRequest surfaceRequest, @NonNull z zVar2, @NonNull SurfaceOutput surfaceOutput) {
        surfaceRequest.y(androidx.camera.core.impl.utils.executor.a.e(), new g0(surfaceOutput, zVar, zVar2));
    }

    @MainThread
    @NonNull
    /* renamed from: i */
    public b0 a(@NonNull b0 b0Var) {
        t.b();
        boolean z10 = true;
        if (b0Var.b().size() != 1) {
            z10 = false;
        }
        r.b(z10, "Multiple input stream not supported yet.");
        this.f4787e = b0Var;
        z zVar = b0Var.b().get(0);
        z d10 = d(zVar);
        g(zVar, d10);
        b0 a10 = b0.a(Collections.singletonList(d10));
        this.f4786d = a10;
        return a10;
    }

    public void release() {
        this.f4784b.release();
        androidx.camera.core.impl.utils.executor.a.e().execute(new h0(this));
    }
}
