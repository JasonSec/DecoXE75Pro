package androidx.camera.core;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.location.Location;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.util.Log;
import android.util.Pair;
import android.util.Rational;
import android.util.Size;
import androidx.annotation.GuardedBy;
import androidx.annotation.IntRange;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.OptIn;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.UiThread;
import androidx.annotation.VisibleForTesting;
import androidx.camera.core.ImageSaver;
import androidx.camera.core.UseCase;
import androidx.camera.core.imagecapture.n0;
import androidx.camera.core.imagecapture.q;
import androidx.camera.core.imagecapture.r0;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.ImageOutputConfig;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.UseCaseConfigFactory;
import androidx.camera.core.impl.a1;
import androidx.camera.core.impl.d1;
import androidx.camera.core.impl.d2;
import androidx.camera.core.impl.f1;
import androidx.camera.core.impl.i0;
import androidx.camera.core.impl.j0;
import androidx.camera.core.impl.k0;
import androidx.camera.core.impl.l0;
import androidx.camera.core.impl.m0;
import androidx.camera.core.impl.o2;
import androidx.camera.core.impl.q1;
import androidx.camera.core.impl.r1;
import androidx.camera.core.impl.utils.t;
import androidx.camera.core.impl.utils.u;
import androidx.camera.core.impl.w1;
import androidx.camera.core.internal.g;
import androidx.camera.core.internal.utils.ImageUtil;
import androidx.camera.core.j0;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.util.r;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

@RequiresApi(21)
public final class ImageCapture extends UseCase {
    public static final int L = 0;
    public static final int M = 1;
    public static final int N = 2;
    public static final int O = 3;
    public static final int P = 4;
    public static final int Q = 0;
    public static final int R = 1;
    @ExperimentalZeroShutterLag
    public static final int S = 2;
    private static final int T = -1;
    public static final int U = 0;
    public static final int V = 1;
    public static final int W = 2;
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static final int X = 0;
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static final int Y = 1;
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static final i Z = new i();

    /* renamed from: a0  reason: collision with root package name */
    private static final String f3671a0 = "ImageCapture";

    /* renamed from: b0  reason: collision with root package name */
    private static final int f3672b0 = 2;

    /* renamed from: c0  reason: collision with root package name */
    private static final byte f3673c0 = 100;

    /* renamed from: d0  reason: collision with root package name */
    private static final byte f3674d0 = 95;

    /* renamed from: e0  reason: collision with root package name */
    private static final int f3675e0 = 1;

    /* renamed from: f0  reason: collision with root package name */
    private static final int f3676f0 = 2;

    /* renamed from: g0  reason: collision with root package name */
    static final androidx.camera.core.internal.compat.workaround.a f3677g0 = new androidx.camera.core.internal.compat.workaround.a();
    SessionConfig.b A;
    x2 B;
    m2 C;
    private e3.a<Void> D = androidx.camera.core.impl.utils.futures.f.h(null);
    private androidx.camera.core.impl.o E;
    private DeferrableSurface F;
    private k G;
    final Executor H;
    private q I;
    private n0 J;
    private final androidx.camera.core.imagecapture.p K = new g();

    /* renamed from: m  reason: collision with root package name */
    boolean f3678m = false;

    /* renamed from: n  reason: collision with root package name */
    private final f1.a f3679n = new u0();
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    final Executor f3680o;

    /* renamed from: p  reason: collision with root package name */
    private final int f3681p;
    @GuardedBy("mLockedFlashMode")

    /* renamed from: q  reason: collision with root package name */
    private final AtomicReference<Integer> f3682q = new AtomicReference<>((Object) null);

    /* renamed from: r  reason: collision with root package name */
    private final int f3683r;
    @GuardedBy("mLockedFlashMode")

    /* renamed from: s  reason: collision with root package name */
    private int f3684s = -1;

    /* renamed from: t  reason: collision with root package name */
    private Rational f3685t = null;

    /* renamed from: u  reason: collision with root package name */
    private ExecutorService f3686u;

    /* renamed from: v  reason: collision with root package name */
    private j0 f3687v;

    /* renamed from: w  reason: collision with root package name */
    private i0 f3688w;

    /* renamed from: x  reason: collision with root package name */
    private int f3689x;

    /* renamed from: y  reason: collision with root package name */
    private k0 f3690y;

    /* renamed from: z  reason: collision with root package name */
    private boolean f3691z = false;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface CaptureMode {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface FlashMode {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface FlashType {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface ImageCaptureError {
    }

    class a extends androidx.camera.core.impl.o {
        a() {
        }
    }

    class b extends androidx.camera.core.impl.o {
        b() {
        }
    }

    class c implements ImageSaver.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ n f3694a;

        c(n nVar) {
            this.f3694a = nVar;
        }

        public void a(@NonNull p pVar) {
            this.f3694a.a(pVar);
        }

        public void b(@NonNull ImageSaver.SaveError saveError, @NonNull String str, @Nullable Throwable th2) {
            this.f3694a.b(new ImageCaptureException(saveError == ImageSaver.SaveError.FILE_IO_FAILED ? 1 : 0, str, th2));
        }
    }

    class d extends m {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ o f3696a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f3697b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Executor f3698c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ ImageSaver.b f3699d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ n f3700e;

        d(o oVar, int i10, Executor executor, ImageSaver.b bVar, n nVar) {
            this.f3696a = oVar;
            this.f3697b = i10;
            this.f3698c = executor;
            this.f3699d = bVar;
            this.f3700e = nVar;
        }

        public void a(@NonNull q1 q1Var) {
            ImageCapture.this.f3680o.execute(new ImageSaver(q1Var, this.f3696a, q1Var.e3().c(), this.f3697b, this.f3698c, ImageCapture.this.H, this.f3699d));
        }

        public void b(@NonNull ImageCaptureException imageCaptureException) {
            this.f3700e.b(imageCaptureException);
        }
    }

    class e implements androidx.camera.core.impl.utils.futures.c<Void> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ CallbackToFutureAdapter.a f3702a;

        e(CallbackToFutureAdapter.a aVar) {
            this.f3702a = aVar;
        }

        public void a(@NonNull Throwable th2) {
            ImageCapture.this.X0();
            this.f3702a.f(th2);
        }

        /* renamed from: b */
        public void onSuccess(Void voidR) {
            ImageCapture.this.X0();
        }
    }

    class f implements ThreadFactory {

        /* renamed from: a  reason: collision with root package name */
        private final AtomicInteger f3704a = new AtomicInteger(0);

        f() {
        }

        public Thread newThread(@NonNull Runnable runnable) {
            return new Thread(runnable, "CameraX-image_capture_" + this.f3704a.getAndIncrement());
        }
    }

    class g implements androidx.camera.core.imagecapture.p {
        g() {
        }

        @MainThread
        @NonNull
        public e3.a<Void> a(@NonNull List<j0> list) {
            return ImageCapture.this.R0(list);
        }

        @MainThread
        public void b() {
            ImageCapture.this.L0();
        }

        @MainThread
        public void c() {
            ImageCapture.this.X0();
        }
    }

    public static final class h implements o2.a<ImageCapture, a1, h>, ImageOutputConfig.a<h>, g.a<h> {

        /* renamed from: a  reason: collision with root package name */
        private final r1 f3707a;

        public h() {
            this(r1.k0());
        }

        private h(r1 r1Var) {
            this.f3707a = r1Var;
            Class cls = (Class) r1Var.i(androidx.camera.core.internal.h.B, null);
            Class<ImageCapture> cls2 = ImageCapture.class;
            if (cls == null || cls.equals(cls2)) {
                m(cls2);
                return;
            }
            throw new IllegalArgumentException("Invalid target class configuration for " + this + kl.a.f87086c + cls);
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public static h v(@NonNull Config config) {
            return new h(r1.l0(config));
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        static h w(@NonNull a1 a1Var) {
            return new h(r1.l0(a1Var));
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public h A(@NonNull i0 i0Var) {
            e().t(a1.H, i0Var);
            return this;
        }

        @NonNull
        public h B(int i10) {
            e().t(a1.F, Integer.valueOf(i10));
            return this;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        /* renamed from: C */
        public h f(@NonNull j0.b bVar) {
            e().t(o2.f4324u, bVar);
            return this;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public h D(@NonNull k0 k0Var) {
            e().t(a1.I, k0Var);
            return this;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        /* renamed from: E */
        public h s(@NonNull j0 j0Var) {
            e().t(o2.f4322s, j0Var);
            return this;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        /* renamed from: F */
        public h j(@NonNull Size size) {
            e().t(ImageOutputConfig.f4155o, size);
            return this;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        /* renamed from: G */
        public h k(@NonNull SessionConfig sessionConfig) {
            e().t(o2.f4321r, sessionConfig);
            return this;
        }

        @NonNull
        public h H(int i10) {
            e().t(a1.G, Integer.valueOf(i10));
            return this;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public h I(int i10) {
            e().t(a1.N, Integer.valueOf(i10));
            return this;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public h J(@NonNull s1 s1Var) {
            e().t(a1.L, s1Var);
            return this;
        }

        @NonNull
        /* renamed from: K */
        public h h(@NonNull Executor executor) {
            e().t(androidx.camera.core.internal.g.f4577z, executor);
            return this;
        }

        @NonNull
        public h L(@IntRange(from = 1, to = 100) int i10) {
            r.g(i10, 1, 100, "jpegQuality");
            e().t(a1.O, Integer.valueOf(i10));
            return this;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public h M(int i10) {
            e().t(a1.K, Integer.valueOf(i10));
            return this;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        /* renamed from: N */
        public h l(@NonNull Size size) {
            e().t(ImageOutputConfig.f4156p, size);
            return this;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        /* renamed from: O */
        public h q(@NonNull SessionConfig.d dVar) {
            e().t(o2.f4323t, dVar);
            return this;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public h P(boolean z10) {
            e().t(a1.M, Boolean.valueOf(z10));
            return this;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        /* renamed from: Q */
        public h r(@NonNull List<Pair<Integer, Size[]>> list) {
            e().t(ImageOutputConfig.f4157q, list);
            return this;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        /* renamed from: R */
        public h t(int i10) {
            e().t(o2.f4325v, Integer.valueOf(i10));
            return this;
        }

        @NonNull
        /* renamed from: S */
        public h o(int i10) {
            e().t(ImageOutputConfig.f4151k, Integer.valueOf(i10));
            return this;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        /* renamed from: T */
        public h m(@NonNull Class<ImageCapture> cls) {
            e().t(androidx.camera.core.internal.h.B, cls);
            if (e().i(androidx.camera.core.internal.h.A, null) == null) {
                i(cls.getCanonicalName() + "-" + UUID.randomUUID());
            }
            return this;
        }

        @NonNull
        /* renamed from: U */
        public h i(@NonNull String str) {
            e().t(androidx.camera.core.internal.h.A, str);
            return this;
        }

        @NonNull
        /* renamed from: V */
        public h n(@NonNull Size size) {
            e().t(ImageOutputConfig.f4154n, size);
            return this;
        }

        @NonNull
        /* renamed from: W */
        public h g(int i10) {
            e().t(ImageOutputConfig.f4152l, Integer.valueOf(i10));
            return this;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        /* renamed from: X */
        public h d(@NonNull UseCase.b bVar) {
            e().t(androidx.camera.core.internal.j.D, bVar);
            return this;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        /* renamed from: Y */
        public h a(boolean z10) {
            e().t(o2.f4328y, Boolean.valueOf(z10));
            return this;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public q1 e() {
            return this.f3707a;
        }

        @NonNull
        /* renamed from: u */
        public ImageCapture c() {
            Integer num;
            int i10;
            Config.a<Integer> aVar;
            q1 q1Var;
            if (e().i(ImageOutputConfig.f4151k, null) == null || e().i(ImageOutputConfig.f4154n, null) == null) {
                Integer num2 = (Integer) e().i(a1.J, null);
                boolean z10 = false;
                if (num2 != null) {
                    r.b(e().i(a1.I, null) == null, "Cannot set buffer format with CaptureProcessor defined.");
                    e().t(d1.f4204h, num2);
                } else {
                    if (e().i(a1.I, null) != null) {
                        q1Var = e();
                        aVar = d1.f4204h;
                        i10 = 35;
                    } else {
                        q1Var = e();
                        aVar = d1.f4204h;
                        i10 = 256;
                    }
                    q1Var.t(aVar, Integer.valueOf(i10));
                }
                ImageCapture imageCapture = new ImageCapture(p());
                Size size = (Size) e().i(ImageOutputConfig.f4154n, null);
                if (size != null) {
                    imageCapture.O0(new Rational(size.getWidth(), size.getHeight()));
                }
                Integer num3 = (Integer) e().i(a1.K, 2);
                r.m(num3, "Maximum outstanding image count must be at least 1");
                if (num3.intValue() >= 1) {
                    z10 = true;
                }
                r.b(z10, "Maximum outstanding image count must be at least 1");
                r.m((Executor) e().i(androidx.camera.core.internal.g.f4577z, androidx.camera.core.impl.utils.executor.a.c()), "The IO executor can't be null");
                q1 e10 = e();
                Config.a<Integer> aVar2 = a1.G;
                if (!e10.d(aVar2) || ((num = (Integer) e().c(aVar2)) != null && (num.intValue() == 0 || num.intValue() == 1 || num.intValue() == 2))) {
                    return imageCapture;
                }
                throw new IllegalArgumentException("The flash mode is not allowed to set: " + num);
            }
            throw new IllegalArgumentException("Cannot use both setTargetResolution and setTargetAspectRatio on the same config.");
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        /* renamed from: x */
        public a1 p() {
            return new a1(w1.i0(this.f3707a));
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public h y(int i10) {
            e().t(a1.J, Integer.valueOf(i10));
            return this;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        /* renamed from: z */
        public h b(@NonNull CameraSelector cameraSelector) {
            e().t(o2.f4326w, cameraSelector);
            return this;
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static final class i implements m0<a1> {

        /* renamed from: a  reason: collision with root package name */
        private static final int f3708a = 4;

        /* renamed from: b  reason: collision with root package name */
        private static final int f3709b = 0;

        /* renamed from: c  reason: collision with root package name */
        private static final a1 f3710c = new h().t(4).o(0).p();

        @NonNull
        /* renamed from: a */
        public a1 b() {
            return f3710c;
        }
    }

    @VisibleForTesting
    static class j {

        /* renamed from: a  reason: collision with root package name */
        final int f3711a;
        @IntRange(from = 1, to = 100)

        /* renamed from: b  reason: collision with root package name */
        final int f3712b;

        /* renamed from: c  reason: collision with root package name */
        private final Rational f3713c;
        @NonNull

        /* renamed from: d  reason: collision with root package name */
        private final Executor f3714d;
        @NonNull

        /* renamed from: e  reason: collision with root package name */
        private final m f3715e;

        /* renamed from: f  reason: collision with root package name */
        AtomicBoolean f3716f = new AtomicBoolean(false);

        /* renamed from: g  reason: collision with root package name */
        private final Rect f3717g;
        @NonNull

        /* renamed from: h  reason: collision with root package name */
        private final Matrix f3718h;

        j(int i10, @IntRange(from = 1, to = 100) int i11, Rational rational, @Nullable Rect rect, @NonNull Matrix matrix, @NonNull Executor executor, @NonNull m mVar) {
            boolean z10 = false;
            this.f3711a = i10;
            this.f3712b = i11;
            if (rational != null) {
                r.b(!rational.isZero(), "Target ratio cannot be zero");
                r.b(rational.floatValue() > 0.0f ? true : z10, "Target ratio must be positive");
            }
            this.f3713c = rational;
            this.f3717g = rect;
            this.f3718h = matrix;
            this.f3714d = executor;
            this.f3715e = mVar;
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void d(q1 q1Var) {
            this.f3715e.a(q1Var);
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void e(int i10, String str, Throwable th2) {
            this.f3715e.b(new ImageCaptureException(i10, str, th2));
        }

        /* access modifiers changed from: package-private */
        public void c(q1 q1Var) {
            int i10;
            Size size;
            if (!this.f3716f.compareAndSet(false, true)) {
                q1Var.close();
                return;
            }
            if (ImageCapture.f3677g0.b(q1Var)) {
                try {
                    ByteBuffer f10 = q1Var.U1()[0].f();
                    f10.rewind();
                    byte[] bArr = new byte[f10.capacity()];
                    f10.get(bArr);
                    androidx.camera.core.impl.utils.m l10 = androidx.camera.core.impl.utils.m.l(new ByteArrayInputStream(bArr));
                    f10.rewind();
                    size = new Size(l10.x(), l10.r());
                    i10 = l10.v();
                } catch (IOException e10) {
                    f(1, "Unable to parse JPEG exif", e10);
                    q1Var.close();
                    return;
                }
            } else {
                size = new Size(q1Var.getWidth(), q1Var.getHeight());
                i10 = this.f3711a;
            }
            y2 y2Var = new y2(q1Var, size, x1.f(q1Var.e3().b(), q1Var.e3().d(), i10, this.f3718h));
            y2Var.V0(ImageCapture.f0(this.f3717g, this.f3713c, this.f3711a, size, i10));
            try {
                this.f3714d.execute(new k1(this, y2Var));
            } catch (RejectedExecutionException unused) {
                y1.c(ImageCapture.f3671a0, "Unable to post to the supplied executor.");
                q1Var.close();
            }
        }

        /* access modifiers changed from: package-private */
        public void f(int i10, String str, Throwable th2) {
            if (this.f3716f.compareAndSet(false, true)) {
                try {
                    this.f3714d.execute(new j1(this, i10, str, th2));
                } catch (RejectedExecutionException unused) {
                    y1.c(ImageCapture.f3671a0, "Unable to post to the supplied executor.");
                }
            }
        }
    }

    @VisibleForTesting
    static class k implements j0.a {
        @GuardedBy("mLock")

        /* renamed from: a  reason: collision with root package name */
        private final Deque<j> f3719a;
        @GuardedBy("mLock")

        /* renamed from: b  reason: collision with root package name */
        j f3720b;
        @GuardedBy("mLock")

        /* renamed from: c  reason: collision with root package name */
        e3.a<q1> f3721c;
        @GuardedBy("mLock")

        /* renamed from: d  reason: collision with root package name */
        int f3722d;
        @GuardedBy("mLock")

        /* renamed from: e  reason: collision with root package name */
        private final b f3723e;

        /* renamed from: f  reason: collision with root package name */
        private final int f3724f;
        @Nullable

        /* renamed from: g  reason: collision with root package name */
        private final c f3725g;

        /* renamed from: h  reason: collision with root package name */
        final Object f3726h;

        class a implements androidx.camera.core.impl.utils.futures.c<q1> {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ j f3727a;

            a(j jVar) {
                this.f3727a = jVar;
            }

            public void a(@NonNull Throwable th2) {
                synchronized (k.this.f3726h) {
                    if (!(th2 instanceof CancellationException)) {
                        this.f3727a.f(ImageCapture.m0(th2), th2 != null ? th2.getMessage() : "Unknown error", th2);
                    }
                    k kVar = k.this;
                    kVar.f3720b = null;
                    kVar.f3721c = null;
                    kVar.c();
                }
            }

            /* renamed from: b */
            public void onSuccess(@Nullable q1 q1Var) {
                synchronized (k.this.f3726h) {
                    r.l(q1Var);
                    a3 a3Var = new a3(q1Var);
                    a3Var.a(k.this);
                    k.this.f3722d++;
                    this.f3727a.c(a3Var);
                    k kVar = k.this;
                    kVar.f3720b = null;
                    kVar.f3721c = null;
                    kVar.c();
                }
            }
        }

        interface b {
            @NonNull
            e3.a<q1> a(@NonNull j jVar);
        }

        interface c {
            void a(@NonNull j jVar);
        }

        k(int i10, @NonNull b bVar) {
            this(i10, bVar, (c) null);
        }

        k(int i10, @NonNull b bVar, @Nullable c cVar) {
            this.f3719a = new ArrayDeque();
            this.f3720b = null;
            this.f3721c = null;
            this.f3722d = 0;
            this.f3726h = new Object();
            this.f3724f = i10;
            this.f3723e = bVar;
            this.f3725g = cVar;
        }

        public void a(@NonNull q1 q1Var) {
            synchronized (this.f3726h) {
                this.f3722d--;
                androidx.camera.core.impl.utils.executor.a.e().execute(new l1(this));
            }
        }

        public void b(@NonNull Throwable th2) {
            j jVar;
            e3.a<q1> aVar;
            ArrayList<j> arrayList;
            synchronized (this.f3726h) {
                jVar = this.f3720b;
                this.f3720b = null;
                aVar = this.f3721c;
                this.f3721c = null;
                arrayList = new ArrayList<>(this.f3719a);
                this.f3719a.clear();
            }
            if (!(jVar == null || aVar == null)) {
                jVar.f(ImageCapture.m0(th2), th2.getMessage(), th2);
                aVar.cancel(true);
            }
            for (j f10 : arrayList) {
                f10.f(ImageCapture.m0(th2), th2.getMessage(), th2);
            }
        }

        /* access modifiers changed from: package-private */
        public void c() {
            synchronized (this.f3726h) {
                if (this.f3720b == null) {
                    if (this.f3722d >= this.f3724f) {
                        y1.p(ImageCapture.f3671a0, "Too many acquire images. Close image to be able to process next.");
                        return;
                    }
                    j poll = this.f3719a.poll();
                    if (poll != null) {
                        this.f3720b = poll;
                        c cVar = this.f3725g;
                        if (cVar != null) {
                            cVar.a(poll);
                        }
                        e3.a<q1> a10 = this.f3723e.a(poll);
                        this.f3721c = a10;
                        androidx.camera.core.impl.utils.futures.f.b(a10, new a(poll), androidx.camera.core.impl.utils.executor.a.e());
                    }
                }
            }
        }

        @NonNull
        public List<j> d() {
            ArrayList arrayList;
            e3.a<q1> aVar;
            synchronized (this.f3726h) {
                arrayList = new ArrayList(this.f3719a);
                this.f3719a.clear();
                j jVar = this.f3720b;
                this.f3720b = null;
                if (!(jVar == null || (aVar = this.f3721c) == null || !aVar.cancel(true))) {
                    arrayList.add(0, jVar);
                }
            }
            return arrayList;
        }

        public void e(@NonNull j jVar) {
            synchronized (this.f3726h) {
                this.f3719a.offer(jVar);
                Locale locale = Locale.US;
                Object[] objArr = new Object[2];
                objArr[0] = Integer.valueOf(this.f3720b != null ? 1 : 0);
                objArr[1] = Integer.valueOf(this.f3719a.size());
                y1.a(ImageCapture.f3671a0, String.format(locale, "Send image capture request [current, pending] = [%d, %d]", objArr));
                c();
            }
        }
    }

    public static final class l {

        /* renamed from: a  reason: collision with root package name */
        private boolean f3729a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f3730b = false;

        /* renamed from: c  reason: collision with root package name */
        private boolean f3731c;
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        private Location f3732d;

        @Nullable
        public Location a() {
            return this.f3732d;
        }

        public boolean b() {
            return this.f3729a;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public boolean c() {
            return this.f3730b;
        }

        public boolean d() {
            return this.f3731c;
        }

        public void e(@Nullable Location location) {
            this.f3732d = location;
        }

        public void f(boolean z10) {
            this.f3729a = z10;
            this.f3730b = true;
        }

        public void g(boolean z10) {
            this.f3731c = z10;
        }
    }

    public static abstract class m {
        public void a(@NonNull q1 q1Var) {
        }

        public void b(@NonNull ImageCaptureException imageCaptureException) {
        }
    }

    public interface n {
        void a(@NonNull p pVar);

        void b(@NonNull ImageCaptureException imageCaptureException);
    }

    public static final class o {
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        private final File f3733a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private final ContentResolver f3734b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        private final Uri f3735c;
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        private final ContentValues f3736d;
        @Nullable

        /* renamed from: e  reason: collision with root package name */
        private final OutputStream f3737e;
        @NonNull

        /* renamed from: f  reason: collision with root package name */
        private final l f3738f;

        public static final class a {
            @Nullable

            /* renamed from: a  reason: collision with root package name */
            private File f3739a;
            @Nullable

            /* renamed from: b  reason: collision with root package name */
            private ContentResolver f3740b;
            @Nullable

            /* renamed from: c  reason: collision with root package name */
            private Uri f3741c;
            @Nullable

            /* renamed from: d  reason: collision with root package name */
            private ContentValues f3742d;
            @Nullable

            /* renamed from: e  reason: collision with root package name */
            private OutputStream f3743e;
            @Nullable

            /* renamed from: f  reason: collision with root package name */
            private l f3744f;

            public a(@NonNull ContentResolver contentResolver, @NonNull Uri uri, @NonNull ContentValues contentValues) {
                this.f3740b = contentResolver;
                this.f3741c = uri;
                this.f3742d = contentValues;
            }

            public a(@NonNull File file) {
                this.f3739a = file;
            }

            public a(@NonNull OutputStream outputStream) {
                this.f3743e = outputStream;
            }

            @NonNull
            public o a() {
                return new o(this.f3739a, this.f3740b, this.f3741c, this.f3742d, this.f3743e, this.f3744f);
            }

            @NonNull
            public a b(@NonNull l lVar) {
                this.f3744f = lVar;
                return this;
            }
        }

        o(@Nullable File file, @Nullable ContentResolver contentResolver, @Nullable Uri uri, @Nullable ContentValues contentValues, @Nullable OutputStream outputStream, @Nullable l lVar) {
            this.f3733a = file;
            this.f3734b = contentResolver;
            this.f3735c = uri;
            this.f3736d = contentValues;
            this.f3737e = outputStream;
            this.f3738f = lVar == null ? new l() : lVar;
        }

        @Nullable
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public ContentResolver a() {
            return this.f3734b;
        }

        @Nullable
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public ContentValues b() {
            return this.f3736d;
        }

        @Nullable
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public File c() {
            return this.f3733a;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public l d() {
            return this.f3738f;
        }

        @Nullable
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public OutputStream e() {
            return this.f3737e;
        }

        @Nullable
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public Uri f() {
            return this.f3735c;
        }
    }

    public static class p {
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        private final Uri f3745a;

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public p(@Nullable Uri uri) {
            this.f3745a = uri;
        }

        @Nullable
        public Uri a() {
            return this.f3745a;
        }
    }

    ImageCapture(@NonNull a1 a1Var) {
        super(a1Var);
        a1 a1Var2 = (a1) g();
        this.f3681p = a1Var2.d(a1.F) ? a1Var2.k0() : 1;
        this.f3683r = a1Var2.q0(0);
        Executor executor = (Executor) r.l(a1Var2.N(androidx.camera.core.impl.utils.executor.a.c()));
        this.f3680o = executor;
        this.H = androidx.camera.core.impl.utils.executor.a.h(executor);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A0(String str, SessionConfig sessionConfig, SessionConfig.SessionError sessionError) {
        if (s(str)) {
            this.J.j();
            M(this.A.o());
            w();
            this.J.k();
            return;
        }
        e0();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void B0(j jVar, String str, Throwable th2) {
        y1.c(f3671a0, "Processing image failed! " + str);
        jVar.f(2, str, th2);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void C0(f1 f1Var) {
        q1 b10;
        try {
            b10 = f1Var.b();
            Log.d(f3671a0, "Discarding ImageProxy which was inadvertently acquired: " + b10);
            if (b10 != null) {
                b10.close();
                return;
            }
            return;
        } catch (IllegalStateException e10) {
            Log.e(f3671a0, "Failed to acquire latest image.", e10);
            return;
        } catch (Throwable th2) {
            th.addSuppressed(th2);
        }
        throw th;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D0(m mVar) {
        mVar.b(new ImageCaptureException(4, "Not bound to a valid Camera [" + this + "]", (Throwable) null));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Void F0(List list) {
        return null;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void I0(CallbackToFutureAdapter.a aVar, f1 f1Var) {
        try {
            q1 b10 = f1Var.b();
            if (b10 == null) {
                aVar.f(new IllegalStateException("Unable to acquire image"));
            } else if (!aVar.c(b10)) {
                b10.close();
            }
        } catch (IllegalStateException e10) {
            aVar.f(e10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object K0(j jVar, CallbackToFutureAdapter.a aVar) throws Exception {
        this.B.g(new v0(aVar), androidx.camera.core.impl.utils.executor.a.e());
        L0();
        e3.a<Void> x02 = x0(jVar);
        androidx.camera.core.impl.utils.futures.f.b(x02, new e(aVar), this.f3686u);
        aVar.a(new w0(x02), androidx.camera.core.impl.utils.executor.a.a());
        return "takePictureInternal";
    }

    @UiThread
    private void M0(@NonNull Executor executor, @NonNull m mVar, boolean z10) {
        CameraInternal d10 = d();
        if (d10 == null) {
            executor.execute(new x0(this, mVar));
            return;
        }
        k kVar = this.G;
        if (kVar == null) {
            executor.execute(new y0(mVar));
        } else {
            kVar.e(new j(k(d10), p0(d10, z10), this.f3685t, r(), n(), executor, mVar));
        }
    }

    private void N0(@NonNull Executor executor, @Nullable m mVar, @Nullable n nVar) {
        ImageCaptureException imageCaptureException = new ImageCaptureException(4, "Not bound to a valid Camera [" + this + "]", (Throwable) null);
        if (mVar != null) {
            mVar.b(imageCaptureException);
        } else if (nVar != null) {
            nVar.b(imageCaptureException);
        } else {
            throw new IllegalArgumentException("Must have either in-memory or on-disk callback.");
        }
    }

    /* access modifiers changed from: private */
    @NonNull
    public e3.a<q1> U0(@NonNull j jVar) {
        return CallbackToFutureAdapter.a(new e1(this, jVar));
    }

    @MainThread
    private void V0(@NonNull Executor executor, @Nullable m mVar, @Nullable n nVar, @Nullable o oVar) {
        t.b();
        Log.d(f3671a0, "takePictureWithNode");
        CameraInternal d10 = d();
        if (d10 == null) {
            N0(executor, mVar, nVar);
            return;
        }
        this.J.i(r0.q(executor, mVar, nVar, oVar, r0(), n(), k(d10), q0(), k0(), this.A.r()));
    }

    private void W0() {
        synchronized (this.f3682q) {
            if (this.f3682q.get() == null) {
                e().i(n0());
            }
        }
    }

    @UiThread
    private void c0() {
        if (this.G != null) {
            this.G.b(new CameraClosedException("Camera is closed."));
        }
    }

    @MainThread
    private void e0() {
        Log.d(f3671a0, "clearPipelineWithNode");
        t.b();
        this.I.a();
        this.I = null;
        this.J.d();
        this.J = null;
    }

    @NonNull
    static Rect f0(@Nullable Rect rect, @Nullable Rational rational, int i10, @NonNull Size size, int i11) {
        if (rect != null) {
            return ImageUtil.b(rect, i10, size, i11);
        }
        if (rational != null) {
            if (i11 % 180 != 0) {
                rational = new Rational(rational.getDenominator(), rational.getNumerator());
            }
            if (ImageUtil.i(size, rational)) {
                Rect a10 = ImageUtil.a(size, rational);
                Objects.requireNonNull(a10);
                return a10;
            }
        }
        return new Rect(0, 0, size.getWidth(), size.getHeight());
    }

    @MainThread
    @OptIn(markerClass = {ExperimentalZeroShutterLag.class})
    private SessionConfig.b h0(@NonNull String str, @NonNull a1 a1Var, @NonNull Size size) {
        t.b();
        boolean z10 = false;
        Log.d(f3671a0, String.format("createPipelineWithNode(cameraId: %s, resolution: %s)", new Object[]{str, size}));
        r.n(this.I == null);
        this.I = new q(a1Var, size);
        if (this.J == null) {
            z10 = true;
        }
        r.n(z10);
        this.J = new n0(this.K, this.I);
        SessionConfig.b f10 = this.I.f();
        if (k0() == 2) {
            e().b(f10);
        }
        f10.g(new f1(this, str));
        return f10;
    }

    static boolean i0(@NonNull q1 q1Var) {
        boolean z10;
        Boolean bool = Boolean.TRUE;
        Config.a<Boolean> aVar = a1.M;
        Boolean bool2 = Boolean.FALSE;
        boolean z11 = false;
        if (bool.equals(q1Var.i(aVar, bool2))) {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 < 26) {
                y1.p(f3671a0, "Software JPEG only supported on API 26+, but current API level is " + i10);
                z10 = false;
            } else {
                z10 = true;
            }
            Integer num = (Integer) q1Var.i(a1.J, null);
            if (num == null || num.intValue() == 256) {
                z11 = z10;
            } else {
                y1.p(f3671a0, "Software JPEG cannot be used with non-JPEG output buffer format.");
            }
            if (!z11) {
                y1.p(f3671a0, "Unable to support software JPEG. Disabling.");
                q1Var.t(aVar, bool2);
            }
        }
        return z11;
    }

    private i0 j0(i0 i0Var) {
        List<l0> c10 = this.f3688w.c();
        return (c10 == null || c10.isEmpty()) ? i0Var : y.a(c10);
    }

    private int l0(@NonNull a1 a1Var) {
        List<l0> c10;
        i0 j02 = a1Var.j0((i0) null);
        if (j02 == null || (c10 = j02.c()) == null) {
            return 1;
        }
        return c10.size();
    }

    static int m0(Throwable th2) {
        if (th2 instanceof CameraClosedException) {
            return 3;
        }
        if (th2 instanceof ImageCaptureException) {
            return ((ImageCaptureException) th2).getImageCaptureError();
        }
        return 0;
    }

    @UiThread
    private int p0(@NonNull CameraInternal cameraInternal, boolean z10) {
        if (z10) {
            int k10 = k(cameraInternal);
            Size c10 = c();
            Objects.requireNonNull(c10);
            Rect f02 = f0(r(), this.f3685t, k10, c10, k10);
            if (ImageUtil.o(c10.getWidth(), c10.getHeight(), f02.width(), f02.height())) {
                return this.f3681p == 0 ? 100 : 95;
            }
        }
        return q0();
    }

    @IntRange(from = 1, to = 100)
    private int q0() {
        a1 a1Var = (a1) g();
        if (a1Var.d(a1.O)) {
            return a1Var.s0();
        }
        int i10 = this.f3681p;
        if (i10 == 0) {
            return 100;
        }
        if (i10 == 1 || i10 == 2) {
            return 95;
        }
        throw new IllegalStateException("CaptureMode " + this.f3681p + " is invalid");
    }

    @NonNull
    private Rect r0() {
        Rect r10 = r();
        Size c10 = c();
        Objects.requireNonNull(c10);
        if (r10 != null) {
            return r10;
        }
        if (!ImageUtil.h(this.f3685t)) {
            return new Rect(0, 0, c10.getWidth(), c10.getHeight());
        }
        CameraInternal d10 = d();
        Objects.requireNonNull(d10);
        int k10 = k(d10);
        Rational rational = new Rational(this.f3685t.getDenominator(), this.f3685t.getNumerator());
        if (!u.g(k10)) {
            rational = this.f3685t;
        }
        Rect a10 = ImageUtil.a(c10, rational);
        Objects.requireNonNull(a10);
        return a10;
    }

    private static boolean t0(List<Pair<Integer, Size[]>> list, int i10) {
        if (list == null) {
            return false;
        }
        for (Pair<Integer, Size[]> pair : list) {
            if (((Integer) pair.first).equals(Integer.valueOf(i10))) {
                return true;
            }
        }
        return false;
    }

    @MainThread
    private boolean u0() {
        t.b();
        a1 a1Var = (a1) g();
        if (a1Var.r0() != null || w0() || this.f3690y != null || l0(a1Var) > 1) {
            return false;
        }
        Integer num = (Integer) a1Var.i(d1.f4204h, 256);
        Objects.requireNonNull(num);
        if (num.intValue() != 256) {
            return false;
        }
        return this.f3678m;
    }

    private boolean w0() {
        return (d() == null || d().c().e0((d2) null) == null) ? false : true;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void y0(androidx.camera.core.internal.m mVar, j jVar) {
        if (Build.VERSION.SDK_INT >= 26) {
            mVar.g(jVar.f3712b);
            mVar.h(jVar.f3711a);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z0(String str, a1 a1Var, Size size, SessionConfig sessionConfig, SessionConfig.SessionError sessionError) {
        k kVar = this.G;
        List<j> d10 = kVar != null ? kVar.d() : Collections.emptyList();
        d0();
        if (s(str)) {
            this.A = g0(str, a1Var, size);
            if (this.G != null) {
                for (j e10 : d10) {
                    this.G.e(e10);
                }
            }
            M(this.A.o());
            w();
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void A() {
        a1 a1Var = (a1) g();
        this.f3687v = j0.a.j(a1Var).h();
        this.f3690y = a1Var.m0((k0) null);
        this.f3689x = a1Var.v0(2);
        this.f3688w = a1Var.j0(y.c());
        this.f3691z = a1Var.x0();
        r.m(d(), "Attached camera cannot be null");
        this.f3686u = Executors.newFixedThreadPool(1, new f());
    }

    /* access modifiers changed from: protected */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void B() {
        W0();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void D() {
        e3.a<Void> aVar = this.D;
        c0();
        d0();
        this.f3691z = false;
        ExecutorService executorService = this.f3686u;
        Objects.requireNonNull(executorService);
        aVar.addListener(new i1(executorService), androidx.camera.core.impl.utils.executor.a.a());
    }

    /* JADX WARNING: type inference failed for: r9v0, types: [androidx.camera.core.impl.o2$a<?, ?, ?>, androidx.camera.core.impl.o2$a, androidx.camera.core.h0] */
    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x00cf, code lost:
        if (t0(r8, 35) != false) goto L_0x00d1;
     */
    /* JADX WARNING: Unknown variable types count: 1 */
    @androidx.annotation.NonNull
    @androidx.annotation.RestrictTo({androidx.annotation.RestrictTo.Scope.LIBRARY_GROUP})
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public androidx.camera.core.impl.o2<?> E(@androidx.annotation.NonNull androidx.camera.core.impl.b0 r8, @androidx.annotation.NonNull androidx.camera.core.impl.o2.a<?, ?, ?> r9) {
        /*
            r7 = this;
            androidx.camera.core.impl.o2 r0 = r9.p()
            androidx.camera.core.impl.Config$a<androidx.camera.core.impl.k0> r1 = androidx.camera.core.impl.a1.I
            r2 = 0
            java.lang.Object r0 = r0.i(r1, r2)
            java.lang.String r3 = "ImageCapture"
            if (r0 == 0) goto L_0x0026
            int r0 = android.os.Build.VERSION.SDK_INT
            r4 = 29
            if (r0 < r4) goto L_0x0026
            java.lang.String r8 = "Requesting software JPEG due to a CaptureProcessor is set."
            androidx.camera.core.y1.f(r3, r8)
            androidx.camera.core.impl.q1 r8 = r9.e()
            androidx.camera.core.impl.Config$a<java.lang.Boolean> r0 = androidx.camera.core.impl.a1.M
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            r8.t(r0, r3)
            goto L_0x0058
        L_0x0026:
            androidx.camera.core.impl.a2 r8 = r8.k()
            java.lang.Class<androidx.camera.core.internal.compat.quirk.e> r0 = androidx.camera.core.internal.compat.quirk.e.class
            boolean r8 = r8.a(r0)
            if (r8 == 0) goto L_0x0058
            java.lang.Boolean r8 = java.lang.Boolean.FALSE
            androidx.camera.core.impl.q1 r0 = r9.e()
            androidx.camera.core.impl.Config$a<java.lang.Boolean> r4 = androidx.camera.core.impl.a1.M
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            java.lang.Object r0 = r0.i(r4, r5)
            boolean r8 = r8.equals(r0)
            if (r8 == 0) goto L_0x004c
            java.lang.String r8 = "Device quirk suggests software JPEG encoder, but it has been explicitly disabled."
            androidx.camera.core.y1.p(r3, r8)
            goto L_0x0058
        L_0x004c:
            java.lang.String r8 = "Requesting software JPEG due to device quirk."
            androidx.camera.core.y1.f(r3, r8)
            androidx.camera.core.impl.q1 r8 = r9.e()
            r8.t(r4, r5)
        L_0x0058:
            androidx.camera.core.impl.q1 r8 = r9.e()
            boolean r8 = i0(r8)
            androidx.camera.core.impl.q1 r0 = r9.e()
            androidx.camera.core.impl.Config$a<java.lang.Integer> r3 = androidx.camera.core.impl.a1.J
            java.lang.Object r0 = r0.i(r3, r2)
            java.lang.Integer r0 = (java.lang.Integer) r0
            r3 = 0
            r4 = 1
            r5 = 35
            if (r0 == 0) goto L_0x0099
            androidx.camera.core.impl.q1 r6 = r9.e()
            java.lang.Object r1 = r6.i(r1, r2)
            if (r1 != 0) goto L_0x007e
            r1 = r4
            goto L_0x007f
        L_0x007e:
            r1 = r3
        L_0x007f:
            java.lang.String r2 = "Cannot set buffer format with CaptureProcessor defined."
            androidx.core.util.r.b(r1, r2)
            androidx.camera.core.impl.q1 r1 = r9.e()
            androidx.camera.core.impl.Config$a<java.lang.Integer> r2 = androidx.camera.core.impl.d1.f4204h
            if (r8 == 0) goto L_0x008d
            goto L_0x0091
        L_0x008d:
            int r5 = r0.intValue()
        L_0x0091:
            java.lang.Integer r8 = java.lang.Integer.valueOf(r5)
            r1.t(r2, r8)
            goto L_0x00de
        L_0x0099:
            androidx.camera.core.impl.q1 r0 = r9.e()
            java.lang.Object r0 = r0.i(r1, r2)
            if (r0 != 0) goto L_0x00d1
            if (r8 == 0) goto L_0x00a6
            goto L_0x00d1
        L_0x00a6:
            androidx.camera.core.impl.q1 r8 = r9.e()
            androidx.camera.core.impl.Config$a<java.util.List<android.util.Pair<java.lang.Integer, android.util.Size[]>>> r0 = androidx.camera.core.impl.ImageOutputConfig.f4157q
            java.lang.Object r8 = r8.i(r0, r2)
            java.util.List r8 = (java.util.List) r8
            r0 = 256(0x100, float:3.59E-43)
            if (r8 != 0) goto L_0x00c4
        L_0x00b6:
            androidx.camera.core.impl.q1 r8 = r9.e()
            androidx.camera.core.impl.Config$a<java.lang.Integer> r1 = androidx.camera.core.impl.d1.f4204h
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r8.t(r1, r0)
            goto L_0x00de
        L_0x00c4:
            boolean r1 = t0(r8, r0)
            if (r1 == 0) goto L_0x00cb
            goto L_0x00b6
        L_0x00cb:
            boolean r8 = t0(r8, r5)
            if (r8 == 0) goto L_0x00de
        L_0x00d1:
            androidx.camera.core.impl.q1 r8 = r9.e()
            androidx.camera.core.impl.Config$a<java.lang.Integer> r0 = androidx.camera.core.impl.d1.f4204h
            java.lang.Integer r1 = java.lang.Integer.valueOf(r5)
            r8.t(r0, r1)
        L_0x00de:
            androidx.camera.core.impl.q1 r8 = r9.e()
            androidx.camera.core.impl.Config$a<java.lang.Integer> r0 = androidx.camera.core.impl.a1.K
            r1 = 2
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object r8 = r8.i(r0, r1)
            java.lang.Integer r8 = (java.lang.Integer) r8
            java.lang.String r0 = "Maximum outstanding image count must be at least 1"
            androidx.core.util.r.m(r8, r0)
            int r8 = r8.intValue()
            if (r8 < r4) goto L_0x00fb
            r3 = r4
        L_0x00fb:
            androidx.core.util.r.b(r3, r0)
            androidx.camera.core.impl.o2 r8 = r9.p()
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.ImageCapture.E(androidx.camera.core.impl.b0, androidx.camera.core.impl.o2$a):androidx.camera.core.impl.o2");
    }

    @UiThread
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void G() {
        c0();
    }

    /* access modifiers changed from: protected */
    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public Size H(@NonNull Size size) {
        SessionConfig.b g02 = g0(f(), (a1) g(), size);
        this.A = g02;
        M(g02.o());
        u();
        return size;
    }

    /* access modifiers changed from: package-private */
    public void L0() {
        synchronized (this.f3682q) {
            if (this.f3682q.get() == null) {
                this.f3682q.set(Integer.valueOf(n0()));
            }
        }
    }

    public void O0(@NonNull Rational rational) {
        this.f3685t = rational;
    }

    public void P0(int i10) {
        if (i10 == 0 || i10 == 1 || i10 == 2) {
            synchronized (this.f3682q) {
                this.f3684s = i10;
                W0();
            }
            return;
        }
        throw new IllegalArgumentException("Invalid flash mode: " + i10);
    }

    public void Q0(int i10) {
        int s02 = s0();
        if (K(i10) && this.f3685t != null) {
            this.f3685t = ImageUtil.f(Math.abs(androidx.camera.core.impl.utils.d.c(i10) - androidx.camera.core.impl.utils.d.c(s02)), this.f3685t);
        }
    }

    /* access modifiers changed from: package-private */
    @MainThread
    public e3.a<Void> R0(@NonNull List<androidx.camera.core.impl.j0> list) {
        t.b();
        return androidx.camera.core.impl.utils.futures.f.o(e().e(list, this.f3681p, this.f3683r), new h1(), androidx.camera.core.impl.utils.executor.a.a());
    }

    /* renamed from: S0 */
    public void H0(@NonNull o oVar, @NonNull Executor executor, @NonNull n nVar) {
        if (Looper.getMainLooper() != Looper.myLooper()) {
            androidx.camera.core.impl.utils.executor.a.e().execute(new a1(this, oVar, executor, nVar));
        } else if (u0()) {
            V0(executor, (m) null, nVar, oVar);
        } else {
            o oVar2 = oVar;
            M0(androidx.camera.core.impl.utils.executor.a.e(), new d(oVar2, q0(), executor, new c(nVar), nVar), true);
        }
    }

    /* renamed from: T0 */
    public void G0(@NonNull Executor executor, @NonNull m mVar) {
        if (Looper.getMainLooper() != Looper.myLooper()) {
            androidx.camera.core.impl.utils.executor.a.e().execute(new z0(this, executor, mVar));
        } else if (u0()) {
            V0(executor, mVar, (n) null, (o) null);
        } else {
            M0(executor, mVar, false);
        }
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x001e, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void X0() {
        /*
            r3 = this;
            java.util.concurrent.atomic.AtomicReference<java.lang.Integer> r0 = r3.f3682q
            monitor-enter(r0)
            java.util.concurrent.atomic.AtomicReference<java.lang.Integer> r1 = r3.f3682q     // Catch:{ all -> 0x001f }
            r2 = 0
            java.lang.Object r1 = r1.getAndSet(r2)     // Catch:{ all -> 0x001f }
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch:{ all -> 0x001f }
            if (r1 != 0) goto L_0x0010
            monitor-exit(r0)     // Catch:{ all -> 0x001f }
            return
        L_0x0010:
            int r1 = r1.intValue()     // Catch:{ all -> 0x001f }
            int r2 = r3.n0()     // Catch:{ all -> 0x001f }
            if (r1 == r2) goto L_0x001d
            r3.W0()     // Catch:{ all -> 0x001f }
        L_0x001d:
            monitor-exit(r0)     // Catch:{ all -> 0x001f }
            return
        L_0x001f:
            r1 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x001f }
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.ImageCapture.X0():void");
    }

    /* access modifiers changed from: package-private */
    @UiThread
    public void d0() {
        t.b();
        if (u0()) {
            e0();
            return;
        }
        k kVar = this.G;
        if (kVar != null) {
            kVar.b(new CancellationException("Request is canceled."));
            this.G = null;
        }
        DeferrableSurface deferrableSurface = this.F;
        this.F = null;
        this.B = null;
        this.C = null;
        this.D = androidx.camera.core.impl.utils.futures.f.h(null);
        if (deferrableSurface != null) {
            deferrableSurface.c();
        }
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x01b9  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x01cc  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x01ce  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x01e7  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x0213  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x0218  */
    @androidx.annotation.UiThread
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public androidx.camera.core.impl.SessionConfig.b g0(@androidx.annotation.NonNull java.lang.String r15, @androidx.annotation.NonNull androidx.camera.core.impl.a1 r16, @androidx.annotation.NonNull android.util.Size r17) {
        /*
            r14 = this;
            r0 = r14
            androidx.camera.core.impl.utils.t.b()
            boolean r1 = r14.u0()
            if (r1 == 0) goto L_0x000f
            androidx.camera.core.impl.SessionConfig$b r1 = r14.h0(r15, r16, r17)
            return r1
        L_0x000f:
            androidx.camera.core.impl.SessionConfig$b r1 = androidx.camera.core.impl.SessionConfig.b.q(r16)
            int r2 = android.os.Build.VERSION.SDK_INT
            int r3 = r14.k0()
            r4 = 2
            if (r3 != r4) goto L_0x0023
            androidx.camera.core.impl.CameraControlInternal r3 = r14.e()
            r3.b(r1)
        L_0x0023:
            androidx.camera.core.s1 r3 = r16.r0()
            r5 = 0
            if (r3 == 0) goto L_0x0051
            androidx.camera.core.x2 r2 = new androidx.camera.core.x2
            androidx.camera.core.s1 r6 = r16.r0()
            int r7 = r17.getWidth()
            int r8 = r17.getHeight()
            int r9 = r14.i()
            r10 = 2
            r11 = 0
            androidx.camera.core.impl.f1 r3 = r6.a(r7, r8, r9, r10, r11)
            r2.<init>(r3)
            r0.B = r2
            androidx.camera.core.ImageCapture$a r2 = new androidx.camera.core.ImageCapture$a
            r2.<init>()
            r0.E = r2
            goto L_0x0130
        L_0x0051:
            boolean r3 = r14.w0()
            r6 = 26
            r7 = 256(0x100, float:3.59E-43)
            if (r3 == 0) goto L_0x0109
            int r3 = r14.i()
            if (r3 != r7) goto L_0x0078
            androidx.camera.core.d r2 = new androidx.camera.core.d
            int r3 = r17.getWidth()
            int r6 = r17.getHeight()
            int r7 = r14.i()
            android.media.ImageReader r3 = android.media.ImageReader.newInstance(r3, r6, r7, r4)
            r2.<init>(r3)
            r3 = r5
            goto L_0x00d6
        L_0x0078:
            int r3 = r14.i()
            r8 = 35
            if (r3 != r8) goto L_0x00ee
            if (r2 < r6) goto L_0x00e6
            androidx.camera.core.internal.m r2 = new androidx.camera.core.internal.m
            int r3 = r14.q0()
            r2.<init>(r3, r4)
            androidx.camera.core.e2 r3 = new androidx.camera.core.e2
            int r6 = r17.getWidth()
            int r9 = r17.getHeight()
            android.media.ImageReader r6 = android.media.ImageReader.newInstance(r6, r9, r8, r4)
            r3.<init>(r6)
            androidx.camera.core.impl.i0 r6 = androidx.camera.core.y.c()
            androidx.camera.core.m2$e r8 = new androidx.camera.core.m2$e
            r8.<init>(r3, r6, r2)
            java.util.concurrent.ExecutorService r9 = r0.f3686u
            androidx.camera.core.m2$e r8 = r8.c(r9)
            androidx.camera.core.m2$e r7 = r8.b(r7)
            androidx.camera.core.m2 r7 = r7.a()
            androidx.camera.core.impl.t1 r8 = androidx.camera.core.impl.t1.g()
            java.lang.String r9 = r7.o()
            java.util.List r6 = r6.c()
            r10 = 0
            java.lang.Object r6 = r6.get(r10)
            androidx.camera.core.impl.l0 r6 = (androidx.camera.core.impl.l0) r6
            int r6 = r6.getId()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r8.i(r9, r6)
            r3.p(r8)
            r3 = r2
            r2 = r7
        L_0x00d6:
            androidx.camera.core.ImageCapture$b r6 = new androidx.camera.core.ImageCapture$b
            r6.<init>()
            r0.E = r6
            androidx.camera.core.x2 r6 = new androidx.camera.core.x2
            r6.<init>(r2)
            r0.B = r6
            goto L_0x01b5
        L_0x00e6:
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r2 = "Does not support API level < 26"
            r1.<init>(r2)
            throw r1
        L_0x00ee:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Unsupported image format:"
            r2.append(r3)
            int r3 = r14.i()
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L_0x0109:
            androidx.camera.core.impl.k0 r3 = r0.f3690y
            if (r3 != 0) goto L_0x0133
            boolean r8 = r0.f3691z
            if (r8 == 0) goto L_0x0112
            goto L_0x0133
        L_0x0112:
            androidx.camera.core.b2 r2 = new androidx.camera.core.b2
            int r3 = r17.getWidth()
            int r6 = r17.getHeight()
            int r7 = r14.i()
            r2.<init>(r3, r6, r7, r4)
            androidx.camera.core.impl.o r3 = r2.n()
            r0.E = r3
            androidx.camera.core.x2 r3 = new androidx.camera.core.x2
            r3.<init>(r2)
            r0.B = r3
        L_0x0130:
            r3 = r5
            goto L_0x01b5
        L_0x0133:
            int r9 = r14.i()
            int r8 = r14.i()
            boolean r10 = r0.f3691z
            if (r10 == 0) goto L_0x017b
            if (r2 < r6) goto L_0x0173
            java.lang.String r2 = "ImageCapture"
            java.lang.String r3 = "Using software JPEG encoder."
            androidx.camera.core.y1.f(r2, r3)
            androidx.camera.core.impl.k0 r2 = r0.f3690y
            if (r2 == 0) goto L_0x0163
            androidx.camera.core.internal.m r2 = new androidx.camera.core.internal.m
            int r3 = r14.q0()
            int r6 = r0.f3689x
            r2.<init>(r3, r6)
            androidx.camera.core.e0 r3 = new androidx.camera.core.e0
            androidx.camera.core.impl.k0 r6 = r0.f3690y
            int r8 = r0.f3689x
            java.util.concurrent.ExecutorService r10 = r0.f3686u
            r3.<init>(r6, r8, r2, r10)
            goto L_0x016f
        L_0x0163:
            androidx.camera.core.internal.m r2 = new androidx.camera.core.internal.m
            int r3 = r14.q0()
            int r6 = r0.f3689x
            r2.<init>(r3, r6)
            r3 = r2
        L_0x016f:
            r12 = r3
            r3 = r2
            r2 = r7
            goto L_0x017e
        L_0x0173:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "Software JPEG only supported on API 26+"
            r1.<init>(r2)
            throw r1
        L_0x017b:
            r12 = r3
            r3 = r5
            r2 = r8
        L_0x017e:
            androidx.camera.core.m2$e r13 = new androidx.camera.core.m2$e
            int r7 = r17.getWidth()
            int r8 = r17.getHeight()
            int r10 = r0.f3689x
            androidx.camera.core.impl.i0 r6 = androidx.camera.core.y.c()
            androidx.camera.core.impl.i0 r11 = r14.j0(r6)
            r6 = r13
            r6.<init>(r7, r8, r9, r10, r11, r12)
            java.util.concurrent.ExecutorService r6 = r0.f3686u
            androidx.camera.core.m2$e r6 = r13.c(r6)
            androidx.camera.core.m2$e r2 = r6.b(r2)
            androidx.camera.core.m2 r2 = r2.a()
            r0.C = r2
            androidx.camera.core.impl.o r2 = r2.m()
            r0.E = r2
            androidx.camera.core.x2 r2 = new androidx.camera.core.x2
            androidx.camera.core.m2 r6 = r0.C
            r2.<init>(r6)
            r0.B = r2
        L_0x01b5:
            androidx.camera.core.ImageCapture$k r2 = r0.G
            if (r2 == 0) goto L_0x01c3
            java.util.concurrent.CancellationException r6 = new java.util.concurrent.CancellationException
            java.lang.String r7 = "Request is canceled."
            r6.<init>(r7)
            r2.b(r6)
        L_0x01c3:
            androidx.camera.core.ImageCapture$k r2 = new androidx.camera.core.ImageCapture$k
            androidx.camera.core.b1 r6 = new androidx.camera.core.b1
            r6.<init>(r14)
            if (r3 != 0) goto L_0x01ce
            r7 = r5
            goto L_0x01d3
        L_0x01ce:
            androidx.camera.core.c1 r7 = new androidx.camera.core.c1
            r7.<init>(r3)
        L_0x01d3:
            r2.<init>(r4, r6, r7)
            r0.G = r2
            androidx.camera.core.x2 r2 = r0.B
            androidx.camera.core.impl.f1$a r3 = r0.f3679n
            java.util.concurrent.ScheduledExecutorService r4 = androidx.camera.core.impl.utils.executor.a.e()
            r2.g(r3, r4)
            androidx.camera.core.impl.DeferrableSurface r2 = r0.F
            if (r2 == 0) goto L_0x01ea
            r2.c()
        L_0x01ea:
            androidx.camera.core.impl.g1 r2 = new androidx.camera.core.impl.g1
            androidx.camera.core.x2 r3 = r0.B
            android.view.Surface r3 = r3.c()
            java.util.Objects.requireNonNull(r3)
            android.util.Size r4 = new android.util.Size
            androidx.camera.core.x2 r6 = r0.B
            int r6 = r6.getWidth()
            androidx.camera.core.x2 r7 = r0.B
            int r7 = r7.getHeight()
            r4.<init>(r6, r7)
            int r6 = r14.i()
            r2.<init>(r3, r4, r6)
            r0.F = r2
            androidx.camera.core.m2 r2 = r0.C
            if (r2 == 0) goto L_0x0218
            e3.a r2 = r2.n()
            goto L_0x021c
        L_0x0218:
            e3.a r2 = androidx.camera.core.impl.utils.futures.f.h(r5)
        L_0x021c:
            r0.D = r2
            androidx.camera.core.impl.DeferrableSurface r2 = r0.F
            e3.a r2 = r2.i()
            androidx.camera.core.x2 r3 = r0.B
            java.util.Objects.requireNonNull(r3)
            androidx.camera.camera2.internal.k4 r4 = new androidx.camera.camera2.internal.k4
            r4.<init>(r3)
            java.util.concurrent.ScheduledExecutorService r3 = androidx.camera.core.impl.utils.executor.a.e()
            r2.addListener(r4, r3)
            androidx.camera.core.impl.DeferrableSurface r2 = r0.F
            r1.i(r2)
            androidx.camera.core.d1 r2 = new androidx.camera.core.d1
            r3 = r15
            r4 = r16
            r5 = r17
            r2.<init>(r14, r15, r4, r5)
            r1.g(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.ImageCapture.g0(java.lang.String, androidx.camera.core.impl.a1, android.util.Size):androidx.camera.core.impl.SessionConfig$b");
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public o2<?> h(boolean z10, @NonNull UseCaseConfigFactory useCaseConfigFactory) {
        Config a10 = useCaseConfigFactory.a(UseCaseConfigFactory.CaptureType.IMAGE_CAPTURE, k0());
        if (z10) {
            a10 = Config.W(a10, Z.b());
        }
        if (a10 == null) {
            return null;
        }
        return q(a10).p();
    }

    public int k0() {
        return this.f3681p;
    }

    @Nullable
    public u2 l() {
        return super.l();
    }

    /* access modifiers changed from: protected */
    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public u2 m() {
        CameraInternal d10 = d();
        Size c10 = c();
        if (d10 == null || c10 == null) {
            return null;
        }
        Rect r10 = r();
        Rational rational = this.f3685t;
        if (r10 == null) {
            r10 = rational != null ? ImageUtil.a(c10, rational) : new Rect(0, 0, c10.getWidth(), c10.getHeight());
        }
        int k10 = k(d10);
        Objects.requireNonNull(r10);
        return u2.a(c10, r10, k10);
    }

    public int n0() {
        int i10;
        synchronized (this.f3682q) {
            i10 = this.f3684s;
            if (i10 == -1) {
                i10 = ((a1) g()).o0(2);
            }
        }
        return i10;
    }

    @IntRange(from = 1, to = 100)
    public int o0() {
        return q0();
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public o2.a<?, ?, ?> q(@NonNull Config config) {
        return h.v(config);
    }

    public int s0() {
        return p();
    }

    @NonNull
    public String toString() {
        return "ImageCapture:" + j();
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public boolean v0() {
        return (this.I == null || this.J == null) ? false : true;
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00aa  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public e3.a<java.lang.Void> x0(@androidx.annotation.NonNull androidx.camera.core.ImageCapture.j r8) {
        /*
            r7 = this;
            java.lang.String r0 = "ImageCapture"
            java.lang.String r1 = "issueTakePicture"
            androidx.camera.core.y1.a(r0, r1)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            androidx.camera.core.m2 r1 = r7.C
            java.lang.String r2 = "ImageCapture has CaptureBundle with null capture stages"
            r3 = 1
            java.lang.String r4 = "ImageCapture cannot set empty CaptureBundle."
            if (r1 == 0) goto L_0x0071
            androidx.camera.core.impl.i0 r1 = androidx.camera.core.y.c()
            androidx.camera.core.impl.i0 r1 = r7.j0(r1)
            if (r1 != 0) goto L_0x0029
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            r8.<init>(r4)
        L_0x0024:
            e3.a r8 = androidx.camera.core.impl.utils.futures.f.f(r8)
            return r8
        L_0x0029:
            java.util.List r4 = r1.c()
            if (r4 != 0) goto L_0x0035
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            r8.<init>(r2)
            goto L_0x0024
        L_0x0035:
            androidx.camera.core.impl.k0 r2 = r7.f3690y
            if (r2 != 0) goto L_0x0047
            int r2 = r4.size()
            if (r2 <= r3) goto L_0x0047
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "No CaptureProcessor can be found to process the images captured for multiple CaptureStages."
            r8.<init>(r0)
            goto L_0x0024
        L_0x0047:
            int r2 = r4.size()
            int r3 = r7.f3689x
            if (r2 <= r3) goto L_0x0057
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "ImageCapture has CaptureStages > Max CaptureStage size"
            r8.<init>(r0)
            goto L_0x0024
        L_0x0057:
            androidx.camera.core.m2 r2 = r7.C
            r2.t(r1)
            androidx.camera.core.m2 r2 = r7.C
            java.util.concurrent.Executor r3 = androidx.camera.core.impl.utils.executor.a.a()
            androidx.camera.core.g1 r4 = new androidx.camera.core.g1
            r4.<init>(r8)
            r2.u(r3, r4)
            androidx.camera.core.m2 r2 = r7.C
            java.lang.String r2 = r2.o()
            goto L_0x009c
        L_0x0071:
            androidx.camera.core.impl.i0 r1 = androidx.camera.core.y.c()
            androidx.camera.core.impl.i0 r1 = r7.j0(r1)
            if (r1 != 0) goto L_0x0081
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            r8.<init>(r4)
            goto L_0x0024
        L_0x0081:
            java.util.List r4 = r1.c()
            if (r4 != 0) goto L_0x008d
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            r8.<init>(r2)
            goto L_0x0024
        L_0x008d:
            int r2 = r4.size()
            if (r2 <= r3) goto L_0x009b
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "ImageCapture have no CaptureProcess set with CaptureBundle size > 1."
            r8.<init>(r0)
            goto L_0x0024
        L_0x009b:
            r2 = 0
        L_0x009c:
            java.util.List r1 = r1.c()
            java.util.Iterator r1 = r1.iterator()
        L_0x00a4:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L_0x0120
            java.lang.Object r3 = r1.next()
            androidx.camera.core.impl.l0 r3 = (androidx.camera.core.impl.l0) r3
            androidx.camera.core.impl.j0$a r4 = new androidx.camera.core.impl.j0$a
            r4.<init>()
            androidx.camera.core.impl.j0 r5 = r7.f3687v
            int r5 = r5.g()
            r4.u(r5)
            androidx.camera.core.impl.j0 r5 = r7.f3687v
            androidx.camera.core.impl.Config r5 = r5.d()
            r4.e(r5)
            androidx.camera.core.impl.SessionConfig$b r5 = r7.A
            java.util.List r5 = r5.r()
            r4.a(r5)
            androidx.camera.core.impl.DeferrableSurface r5 = r7.F
            r4.f(r5)
            int r5 = r7.i()
            r6 = 256(0x100, float:3.59E-43)
            if (r5 != r6) goto L_0x00fb
            androidx.camera.core.internal.compat.workaround.a r5 = f3677g0
            boolean r5 = r5.a()
            if (r5 == 0) goto L_0x00f0
            androidx.camera.core.impl.Config$a<java.lang.Integer> r5 = androidx.camera.core.impl.j0.f4264i
            int r6 = r8.f3711a
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r4.d(r5, r6)
        L_0x00f0:
            androidx.camera.core.impl.Config$a<java.lang.Integer> r5 = androidx.camera.core.impl.j0.f4265j
            int r6 = r8.f3712b
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r4.d(r5, r6)
        L_0x00fb:
            androidx.camera.core.impl.j0 r5 = r3.a()
            androidx.camera.core.impl.Config r5 = r5.d()
            r4.e(r5)
            if (r2 == 0) goto L_0x0113
            int r3 = r3.getId()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r4.g(r2, r3)
        L_0x0113:
            androidx.camera.core.impl.o r3 = r7.E
            r4.c(r3)
            androidx.camera.core.impl.j0 r3 = r4.h()
            r0.add(r3)
            goto L_0x00a4
        L_0x0120:
            e3.a r8 = r7.R0(r0)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.ImageCapture.x0(androidx.camera.core.ImageCapture$j):e3.a");
    }
}
