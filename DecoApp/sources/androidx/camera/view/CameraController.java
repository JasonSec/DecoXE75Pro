package androidx.camera.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Matrix;
import android.util.Size;
import android.view.Display;
import androidx.annotation.DoNotInline;
import androidx.annotation.FloatRange;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.OptIn;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.camera.core.CameraControl;
import androidx.camera.core.CameraEffect;
import androidx.camera.core.CameraInfo;
import androidx.camera.core.CameraInfoUnavailableException;
import androidx.camera.core.CameraSelector;
import androidx.camera.core.FocusMeteringAction;
import androidx.camera.core.ImageAnalysis;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.VideoCapture;
import androidx.camera.core.ViewPort;
import androidx.camera.core.c2;
import androidx.camera.core.d2;
import androidx.camera.core.i0;
import androidx.camera.core.i2;
import androidx.camera.core.impl.ImageOutputConfig;
import androidx.camera.core.impl.utils.t;
import androidx.camera.core.l3;
import androidx.camera.core.m;
import androidx.camera.core.x3;
import androidx.camera.core.y1;
import androidx.camera.lifecycle.g;
import androidx.camera.view.transform.d;
import androidx.camera.view.v;
import androidx.camera.view.video.ExperimentalVideo;
import androidx.camera.view.video.OnVideoSavedCallback;
import androidx.camera.view.video.e;
import androidx.camera.view.video.f;
import androidx.core.util.r;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

@RequiresApi(21)
public abstract class CameraController {
    private static final String E = "CameraController";
    private static final String F = "Camera not initialized.";
    private static final String G = "PreviewView not attached to CameraController.";
    private static final String H = "Use cases not attached to camera.";
    private static final String I = "ImageCapture disabled.";
    private static final String J = "VideoCapture disabled.";
    private static final float K = 0.16666667f;
    private static final float L = 0.25f;
    public static final int M = 1;
    public static final int N = 0;
    public static final int O = 1;
    public static final int P = 2;
    public static final int Q = 3;
    public static final int R = 4;
    public static final int S = 1;
    public static final int T = 2;
    @ExperimentalVideo
    public static final int U = 4;
    final f0<Integer> A = new f0<>(0);
    @NonNull
    private List<CameraEffect> B = Collections.emptyList();
    private final Context C;
    @NonNull
    private final e3.a<Void> D;

    /* renamed from: a  reason: collision with root package name */
    CameraSelector f5176a = CameraSelector.f3608e;

    /* renamed from: b  reason: collision with root package name */
    private int f5177b = 3;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    i2 f5178c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    OutputSize f5179d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    ImageCapture f5180e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    OutputSize f5181f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    Executor f5182g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private Executor f5183h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    private Executor f5184i;
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    private ImageAnalysis.a f5185j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    ImageAnalysis f5186k;
    @Nullable

    /* renamed from: l  reason: collision with root package name */
    OutputSize f5187l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    VideoCapture f5188m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    final AtomicBoolean f5189n = new AtomicBoolean(false);
    @Nullable

    /* renamed from: o  reason: collision with root package name */
    OutputSize f5190o;
    @Nullable

    /* renamed from: p  reason: collision with root package name */
    m f5191p;
    @Nullable

    /* renamed from: q  reason: collision with root package name */
    g f5192q;
    @Nullable

    /* renamed from: r  reason: collision with root package name */
    ViewPort f5193r;
    @Nullable

    /* renamed from: s  reason: collision with root package name */
    i2.d f5194s;
    @Nullable

    /* renamed from: t  reason: collision with root package name */
    Display f5195t;

    /* renamed from: u  reason: collision with root package name */
    private final v f5196u;
    @VisibleForTesting
    @NonNull

    /* renamed from: v  reason: collision with root package name */
    final v.b f5197v;

    /* renamed from: w  reason: collision with root package name */
    private boolean f5198w = true;

    /* renamed from: x  reason: collision with root package name */
    private boolean f5199x = true;

    /* renamed from: y  reason: collision with root package name */
    private final g<x3> f5200y = new g<>();

    /* renamed from: z  reason: collision with root package name */
    private final g<Integer> f5201z = new g<>();

    @RequiresApi(21)
    public static final class OutputSize {

        /* renamed from: c  reason: collision with root package name */
        public static final int f5202c = -1;

        /* renamed from: a  reason: collision with root package name */
        private final int f5203a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private final Size f5204b;

        @RestrictTo({RestrictTo.Scope.LIBRARY})
        @Retention(RetentionPolicy.SOURCE)
        public @interface OutputAspectRatio {
        }

        public OutputSize(int i10) {
            r.a(i10 != -1);
            this.f5203a = i10;
            this.f5204b = null;
        }

        public OutputSize(@NonNull Size size) {
            r.l(size);
            this.f5203a = -1;
            this.f5204b = size;
        }

        public int a() {
            return this.f5203a;
        }

        @Nullable
        public Size b() {
            return this.f5204b;
        }

        @NonNull
        public String toString() {
            return "aspect ratio: " + this.f5203a + " resolution: " + this.f5204b;
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    public @interface TapToFocusStates {
    }

    @OptIn(markerClass = {ExperimentalVideo.class})
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    public @interface UseCases {
    }

    class a implements VideoCapture.g {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ OnVideoSavedCallback f5205a;

        a(OnVideoSavedCallback onVideoSavedCallback) {
            this.f5205a = onVideoSavedCallback;
        }

        public void a(int i10, @NonNull String str, @Nullable Throwable th2) {
            CameraController.this.f5189n.set(false);
            this.f5205a.a(i10, str, th2);
        }

        public void b(@NonNull VideoCapture.i iVar) {
            CameraController.this.f5189n.set(false);
            this.f5205a.b(f.a(iVar.a()));
        }
    }

    class b implements androidx.camera.core.impl.utils.futures.c<i0> {
        b() {
        }

        public void a(@NonNull Throwable th2) {
            if (th2 instanceof CameraControl.OperationCanceledException) {
                y1.a(CameraController.E, "Tap-to-focus is canceled by new action.");
                return;
            }
            y1.b(CameraController.E, "Tap to focus failed.", th2);
            CameraController.this.A.n(4);
        }

        /* renamed from: b */
        public void onSuccess(@Nullable i0 i0Var) {
            if (i0Var != null) {
                y1.a(CameraController.E, "Tap to focus onSuccess: " + i0Var.c());
                CameraController.this.A.n(Integer.valueOf(i0Var.c() ? 2 : 3));
            }
        }
    }

    @RequiresApi(30)
    private static class c {
        private c() {
        }

        @DoNotInline
        @NonNull
        static Context a(@NonNull Context context, @Nullable String str) {
            return context.createAttributionContext(str);
        }

        @DoNotInline
        @Nullable
        static String b(@NonNull Context context) {
            return context.getAttributionTag();
        }
    }

    CameraController(@NonNull Context context) {
        Context j10 = j(context);
        this.C = j10;
        this.f5178c = new i2.b().c();
        this.f5180e = new ImageCapture.h().c();
        this.f5186k = new ImageAnalysis.b().c();
        this.f5188m = new VideoCapture.d().c();
        this.D = androidx.camera.core.impl.utils.futures.f.o(g.o(j10), new b(this), androidx.camera.core.impl.utils.executor.a.e());
        this.f5196u = new v(j10);
        this.f5197v = new c(this);
    }

    private void A0() {
        if (D()) {
            this.f5192q.e(this.f5188m);
        }
        VideoCapture.d dVar = new VideoCapture.d();
        k0(dVar, this.f5190o);
        this.f5188m = dVar.c();
    }

    private boolean C() {
        return this.f5191p != null;
    }

    private boolean D() {
        return this.f5192q != null;
    }

    private boolean G(@Nullable OutputSize outputSize, @Nullable OutputSize outputSize2) {
        if (outputSize == outputSize2) {
            return true;
        }
        return outputSize != null && outputSize.equals(outputSize2);
    }

    private boolean I() {
        return (this.f5194s == null || this.f5193r == null || this.f5195t == null) ? false : true;
    }

    private boolean L(int i10) {
        return (i10 & this.f5177b) != 0;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Void N(g gVar) {
        this.f5192q = gVar;
        p0();
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O(int i10) {
        this.f5186k.g0(i10);
        this.f5180e.Q0(i10);
        this.f5188m.q0(i10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P(CameraSelector cameraSelector) {
        this.f5176a = cameraSelector;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q(int i10) {
        this.f5177b = i10;
    }

    private void T(@Nullable ImageAnalysis.a aVar, @Nullable ImageAnalysis.a aVar2) {
        Size size = null;
        Size a10 = aVar == null ? null : aVar.a();
        if (aVar2 != null) {
            size = aVar2.a();
        }
        if (!Objects.equals(a10, size)) {
            x0(this.f5186k.V(), this.f5186k.W());
            p0();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000a, code lost:
        r3 = androidx.camera.view.CameraController.c.b(r3);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static android.content.Context j(@androidx.annotation.NonNull android.content.Context r3) {
        /*
            android.content.Context r0 = r3.getApplicationContext()
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 30
            if (r1 < r2) goto L_0x0015
            java.lang.String r3 = androidx.camera.view.CameraController.c.b(r3)
            if (r3 == 0) goto L_0x0015
            android.content.Context r3 = androidx.camera.view.CameraController.c.a(r0, r3)
            return r3
        L_0x0015:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.view.CameraController.j(android.content.Context):android.content.Context");
    }

    private void k0(@NonNull ImageOutputConfig.a<?> aVar, @Nullable OutputSize outputSize) {
        if (outputSize != null) {
            if (outputSize.b() != null) {
                aVar.n(outputSize.b());
            } else if (outputSize.a() != -1) {
                aVar.o(outputSize.a());
            } else {
                y1.c(E, "Invalid target surface size. " + outputSize);
            }
        }
    }

    private float n0(float f10) {
        return f10 > 1.0f ? ((f10 - 1.0f) * 2.0f) + 1.0f : 1.0f - ((1.0f - f10) * 2.0f);
    }

    private void r0() {
        this.f5196u.a(androidx.camera.core.impl.utils.executor.a.e(), this.f5197v);
    }

    private void t0() {
        this.f5196u.c(this.f5197v);
    }

    @MainThread
    private void x0(int i10, int i11) {
        ImageAnalysis.a aVar;
        t.b();
        if (D()) {
            this.f5192q.e(this.f5186k);
        }
        ImageAnalysis.b F2 = new ImageAnalysis.b().z(i10).F(i11);
        k0(F2, this.f5187l);
        Executor executor = this.f5184i;
        if (executor != null) {
            F2.h(executor);
        }
        ImageAnalysis u10 = F2.c();
        this.f5186k = u10;
        Executor executor2 = this.f5183h;
        if (executor2 != null && (aVar = this.f5185j) != null) {
            u10.f0(executor2, aVar);
        }
    }

    private void y0(int i10) {
        if (D()) {
            this.f5192q.e(this.f5180e);
        }
        ImageCapture.h B2 = new ImageCapture.h().B(i10);
        k0(B2, this.f5181f);
        Executor executor = this.f5182g;
        if (executor != null) {
            B2.h(executor);
        }
        this.f5180e = B2.c();
    }

    private void z0() {
        if (D()) {
            this.f5192q.e(this.f5178c);
        }
        i2.b bVar = new i2.b();
        k0(bVar, this.f5179d);
        this.f5178c = bVar.c();
    }

    @MainThread
    @NonNull
    public LiveData<x3> A() {
        t.b();
        return this.f5200y;
    }

    @MainThread
    public boolean B(@NonNull CameraSelector cameraSelector) {
        t.b();
        r.l(cameraSelector);
        g gVar = this.f5192q;
        if (gVar != null) {
            try {
                return gVar.c(cameraSelector);
            } catch (CameraInfoUnavailableException e10) {
                y1.q(E, "Failed to check camera availability", e10);
                return false;
            }
        } else {
            throw new IllegalStateException("Camera not initialized. Please wait for the initialization future to finish. See #getInitializationFuture().");
        }
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void B0(@NonNull ImageCapture.o oVar) {
        if (this.f5176a.d() != null && !oVar.d().c()) {
            oVar.d().f(this.f5176a.d().intValue() == 0);
        }
    }

    /* access modifiers changed from: package-private */
    @MainThread
    @OptIn(markerClass = {TransformExperimental.class})
    public void C0(@Nullable d dVar) {
        Matrix a10;
        t.b();
        ImageAnalysis.a aVar = this.f5185j;
        if (aVar != null) {
            if (dVar == null) {
                a10 = null;
            } else if (aVar.b() == 1) {
                aVar = this.f5185j;
                a10 = dVar.a();
            } else {
                return;
            }
            aVar.c(a10);
        }
    }

    @MainThread
    public boolean E() {
        t.b();
        return L(2);
    }

    @MainThread
    public boolean F() {
        t.b();
        return L(1);
    }

    @MainThread
    public boolean H() {
        t.b();
        return this.f5198w;
    }

    @MainThread
    @ExperimentalVideo
    public boolean J() {
        t.b();
        return this.f5189n.get();
    }

    @MainThread
    public boolean K() {
        t.b();
        return this.f5199x;
    }

    @MainThread
    @ExperimentalVideo
    public boolean M() {
        t.b();
        return L(4);
    }

    /* access modifiers changed from: package-private */
    public void R(float f10) {
        if (!C()) {
            y1.p(E, H);
        } else if (!this.f5198w) {
            y1.a(E, "Pinch to zoom disabled.");
        } else {
            y1.a(E, "Pinch to zoom with scale: " + f10);
            x3 f11 = A().f();
            if (f11 != null) {
                m0(Math.min(Math.max(f11.d() * n0(f10), f11.c()), f11.a()));
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void S(d2 d2Var, float f10, float f11) {
        if (!C()) {
            y1.p(E, H);
        } else if (!this.f5199x) {
            y1.a(E, "Tap to focus disabled. ");
        } else {
            y1.a(E, "Tap to focus started: " + f10 + ", " + f11);
            this.A.n(1);
            c2 c10 = d2Var.c(f10, f11, K);
            androidx.camera.core.impl.utils.futures.f.b(this.f5191p.b().l(new FocusMeteringAction.a(c10, 1).b(d2Var.c(f10, f11, 0.25f), 2).c()), new b(), androidx.camera.core.impl.utils.executor.a.a());
        }
    }

    @MainThread
    public void U(@NonNull CameraSelector cameraSelector) {
        t.b();
        CameraSelector cameraSelector2 = this.f5176a;
        if (cameraSelector2 != cameraSelector) {
            this.f5176a = cameraSelector;
            g gVar = this.f5192q;
            if (gVar != null) {
                gVar.e(this.f5178c, this.f5180e, this.f5186k, this.f5188m);
                q0(new a(this, cameraSelector2));
            }
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void V(@NonNull List<CameraEffect> list) {
        if (!Objects.equals(this.B, list)) {
            g gVar = this.f5192q;
            if (gVar != null) {
                gVar.a();
            }
            this.B = list;
            p0();
        }
    }

    @MainThread
    @OptIn(markerClass = {ExperimentalVideo.class})
    public void W(int i10) {
        t.b();
        int i11 = this.f5177b;
        if (i10 != i11) {
            this.f5177b = i10;
            if (!M()) {
                u0();
            }
            q0(new d(this, i11));
        }
    }

    @MainThread
    public void X(@NonNull Executor executor, @NonNull ImageAnalysis.a aVar) {
        t.b();
        ImageAnalysis.a aVar2 = this.f5185j;
        if (aVar2 != aVar || this.f5183h != executor) {
            this.f5183h = executor;
            this.f5185j = aVar;
            this.f5186k.f0(executor, aVar);
            T(aVar2, aVar);
        }
    }

    @MainThread
    public void Y(@Nullable Executor executor) {
        t.b();
        if (this.f5184i != executor) {
            this.f5184i = executor;
            x0(this.f5186k.V(), this.f5186k.W());
            p0();
        }
    }

    @MainThread
    public void Z(int i10) {
        t.b();
        if (this.f5186k.V() != i10) {
            x0(i10, this.f5186k.W());
            p0();
        }
    }

    @MainThread
    public void a0(int i10) {
        t.b();
        if (this.f5186k.W() != i10) {
            x0(this.f5186k.V(), i10);
            p0();
        }
    }

    @MainThread
    public void b0(@Nullable OutputSize outputSize) {
        t.b();
        if (!G(this.f5187l, outputSize)) {
            this.f5187l = outputSize;
            x0(this.f5186k.V(), this.f5186k.W());
            p0();
        }
    }

    @MainThread
    public void c0(int i10) {
        t.b();
        this.f5180e.P0(i10);
    }

    @MainThread
    public void d0(@Nullable Executor executor) {
        t.b();
        if (this.f5182g != executor) {
            this.f5182g = executor;
            y0(this.f5180e.k0());
            p0();
        }
    }

    /* access modifiers changed from: package-private */
    @SuppressLint({"MissingPermission", "WrongConstant"})
    @MainThread
    public void e(@NonNull i2.d dVar, @NonNull ViewPort viewPort, @NonNull Display display) {
        t.b();
        if (this.f5194s != dVar) {
            this.f5194s = dVar;
            this.f5178c.c0(dVar);
        }
        this.f5193r = viewPort;
        this.f5195t = display;
        r0();
        p0();
    }

    @MainThread
    public void e0(int i10) {
        t.b();
        if (this.f5180e.k0() != i10) {
            y0(i10);
            p0();
        }
    }

    @MainThread
    public void f() {
        t.b();
        ImageAnalysis.a aVar = this.f5185j;
        this.f5183h = null;
        this.f5185j = null;
        this.f5186k.R();
        T(aVar, (ImageAnalysis.a) null);
    }

    @MainThread
    public void f0(@Nullable OutputSize outputSize) {
        t.b();
        if (!G(this.f5181f, outputSize)) {
            this.f5181f = outputSize;
            y0(t());
            p0();
        }
    }

    /* access modifiers changed from: package-private */
    @MainThread
    public void g() {
        t.b();
        g gVar = this.f5192q;
        if (gVar != null) {
            gVar.e(this.f5178c, this.f5180e, this.f5186k, this.f5188m);
        }
        this.f5178c.c0((i2.d) null);
        this.f5191p = null;
        this.f5194s = null;
        this.f5193r = null;
        this.f5195t = null;
        t0();
    }

    @MainThread
    @NonNull
    public e3.a<Void> g0(@FloatRange(from = 0.0d, to = 1.0d) float f10) {
        t.b();
        if (C()) {
            return this.f5191p.b().d(f10);
        }
        y1.p(E, H);
        return androidx.camera.core.impl.utils.futures.f.h(null);
    }

    /* access modifiers changed from: protected */
    @OptIn(markerClass = {ExperimentalVideo.class})
    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public l3 h() {
        String str;
        if (!D()) {
            str = F;
        } else if (!I()) {
            str = G;
        } else {
            l3.a b10 = new l3.a().b(this.f5178c);
            if (F()) {
                b10.b(this.f5180e);
            } else {
                this.f5192q.e(this.f5180e);
            }
            if (E()) {
                b10.b(this.f5186k);
            } else {
                this.f5192q.e(this.f5186k);
            }
            if (M()) {
                b10.b(this.f5188m);
            } else {
                this.f5192q.e(this.f5188m);
            }
            b10.d(this.f5193r);
            for (CameraEffect a10 : this.B) {
                b10.a(a10);
            }
            return b10.c();
        }
        y1.a(E, str);
        return null;
    }

    @MainThread
    public void h0(boolean z10) {
        t.b();
        this.f5198w = z10;
    }

    @MainThread
    @NonNull
    public e3.a<Void> i(boolean z10) {
        t.b();
        if (C()) {
            return this.f5191p.b().j(z10);
        }
        y1.p(E, H);
        return androidx.camera.core.impl.utils.futures.f.h(null);
    }

    @MainThread
    public void i0(@Nullable OutputSize outputSize) {
        t.b();
        if (!G(this.f5179d, outputSize)) {
            this.f5179d = outputSize;
            z0();
            p0();
        }
    }

    @MainThread
    public void j0(boolean z10) {
        t.b();
        this.f5199x = z10;
    }

    @MainThread
    @Nullable
    public CameraControl k() {
        t.b();
        m mVar = this.f5191p;
        if (mVar == null) {
            return null;
        }
        return mVar.b();
    }

    @MainThread
    @Nullable
    public CameraInfo l() {
        t.b();
        m mVar = this.f5191p;
        if (mVar == null) {
            return null;
        }
        return mVar.d();
    }

    @MainThread
    @ExperimentalVideo
    public void l0(@Nullable OutputSize outputSize) {
        t.b();
        if (!G(this.f5190o, outputSize)) {
            this.f5190o = outputSize;
            A0();
            p0();
        }
    }

    @MainThread
    @NonNull
    public CameraSelector m() {
        t.b();
        return this.f5176a;
    }

    @MainThread
    @NonNull
    public e3.a<Void> m0(float f10) {
        t.b();
        if (C()) {
            return this.f5191p.b().g(f10);
        }
        y1.p(E, H);
        return androidx.camera.core.impl.utils.futures.f.h(null);
    }

    @MainThread
    @Nullable
    public Executor n() {
        t.b();
        return this.f5184i;
    }

    @MainThread
    public int o() {
        t.b();
        return this.f5186k.V();
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public abstract m o0();

    @MainThread
    public int p() {
        t.b();
        return this.f5186k.W();
    }

    /* access modifiers changed from: package-private */
    public void p0() {
        q0((Runnable) null);
    }

    @MainThread
    @Nullable
    public OutputSize q() {
        t.b();
        return this.f5187l;
    }

    /* access modifiers changed from: package-private */
    public void q0(@Nullable Runnable runnable) {
        try {
            this.f5191p = o0();
            if (!C()) {
                y1.a(E, H);
                return;
            }
            this.f5200y.t(this.f5191p.d().u());
            this.f5201z.t(this.f5191p.d().m());
        } catch (IllegalArgumentException e10) {
            if (runnable != null) {
                runnable.run();
            }
            throw new IllegalStateException("The selected camera does not support the enabled use cases. Please disable use case and/or select a different camera. e.g. #setVideoCaptureEnabled(false)", e10);
        }
    }

    @MainThread
    public int r() {
        t.b();
        return this.f5180e.n0();
    }

    @MainThread
    @Nullable
    public Executor s() {
        t.b();
        return this.f5182g;
    }

    @SuppressLint({"MissingPermission"})
    @MainThread
    @ExperimentalVideo
    public void s0(@NonNull e eVar, @NonNull Executor executor, @NonNull OnVideoSavedCallback onVideoSavedCallback) {
        t.b();
        r.o(D(), F);
        r.o(M(), J);
        this.f5188m.f0(eVar.m(), executor, new a(onVideoSavedCallback));
        this.f5189n.set(true);
    }

    @MainThread
    public int t() {
        t.b();
        return this.f5180e.k0();
    }

    @MainThread
    @Nullable
    public OutputSize u() {
        t.b();
        return this.f5181f;
    }

    @MainThread
    @ExperimentalVideo
    public void u0() {
        t.b();
        if (this.f5189n.get()) {
            this.f5188m.k0();
        }
    }

    @NonNull
    public e3.a<Void> v() {
        return this.D;
    }

    @MainThread
    public void v0(@NonNull ImageCapture.o oVar, @NonNull Executor executor, @NonNull ImageCapture.n nVar) {
        t.b();
        r.o(D(), F);
        r.o(F(), I);
        B0(oVar);
        this.f5180e.H0(oVar, executor, nVar);
    }

    @MainThread
    @Nullable
    public OutputSize w() {
        t.b();
        return this.f5179d;
    }

    @MainThread
    public void w0(@NonNull Executor executor, @NonNull ImageCapture.m mVar) {
        t.b();
        r.o(D(), F);
        r.o(F(), I);
        this.f5180e.G0(executor, mVar);
    }

    @MainThread
    @NonNull
    public LiveData<Integer> x() {
        t.b();
        return this.A;
    }

    @MainThread
    @NonNull
    public LiveData<Integer> y() {
        t.b();
        return this.f5201z;
    }

    @MainThread
    @ExperimentalVideo
    @Nullable
    public OutputSize z() {
        t.b();
        return this.f5190o;
    }
}
