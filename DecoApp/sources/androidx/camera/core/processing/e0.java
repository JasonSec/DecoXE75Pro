package androidx.camera.core.processing;

import android.graphics.Rect;
import android.graphics.RectF;
import android.opengl.Matrix;
import android.util.Size;
import android.view.Surface;
import androidx.annotation.AnyThread;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.camera.core.SurfaceOutput;
import androidx.camera.core.impl.utils.s;
import androidx.camera.core.impl.utils.u;
import androidx.camera.core.y1;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.util.d;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicReference;

@RequiresApi(21)
final class e0 implements SurfaceOutput {

    /* renamed from: r  reason: collision with root package name */
    private static final String f4753r = "SurfaceOutputImpl";

    /* renamed from: a  reason: collision with root package name */
    private final Object f4754a = new Object();
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final Surface f4755b;

    /* renamed from: c  reason: collision with root package name */
    private final int f4756c;

    /* renamed from: d  reason: collision with root package name */
    private final int f4757d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    private final Size f4758e;

    /* renamed from: f  reason: collision with root package name */
    private final SurfaceOutput.GlTransformOptions f4759f;

    /* renamed from: g  reason: collision with root package name */
    private final Size f4760g;

    /* renamed from: h  reason: collision with root package name */
    private final Rect f4761h;

    /* renamed from: i  reason: collision with root package name */
    private final int f4762i;

    /* renamed from: j  reason: collision with root package name */
    private final boolean f4763j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    private final float[] f4764k = new float[16];
    @GuardedBy("mLock")
    @Nullable

    /* renamed from: l  reason: collision with root package name */
    private d<SurfaceOutput.Event> f4765l;
    @GuardedBy("mLock")
    @Nullable

    /* renamed from: m  reason: collision with root package name */
    private Executor f4766m;
    @GuardedBy("mLock")

    /* renamed from: n  reason: collision with root package name */
    private boolean f4767n = false;
    @GuardedBy("mLock")

    /* renamed from: o  reason: collision with root package name */
    private boolean f4768o = false;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    private final e3.a<Void> f4769p;

    /* renamed from: q  reason: collision with root package name */
    private CallbackToFutureAdapter.a<Void> f4770q;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f4771a;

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
                f4771a = r0
                androidx.camera.core.SurfaceOutput$GlTransformOptions r1 = androidx.camera.core.SurfaceOutput.GlTransformOptions.USE_SURFACE_TEXTURE_TRANSFORM     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f4771a     // Catch:{ NoSuchFieldError -> 0x001d }
                androidx.camera.core.SurfaceOutput$GlTransformOptions r1 = androidx.camera.core.SurfaceOutput.GlTransformOptions.APPLY_CROP_ROTATE_AND_MIRRORING     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.processing.e0.a.<clinit>():void");
        }
    }

    e0(@NonNull Surface surface, int i10, int i11, @NonNull Size size, @NonNull SurfaceOutput.GlTransformOptions glTransformOptions, @NonNull Size size2, @NonNull Rect rect, int i12, boolean z10) {
        this.f4755b = surface;
        this.f4756c = i10;
        this.f4757d = i11;
        this.f4758e = size;
        this.f4759f = glTransformOptions;
        this.f4760g = size2;
        this.f4761h = new Rect(rect);
        this.f4763j = z10;
        if (glTransformOptions == SurfaceOutput.GlTransformOptions.APPLY_CROP_ROTATE_AND_MIRRORING) {
            this.f4762i = i12;
            h();
        } else {
            this.f4762i = 0;
        }
        this.f4769p = CallbackToFutureAdapter.a(new c0(this));
    }

    private void h() {
        Matrix.setIdentityM(this.f4764k, 0);
        Matrix.translateM(this.f4764k, 0, 0.0f, 1.0f, 0.0f);
        Matrix.scaleM(this.f4764k, 0, 1.0f, -1.0f, 1.0f);
        s.d(this.f4764k, (float) this.f4762i, 0.5f, 0.5f);
        if (this.f4763j) {
            Matrix.translateM(this.f4764k, 0, 1.0f, 0.0f, 0.0f);
            Matrix.scaleM(this.f4764k, 0, -1.0f, 1.0f, 1.0f);
        }
        Size o10 = u.o(this.f4760g, this.f4762i);
        android.graphics.Matrix e10 = u.e(u.r(this.f4760g), u.r(o10), this.f4762i, this.f4763j);
        RectF rectF = new RectF(this.f4761h);
        e10.mapRect(rectF);
        float width = rectF.left / ((float) o10.getWidth());
        float height = ((((float) o10.getHeight()) - rectF.height()) - rectF.top) / ((float) o10.getHeight());
        float height2 = rectF.height() / ((float) o10.getHeight());
        Matrix.translateM(this.f4764k, 0, width, height, 0.0f);
        Matrix.scaleM(this.f4764k, 0, rectF.width() / ((float) o10.getWidth()), height2, 1.0f);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object k(CallbackToFutureAdapter.a aVar) throws Exception {
        this.f4770q = aVar;
        return "SurfaceOutputImpl close future complete";
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l(AtomicReference atomicReference) {
        ((d) atomicReference.get()).accept(SurfaceOutput.Event.c(0, this));
    }

    @NonNull
    public Size a() {
        return this.f4758e;
    }

    @AnyThread
    public void b(@NonNull float[] fArr, @NonNull float[] fArr2) {
        int i10 = a.f4771a[this.f4759f.ordinal()];
        if (i10 == 1) {
            System.arraycopy(fArr2, 0, fArr, 0, 16);
        } else if (i10 == 2) {
            System.arraycopy(this.f4764k, 0, fArr, 0, 16);
        } else {
            throw new AssertionError("Unknown GlTransformOptions: " + this.f4759f);
        }
    }

    public int c() {
        return this.f4762i;
    }

    @AnyThread
    public void close() {
        synchronized (this.f4754a) {
            if (!this.f4768o) {
                this.f4768o = true;
            }
        }
        this.f4770q.c(null);
    }

    @NonNull
    public Surface d(@NonNull Executor executor, @NonNull d<SurfaceOutput.Event> dVar) {
        boolean z10;
        synchronized (this.f4754a) {
            this.f4766m = executor;
            this.f4765l = dVar;
            z10 = this.f4767n;
        }
        if (z10) {
            m();
        }
        return this.f4755b;
    }

    public int e() {
        return this.f4756c;
    }

    public int getFormat() {
        return this.f4757d;
    }

    @NonNull
    public e3.a<Void> i() {
        return this.f4769p;
    }

    @RestrictTo({RestrictTo.Scope.TESTS})
    public boolean j() {
        boolean z10;
        synchronized (this.f4754a) {
            z10 = this.f4768o;
        }
        return z10;
    }

    public void m() {
        Executor executor;
        AtomicReference atomicReference = new AtomicReference();
        synchronized (this.f4754a) {
            if (this.f4766m != null) {
                d<SurfaceOutput.Event> dVar = this.f4765l;
                if (dVar != null) {
                    if (!this.f4768o) {
                        atomicReference.set(dVar);
                        executor = this.f4766m;
                        this.f4767n = false;
                    }
                    executor = null;
                }
            }
            this.f4767n = true;
            executor = null;
        }
        if (executor != null) {
            try {
                executor.execute(new d0(this, atomicReference));
            } catch (RejectedExecutionException e10) {
                y1.b(f4753r, "Processor executor closed. Close request not posted.", e10);
            }
        }
    }
}
