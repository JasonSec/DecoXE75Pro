package androidx.camera.core.processing;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Range;
import android.util.Size;
import android.view.Surface;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.SurfaceOutput;
import androidx.camera.core.SurfaceRequest;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.utils.futures.f;
import androidx.camera.core.impl.utils.t;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.util.r;
import e3.a;

@RequiresApi(api = 21)
public class z extends DeferrableSurface {

    /* renamed from: n  reason: collision with root package name */
    private final a<Surface> f4856n;

    /* renamed from: o  reason: collision with root package name */
    CallbackToFutureAdapter.a<Surface> f4857o;

    /* renamed from: p  reason: collision with root package name */
    private final Matrix f4858p;

    /* renamed from: q  reason: collision with root package name */
    private final boolean f4859q;

    /* renamed from: r  reason: collision with root package name */
    private final Rect f4860r;

    /* renamed from: s  reason: collision with root package name */
    private final boolean f4861s;

    /* renamed from: t  reason: collision with root package name */
    private final int f4862t;

    /* renamed from: u  reason: collision with root package name */
    private int f4863u;
    @Nullable

    /* renamed from: v  reason: collision with root package name */
    private e0 f4864v;

    /* renamed from: w  reason: collision with root package name */
    private boolean f4865w = false;

    /* renamed from: x  reason: collision with root package name */
    private boolean f4866x = false;
    @Nullable

    /* renamed from: y  reason: collision with root package name */
    private SurfaceRequest f4867y;

    public z(int i10, @NonNull Size size, int i11, @NonNull Matrix matrix, boolean z10, @NonNull Rect rect, int i12, boolean z11) {
        super(size, i11);
        this.f4862t = i10;
        this.f4858p = matrix;
        this.f4859q = z10;
        this.f4860r = rect;
        this.f4863u = i12;
        this.f4861s = z11;
        this.f4856n = CallbackToFutureAdapter.a(new u(this, size));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F() {
        e0 e0Var = this.f4864v;
        if (e0Var != null) {
            e0Var.m();
            this.f4864v = null;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ a G(SurfaceOutput.GlTransformOptions glTransformOptions, Size size, Rect rect, int i10, boolean z10, Surface surface) throws Exception {
        r.l(surface);
        try {
            k();
            e0 e0Var = new e0(surface, D(), y(), C(), glTransformOptions, size, rect, i10, z10);
            e0Var.i().addListener(new v(this), androidx.camera.core.impl.utils.executor.a.a());
            this.f4864v = e0Var;
            return f.h(e0Var);
        } catch (DeferrableSurface.SurfaceClosedException e10) {
            return f.f(e10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object H(Size size, CallbackToFutureAdapter.a aVar) throws Exception {
        this.f4857o = aVar;
        return "SettableFuture size: " + size + " hashCode: " + hashCode();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void I(DeferrableSurface deferrableSurface) {
        deferrableSurface.d();
        deferrableSurface.c();
    }

    @MainThread
    private void J() {
        SurfaceRequest surfaceRequest = this.f4867y;
        if (surfaceRequest != null) {
            surfaceRequest.z(SurfaceRequest.e.d(this.f4860r, this.f4863u, -1));
        }
    }

    public int A() {
        return this.f4863u;
    }

    @NonNull
    public Matrix B() {
        return this.f4858p;
    }

    @NonNull
    public Size C() {
        return f();
    }

    public int D() {
        return this.f4862t;
    }

    public boolean E() {
        return this.f4859q;
    }

    @MainThread
    public void K(@NonNull DeferrableSurface deferrableSurface) throws DeferrableSurface.SurfaceClosedException {
        t.b();
        L(deferrableSurface.h());
        deferrableSurface.k();
        i().addListener(new x(deferrableSurface), androidx.camera.core.impl.utils.executor.a.a());
    }

    @MainThread
    public void L(@NonNull a<Surface> aVar) {
        t.b();
        r.o(!this.f4865w, "Provider can only be linked once.");
        this.f4865w = true;
        f.k(aVar, this.f4857o);
    }

    @MainThread
    public void M(int i10) {
        t.b();
        if (this.f4863u != i10) {
            this.f4863u = i10;
            J();
        }
    }

    public final void c() {
        super.c();
        androidx.camera.core.impl.utils.executor.a.e().execute(new w(this));
    }

    /* access modifiers changed from: protected */
    @NonNull
    public a<Surface> o() {
        return this.f4856n;
    }

    @MainThread
    @NonNull
    public a<SurfaceOutput> u(@NonNull SurfaceOutput.GlTransformOptions glTransformOptions, @NonNull Size size, @NonNull Rect rect, int i10, boolean z10) {
        t.b();
        r.o(!this.f4866x, "Consumer can only be linked once.");
        this.f4866x = true;
        return f.p(h(), new y(this, glTransformOptions, size, rect, i10, z10), androidx.camera.core.impl.utils.executor.a.e());
    }

    @MainThread
    @NonNull
    public SurfaceRequest v(@NonNull CameraInternal cameraInternal) {
        return w(cameraInternal, (Range<Integer>) null);
    }

    @MainThread
    @NonNull
    public SurfaceRequest w(@NonNull CameraInternal cameraInternal, @Nullable Range<Integer> range) {
        t.b();
        SurfaceRequest surfaceRequest = new SurfaceRequest(C(), cameraInternal, true, range);
        try {
            K(surfaceRequest.l());
            this.f4867y = surfaceRequest;
            J();
            return surfaceRequest;
        } catch (DeferrableSurface.SurfaceClosedException e10) {
            throw new AssertionError("Surface is somehow already closed", e10);
        }
    }

    @NonNull
    public Rect x() {
        return this.f4860r;
    }

    public int y() {
        return g();
    }

    public boolean z() {
        return this.f4861s;
    }
}
