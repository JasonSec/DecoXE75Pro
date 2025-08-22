package androidx.camera.camera2.internal;

import android.annotation.SuppressLint;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Rational;
import android.util.Size;
import android.view.Surface;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.OptIn;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import androidx.camera.camera2.internal.compat.a;
import androidx.camera.camera2.internal.compat.p0;
import androidx.camera.camera2.internal.compat.quirk.l;
import androidx.camera.camera2.internal.w3;
import androidx.camera.camera2.interop.ExperimentalCamera2Interop;
import androidx.camera.core.CameraState;
import androidx.camera.core.CameraUnavailableException;
import androidx.camera.core.UseCase;
import androidx.camera.core.i2;
import androidx.camera.core.impl.CameraConfig;
import androidx.camera.core.impl.CameraControlInternal;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.b0;
import androidx.camera.core.impl.d2;
import androidx.camera.core.impl.g0;
import androidx.camera.core.impl.g1;
import androidx.camera.core.impl.j0;
import androidx.camera.core.impl.n2;
import androidx.camera.core.impl.o1;
import androidx.camera.core.impl.o2;
import androidx.camera.core.impl.u;
import androidx.camera.core.impl.u1;
import androidx.camera.core.y1;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.util.r;
import com.google.auto.value.AutoValue;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;
import org.apache.commons.net.nntp.h;

@RequiresApi(21)
final class Camera2CameraImpl implements CameraInternal {
    private static final String D = "Camera2CameraImpl";
    private static final int E = 0;
    @GuardedBy("mLock")
    @Nullable
    private d2 A;
    boolean B;
    @NonNull
    private final h2 C;

    /* renamed from: a  reason: collision with root package name */
    private final n2 f2816a;

    /* renamed from: b  reason: collision with root package name */
    private final p0 f2817b;

    /* renamed from: c  reason: collision with root package name */
    private final Executor f2818c;

    /* renamed from: d  reason: collision with root package name */
    private final ScheduledExecutorService f2819d;

    /* renamed from: e  reason: collision with root package name */
    volatile InternalState f2820e = InternalState.INITIALIZED;

    /* renamed from: f  reason: collision with root package name */
    private final o1<CameraInternal.State> f2821f;

    /* renamed from: g  reason: collision with root package name */
    private final v1 f2822g;

    /* renamed from: h  reason: collision with root package name */
    private final x f2823h;

    /* renamed from: i  reason: collision with root package name */
    private final f f2824i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    final t0 f2825j;
    @Nullable

    /* renamed from: k  reason: collision with root package name */
    CameraDevice f2826k;

    /* renamed from: l  reason: collision with root package name */
    int f2827l;

    /* renamed from: m  reason: collision with root package name */
    d2 f2828m;

    /* renamed from: n  reason: collision with root package name */
    final AtomicInteger f2829n;

    /* renamed from: o  reason: collision with root package name */
    e3.a<Void> f2830o;

    /* renamed from: p  reason: collision with root package name */
    CallbackToFutureAdapter.a<Void> f2831p;

    /* renamed from: q  reason: collision with root package name */
    final Map<d2, e3.a<Void>> f2832q;

    /* renamed from: r  reason: collision with root package name */
    private final d f2833r;

    /* renamed from: s  reason: collision with root package name */
    private final g0 f2834s;

    /* renamed from: t  reason: collision with root package name */
    final Set<CaptureSession> f2835t;

    /* renamed from: u  reason: collision with root package name */
    private b3 f2836u;
    @NonNull

    /* renamed from: v  reason: collision with root package name */
    private final f2 f2837v;
    @NonNull

    /* renamed from: w  reason: collision with root package name */
    private final w3.a f2838w;

    /* renamed from: x  reason: collision with root package name */
    private final Set<String> f2839x;
    @NonNull

    /* renamed from: y  reason: collision with root package name */
    private CameraConfig f2840y;

    /* renamed from: z  reason: collision with root package name */
    final Object f2841z;

    enum InternalState {
        INITIALIZED,
        PENDING_OPEN,
        OPENING,
        OPENED,
        CLOSING,
        REOPENING,
        RELEASING,
        RELEASED
    }

    class a implements androidx.camera.core.impl.utils.futures.c<Void> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d2 f2842a;

        a(d2 d2Var) {
            this.f2842a = d2Var;
        }

        public void a(@NonNull Throwable th2) {
        }

        /* renamed from: b */
        public void onSuccess(@Nullable Void voidR) {
            CameraDevice cameraDevice;
            Camera2CameraImpl.this.f2832q.remove(this.f2842a);
            int i10 = c.f2845a[Camera2CameraImpl.this.f2820e.ordinal()];
            if (i10 != 3) {
                if (i10 != 6) {
                    if (i10 != 7) {
                        return;
                    }
                } else if (Camera2CameraImpl.this.f2827l == 0) {
                    return;
                }
            }
            if (Camera2CameraImpl.this.X() && (cameraDevice = Camera2CameraImpl.this.f2826k) != null) {
                a.C0030a.a(cameraDevice);
                Camera2CameraImpl.this.f2826k = null;
            }
        }
    }

    class b implements androidx.camera.core.impl.utils.futures.c<Void> {
        b() {
        }

        public void a(@NonNull Throwable th2) {
            if (th2 instanceof DeferrableSurface.SurfaceClosedException) {
                SessionConfig Q = Camera2CameraImpl.this.Q(((DeferrableSurface.SurfaceClosedException) th2).getDeferrableSurface());
                if (Q != null) {
                    Camera2CameraImpl.this.u0(Q);
                }
            } else if (th2 instanceof CancellationException) {
                Camera2CameraImpl.this.O("Unable to configure camera cancelled");
            } else {
                InternalState internalState = Camera2CameraImpl.this.f2820e;
                InternalState internalState2 = InternalState.OPENED;
                if (internalState == internalState2) {
                    Camera2CameraImpl.this.B0(internalState2, CameraState.a.b(4, th2));
                }
                if (th2 instanceof CameraAccessException) {
                    Camera2CameraImpl camera2CameraImpl = Camera2CameraImpl.this;
                    camera2CameraImpl.O("Unable to configure camera due to " + th2.getMessage());
                } else if (th2 instanceof TimeoutException) {
                    y1.c(Camera2CameraImpl.D, "Unable to configure camera " + Camera2CameraImpl.this.f2825j.b() + ", timeout!");
                }
            }
        }

        /* renamed from: b */
        public void onSuccess(@Nullable Void voidR) {
        }
    }

    static /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f2845a;

        /* JADX WARNING: Can't wrap try/catch for region: R(18:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|18) */
        /* JADX WARNING: Code restructure failed: missing block: B:19:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0049 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0054 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                androidx.camera.camera2.internal.Camera2CameraImpl$InternalState[] r0 = androidx.camera.camera2.internal.Camera2CameraImpl.InternalState.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f2845a = r0
                androidx.camera.camera2.internal.Camera2CameraImpl$InternalState r1 = androidx.camera.camera2.internal.Camera2CameraImpl.InternalState.INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f2845a     // Catch:{ NoSuchFieldError -> 0x001d }
                androidx.camera.camera2.internal.Camera2CameraImpl$InternalState r1 = androidx.camera.camera2.internal.Camera2CameraImpl.InternalState.PENDING_OPEN     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f2845a     // Catch:{ NoSuchFieldError -> 0x0028 }
                androidx.camera.camera2.internal.Camera2CameraImpl$InternalState r1 = androidx.camera.camera2.internal.Camera2CameraImpl.InternalState.CLOSING     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f2845a     // Catch:{ NoSuchFieldError -> 0x0033 }
                androidx.camera.camera2.internal.Camera2CameraImpl$InternalState r1 = androidx.camera.camera2.internal.Camera2CameraImpl.InternalState.OPENED     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f2845a     // Catch:{ NoSuchFieldError -> 0x003e }
                androidx.camera.camera2.internal.Camera2CameraImpl$InternalState r1 = androidx.camera.camera2.internal.Camera2CameraImpl.InternalState.OPENING     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f2845a     // Catch:{ NoSuchFieldError -> 0x0049 }
                androidx.camera.camera2.internal.Camera2CameraImpl$InternalState r1 = androidx.camera.camera2.internal.Camera2CameraImpl.InternalState.REOPENING     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f2845a     // Catch:{ NoSuchFieldError -> 0x0054 }
                androidx.camera.camera2.internal.Camera2CameraImpl$InternalState r1 = androidx.camera.camera2.internal.Camera2CameraImpl.InternalState.RELEASING     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r0 = f2845a     // Catch:{ NoSuchFieldError -> 0x0060 }
                androidx.camera.camera2.internal.Camera2CameraImpl$InternalState r1 = androidx.camera.camera2.internal.Camera2CameraImpl.InternalState.RELEASED     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.camera.camera2.internal.Camera2CameraImpl.c.<clinit>():void");
        }
    }

    final class d extends CameraManager.AvailabilityCallback implements g0.b {

        /* renamed from: a  reason: collision with root package name */
        private final String f2846a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f2847b = true;

        d(String str) {
            this.f2846a = str;
        }

        public void a() {
            if (Camera2CameraImpl.this.f2820e == InternalState.PENDING_OPEN) {
                Camera2CameraImpl.this.I0(false);
            }
        }

        /* access modifiers changed from: package-private */
        public boolean b() {
            return this.f2847b;
        }

        public void onCameraAvailable(@NonNull String str) {
            if (this.f2846a.equals(str)) {
                this.f2847b = true;
                if (Camera2CameraImpl.this.f2820e == InternalState.PENDING_OPEN) {
                    Camera2CameraImpl.this.I0(false);
                }
            }
        }

        public void onCameraUnavailable(@NonNull String str) {
            if (this.f2846a.equals(str)) {
                this.f2847b = false;
            }
        }
    }

    final class e implements CameraControlInternal.b {
        e() {
        }

        public void a() {
            Camera2CameraImpl.this.J0();
        }

        public void b(@NonNull List<j0> list) {
            Camera2CameraImpl.this.D0((List) r.l(list));
        }
    }

    @RequiresApi(21)
    final class f extends CameraDevice.StateCallback {

        /* renamed from: a  reason: collision with root package name */
        private final Executor f2850a;

        /* renamed from: b  reason: collision with root package name */
        private final ScheduledExecutorService f2851b;

        /* renamed from: c  reason: collision with root package name */
        private b f2852c;

        /* renamed from: d  reason: collision with root package name */
        ScheduledFuture<?> f2853d;
        @NonNull

        /* renamed from: e  reason: collision with root package name */
        private final a f2854e = new a();

        class a {

            /* renamed from: c  reason: collision with root package name */
            static final int f2856c = 700;

            /* renamed from: d  reason: collision with root package name */
            static final int f2857d = 10000;

            /* renamed from: e  reason: collision with root package name */
            static final int f2858e = 1000;

            /* renamed from: f  reason: collision with root package name */
            static final int f2859f = 1800000;

            /* renamed from: g  reason: collision with root package name */
            static final int f2860g = -1;

            /* renamed from: a  reason: collision with root package name */
            private long f2861a = -1;

            a() {
            }

            /* access modifiers changed from: package-private */
            public boolean a() {
                if (!(b() >= ((long) d()))) {
                    return true;
                }
                e();
                return false;
            }

            /* access modifiers changed from: package-private */
            public long b() {
                long uptimeMillis = SystemClock.uptimeMillis();
                if (this.f2861a == -1) {
                    this.f2861a = uptimeMillis;
                }
                return uptimeMillis - this.f2861a;
            }

            /* access modifiers changed from: package-private */
            public int c() {
                if (!f.this.f()) {
                    return 700;
                }
                long b10 = b();
                if (b10 <= 120000) {
                    return 1000;
                }
                return b10 <= 300000 ? 2000 : 4000;
            }

            /* access modifiers changed from: package-private */
            public int d() {
                if (!f.this.f()) {
                    return 10000;
                }
                return f2859f;
            }

            /* access modifiers changed from: package-private */
            public void e() {
                this.f2861a = -1;
            }
        }

        class b implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            private Executor f2863a;

            /* renamed from: b  reason: collision with root package name */
            private boolean f2864b = false;

            b(@NonNull Executor executor) {
                this.f2863a = executor;
            }

            /* access modifiers changed from: private */
            public /* synthetic */ void c() {
                if (!this.f2864b) {
                    r.n(Camera2CameraImpl.this.f2820e == InternalState.REOPENING);
                    if (f.this.f()) {
                        Camera2CameraImpl.this.H0(true);
                    } else {
                        Camera2CameraImpl.this.I0(true);
                    }
                }
            }

            /* access modifiers changed from: package-private */
            public void b() {
                this.f2864b = true;
            }

            public void run() {
                this.f2863a.execute(new r0(this));
            }
        }

        f(@NonNull Executor executor, @NonNull ScheduledExecutorService scheduledExecutorService) {
            this.f2850a = executor;
            this.f2851b = scheduledExecutorService;
        }

        private void b(@NonNull CameraDevice cameraDevice, int i10) {
            boolean z10 = Camera2CameraImpl.this.f2820e == InternalState.OPENING || Camera2CameraImpl.this.f2820e == InternalState.OPENED || Camera2CameraImpl.this.f2820e == InternalState.REOPENING;
            r.o(z10, "Attempt to handle open error from non open state: " + Camera2CameraImpl.this.f2820e);
            if (i10 == 1 || i10 == 2 || i10 == 4) {
                y1.a(Camera2CameraImpl.D, String.format("Attempt to reopen camera[%s] after error[%s]", new Object[]{cameraDevice.getId(), Camera2CameraImpl.T(i10)}));
                c(i10);
                return;
            }
            y1.c(Camera2CameraImpl.D, "Error observed on open (or opening) camera device " + cameraDevice.getId() + kl.a.f87086c + Camera2CameraImpl.T(i10) + " closing camera.");
            Camera2CameraImpl.this.B0(InternalState.CLOSING, CameraState.a.a(i10 == 3 ? 5 : 6));
            Camera2CameraImpl.this.K(false);
        }

        private void c(int i10) {
            int i11 = 1;
            r.o(Camera2CameraImpl.this.f2827l != 0, "Can only reopen camera device after error if the camera device is actually in an error state.");
            if (i10 == 1) {
                i11 = 2;
            } else if (i10 != 2) {
                i11 = 3;
            }
            Camera2CameraImpl.this.B0(InternalState.REOPENING, CameraState.a.a(i11));
            Camera2CameraImpl.this.K(false);
        }

        /* access modifiers changed from: package-private */
        public boolean a() {
            if (this.f2853d == null) {
                return false;
            }
            Camera2CameraImpl camera2CameraImpl = Camera2CameraImpl.this;
            camera2CameraImpl.O("Cancelling scheduled re-open: " + this.f2852c);
            this.f2852c.b();
            this.f2852c = null;
            this.f2853d.cancel(false);
            this.f2853d = null;
            return true;
        }

        /* access modifiers changed from: package-private */
        public void d() {
            this.f2854e.e();
        }

        /* access modifiers changed from: package-private */
        public void e() {
            boolean z10 = true;
            r.n(this.f2852c == null);
            if (this.f2853d != null) {
                z10 = false;
            }
            r.n(z10);
            if (this.f2854e.a()) {
                this.f2852c = new b(this.f2850a);
                Camera2CameraImpl.this.O("Attempting camera re-open in " + this.f2854e.c() + "ms: " + this.f2852c + " activeResuming = " + Camera2CameraImpl.this.B);
                this.f2853d = this.f2851b.schedule(this.f2852c, (long) this.f2854e.c(), TimeUnit.MILLISECONDS);
                return;
            }
            y1.c(Camera2CameraImpl.D, "Camera reopening attempted for " + this.f2854e.d() + "ms without success.");
            Camera2CameraImpl.this.C0(InternalState.PENDING_OPEN, (CameraState.a) null, false);
        }

        /* access modifiers changed from: package-private */
        /* JADX WARNING: Code restructure failed: missing block: B:2:0x0006, code lost:
            r0 = r0.f2827l;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public boolean f() {
            /*
                r3 = this;
                androidx.camera.camera2.internal.Camera2CameraImpl r0 = androidx.camera.camera2.internal.Camera2CameraImpl.this
                boolean r1 = r0.B
                if (r1 == 0) goto L_0x000f
                int r0 = r0.f2827l
                r1 = 1
                if (r0 == r1) goto L_0x0010
                r2 = 2
                if (r0 != r2) goto L_0x000f
                goto L_0x0010
            L_0x000f:
                r1 = 0
            L_0x0010:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.camera.camera2.internal.Camera2CameraImpl.f.f():boolean");
        }

        public void onClosed(@NonNull CameraDevice cameraDevice) {
            Camera2CameraImpl.this.O("CameraDevice.onClosed()");
            boolean z10 = Camera2CameraImpl.this.f2826k == null;
            r.o(z10, "Unexpected onClose callback on camera device: " + cameraDevice);
            int i10 = c.f2845a[Camera2CameraImpl.this.f2820e.ordinal()];
            if (i10 != 3) {
                if (i10 == 6) {
                    Camera2CameraImpl camera2CameraImpl = Camera2CameraImpl.this;
                    if (camera2CameraImpl.f2827l != 0) {
                        camera2CameraImpl.O("Camera closed due to error: " + Camera2CameraImpl.T(Camera2CameraImpl.this.f2827l));
                        e();
                        return;
                    }
                    camera2CameraImpl.I0(false);
                    return;
                } else if (i10 != 7) {
                    throw new IllegalStateException("Camera closed while in state: " + Camera2CameraImpl.this.f2820e);
                }
            }
            r.n(Camera2CameraImpl.this.X());
            Camera2CameraImpl.this.R();
        }

        public void onDisconnected(@NonNull CameraDevice cameraDevice) {
            Camera2CameraImpl.this.O("CameraDevice.onDisconnected()");
            onError(cameraDevice, 1);
        }

        public void onError(@NonNull CameraDevice cameraDevice, int i10) {
            Camera2CameraImpl camera2CameraImpl = Camera2CameraImpl.this;
            camera2CameraImpl.f2826k = cameraDevice;
            camera2CameraImpl.f2827l = i10;
            int i11 = c.f2845a[camera2CameraImpl.f2820e.ordinal()];
            if (i11 != 3) {
                if (i11 == 4 || i11 == 5 || i11 == 6) {
                    y1.a(Camera2CameraImpl.D, String.format("CameraDevice.onError(): %s failed with %s while in %s state. Will attempt recovering from error.", new Object[]{cameraDevice.getId(), Camera2CameraImpl.T(i10), Camera2CameraImpl.this.f2820e.name()}));
                    b(cameraDevice, i10);
                    return;
                } else if (i11 != 7) {
                    throw new IllegalStateException("onError() should not be possible from state: " + Camera2CameraImpl.this.f2820e);
                }
            }
            y1.c(Camera2CameraImpl.D, String.format("CameraDevice.onError(): %s failed with %s while in %s state. Will finish closing camera.", new Object[]{cameraDevice.getId(), Camera2CameraImpl.T(i10), Camera2CameraImpl.this.f2820e.name()}));
            Camera2CameraImpl.this.K(false);
        }

        public void onOpened(@NonNull CameraDevice cameraDevice) {
            Camera2CameraImpl.this.O("CameraDevice.onOpened()");
            Camera2CameraImpl camera2CameraImpl = Camera2CameraImpl.this;
            camera2CameraImpl.f2826k = cameraDevice;
            camera2CameraImpl.f2827l = 0;
            d();
            int i10 = c.f2845a[Camera2CameraImpl.this.f2820e.ordinal()];
            if (i10 != 3) {
                if (i10 == 5 || i10 == 6) {
                    Camera2CameraImpl.this.A0(InternalState.OPENED);
                    Camera2CameraImpl.this.s0();
                    return;
                } else if (i10 != 7) {
                    throw new IllegalStateException("onOpened() should not be possible from state: " + Camera2CameraImpl.this.f2820e);
                }
            }
            r.n(Camera2CameraImpl.this.X());
            Camera2CameraImpl.this.f2826k.close();
            Camera2CameraImpl.this.f2826k = null;
        }
    }

    @AutoValue
    static abstract class g {
        g() {
        }

        @NonNull
        static g a(@NonNull String str, @NonNull Class<?> cls, @NonNull SessionConfig sessionConfig, @NonNull o2<?> o2Var, @Nullable Size size) {
            return new d(str, cls, sessionConfig, o2Var, size);
        }

        @NonNull
        static g b(@NonNull UseCase useCase) {
            return a(Camera2CameraImpl.V(useCase), useCase.getClass(), useCase.o(), useCase.g(), useCase.c());
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public abstract SessionConfig c();

        /* access modifiers changed from: package-private */
        @Nullable
        public abstract Size d();

        /* access modifiers changed from: package-private */
        @NonNull
        public abstract o2<?> e();

        /* access modifiers changed from: package-private */
        @NonNull
        public abstract String f();

        /* access modifiers changed from: package-private */
        @NonNull
        public abstract Class<?> g();
    }

    Camera2CameraImpl(@NonNull p0 p0Var, @NonNull String str, @NonNull t0 t0Var, @NonNull g0 g0Var, @NonNull Executor executor, @NonNull Handler handler, @NonNull h2 h2Var) throws CameraUnavailableException {
        p0 p0Var2 = p0Var;
        String str2 = str;
        t0 t0Var2 = t0Var;
        g0 g0Var2 = g0Var;
        o1<CameraInternal.State> o1Var = new o1<>();
        this.f2821f = o1Var;
        this.f2827l = 0;
        this.f2829n = new AtomicInteger(0);
        this.f2832q = new LinkedHashMap();
        this.f2835t = new HashSet();
        this.f2839x = new HashSet();
        this.f2840y = u.a();
        this.f2841z = new Object();
        this.B = false;
        this.f2817b = p0Var2;
        this.f2834s = g0Var2;
        ScheduledExecutorService g10 = androidx.camera.core.impl.utils.executor.a.g(handler);
        this.f2819d = g10;
        Executor h10 = androidx.camera.core.impl.utils.executor.a.h(executor);
        this.f2818c = h10;
        this.f2824i = new f(h10, g10);
        this.f2816a = new n2(str2);
        o1Var.n(CameraInternal.State.CLOSED);
        v1 v1Var = new v1(g0Var2);
        this.f2822g = v1Var;
        f2 f2Var = new f2(h10);
        this.f2837v = f2Var;
        this.C = h2Var;
        this.f2828m = o0();
        try {
            x xVar = new x(p0Var.d(str), g10, h10, new e(), t0Var.k());
            this.f2823h = xVar;
            this.f2825j = t0Var2;
            t0Var2.A(xVar);
            t0Var2.D(v1Var.a());
            this.f2838w = new w3.a(h10, g10, handler, f2Var, t0Var.k(), l.b());
            d dVar = new d(str2);
            this.f2833r = dVar;
            g0Var2.f(this, h10, dVar);
            p0Var2.g(h10, dVar);
        } catch (CameraAccessExceptionCompat e10) {
            throw w1.a(e10);
        }
    }

    @NonNull
    private Collection<g> E0(@NonNull Collection<UseCase> collection) {
        ArrayList arrayList = new ArrayList();
        for (UseCase b10 : collection) {
            arrayList.add(g.b(b10));
        }
        return arrayList;
    }

    private void F0(@NonNull Collection<g> collection) {
        Size d10;
        boolean isEmpty = this.f2816a.g().isEmpty();
        ArrayList arrayList = new ArrayList();
        Rational rational = null;
        for (g next : collection) {
            if (!this.f2816a.l(next.f())) {
                this.f2816a.r(next.f(), next.c(), next.e());
                arrayList.add(next.f());
                if (next.g() == i2.class && (d10 = next.d()) != null) {
                    rational = new Rational(d10.getWidth(), d10.getHeight());
                }
            }
        }
        if (!arrayList.isEmpty()) {
            O("Use cases [" + TextUtils.join(", ", arrayList) + "] now ATTACHED");
            if (isEmpty) {
                this.f2823h.n0(true);
                this.f2823h.V();
            }
            I();
            K0();
            J0();
            z0(false);
            if (this.f2820e == InternalState.OPENED) {
                s0();
            } else {
                t0();
            }
            if (rational != null) {
                this.f2823h.o0(rational);
            }
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: G0 */
    public void c0(@NonNull Collection<g> collection) {
        ArrayList arrayList = new ArrayList();
        boolean z10 = false;
        for (g next : collection) {
            if (this.f2816a.l(next.f())) {
                this.f2816a.p(next.f());
                arrayList.add(next.f());
                if (next.g() == i2.class) {
                    z10 = true;
                }
            }
        }
        if (!arrayList.isEmpty()) {
            O("Use cases [" + TextUtils.join(", ", arrayList) + "] now DETACHED for camera");
            if (z10) {
                this.f2823h.o0((Rational) null);
            }
            I();
            if (this.f2816a.h().isEmpty()) {
                this.f2823h.a(false);
            } else {
                K0();
            }
            if (this.f2816a.g().isEmpty()) {
                this.f2823h.D();
                z0(false);
                this.f2823h.n0(false);
                this.f2828m = o0();
                L();
                return;
            }
            J0();
            z0(false);
            if (this.f2820e == InternalState.OPENED) {
                s0();
            }
        }
    }

    private void H() {
        if (this.f2836u != null) {
            n2 n2Var = this.f2816a;
            n2Var.r(this.f2836u.c() + this.f2836u.hashCode(), this.f2836u.e(), this.f2836u.f());
            n2 n2Var2 = this.f2816a;
            n2Var2.q(this.f2836u.c() + this.f2836u.hashCode(), this.f2836u.e(), this.f2836u.f());
        }
    }

    private void I() {
        SessionConfig c10 = this.f2816a.f().c();
        j0 h10 = c10.h();
        int size = h10.e().size();
        int size2 = c10.k().size();
        if (c10.k().isEmpty()) {
            return;
        }
        if (h10.e().isEmpty()) {
            if (this.f2836u == null) {
                this.f2836u = new b3(this.f2825j.w(), this.C);
            }
            H();
        } else if (!(size2 == 1 && size == 1) && size < 2) {
            y1.a(D, "mMeteringRepeating is ATTACHED, SessionConfig Surfaces: " + size2 + ", CaptureConfig Surfaces: " + size);
        } else {
            y0();
        }
    }

    private boolean J(j0.a aVar) {
        String str;
        if (!aVar.m().isEmpty()) {
            str = "The capture config builder already has surface inside.";
        } else {
            for (SessionConfig h10 : this.f2816a.e()) {
                List<DeferrableSurface> e10 = h10.h().e();
                if (!e10.isEmpty()) {
                    for (DeferrableSurface f10 : e10) {
                        aVar.f(f10);
                    }
                }
            }
            if (!aVar.m().isEmpty()) {
                return true;
            }
            str = "Unable to find a repeating surface to attach to CaptureConfig";
        }
        y1.p(D, str);
        return false;
    }

    private void K0() {
        boolean z10 = false;
        for (o2<?> P : this.f2816a.h()) {
            z10 |= P.P(false);
        }
        this.f2823h.a(z10);
    }

    /* access modifiers changed from: private */
    public void L() {
        O("Closing camera.");
        int i10 = c.f2845a[this.f2820e.ordinal()];
        boolean z10 = false;
        if (i10 == 2) {
            if (this.f2826k == null) {
                z10 = true;
            }
            r.n(z10);
            A0(InternalState.INITIALIZED);
        } else if (i10 == 4) {
            A0(InternalState.CLOSING);
            K(false);
        } else if (i10 == 5 || i10 == 6) {
            boolean a10 = this.f2824i.a();
            A0(InternalState.CLOSING);
            if (a10) {
                r.n(X());
                R();
            }
        } else {
            O("close() ignored due to being in state: " + this.f2820e);
        }
    }

    private void M(boolean z10) {
        CaptureSession captureSession = new CaptureSession();
        this.f2835t.add(captureSession);
        z0(z10);
        SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        surfaceTexture.setDefaultBufferSize(640, h.G);
        Surface surface = new Surface(surfaceTexture);
        f0 f0Var = new f0(surface, surfaceTexture);
        SessionConfig.b bVar = new SessionConfig.b();
        g1 g1Var = new g1(surface);
        bVar.i(g1Var);
        bVar.w(1);
        O("Start configAndClose.");
        captureSession.i(bVar.o(), (CameraDevice) r.l(this.f2826k), this.f2838w.a()).addListener(new g0(this, captureSession, g1Var, f0Var), this.f2818c);
    }

    private CameraDevice.StateCallback N() {
        ArrayList arrayList = new ArrayList(this.f2816a.f().c().b());
        arrayList.add(this.f2837v.c());
        arrayList.add(this.f2824i);
        return t1.a(arrayList);
    }

    private void P(@NonNull String str, @Nullable Throwable th2) {
        y1.b(D, String.format("{%s} %s", new Object[]{toString(), str}), th2);
    }

    static String T(int i10) {
        return i10 != 0 ? i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? i10 != 5 ? "UNKNOWN ERROR" : "ERROR_CAMERA_SERVICE" : "ERROR_CAMERA_DEVICE" : "ERROR_CAMERA_DISABLED" : "ERROR_MAX_CAMERAS_IN_USE" : "ERROR_CAMERA_IN_USE" : "ERROR_NONE";
    }

    private e3.a<Void> U() {
        if (this.f2830o == null) {
            this.f2830o = this.f2820e != InternalState.RELEASED ? CallbackToFutureAdapter.a(new j0(this)) : androidx.camera.core.impl.utils.futures.f.h(null);
        }
        return this.f2830o;
    }

    @NonNull
    static String V(@NonNull UseCase useCase) {
        return useCase.j() + useCase.hashCode();
    }

    private boolean W() {
        return ((t0) m()).z() == 2;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z(List list) {
        try {
            F0(list);
        } finally {
            this.f2823h.D();
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void a0(Surface surface, SurfaceTexture surfaceTexture) {
        surface.release();
        surfaceTexture.release();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object d0(CallbackToFutureAdapter.a aVar) throws Exception {
        r.o(this.f2831p == null, "Camera can only be released once, so release completer should be null on creation.");
        this.f2831p = aVar;
        return "Release[camera=" + this + "]";
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object e0(String str, CallbackToFutureAdapter.a aVar) throws Exception {
        try {
            this.f2818c.execute(new k0(this, aVar, str));
            return "isUseCaseAttached";
        } catch (RejectedExecutionException unused) {
            aVar.f(new RuntimeException("Unable to check if use case is attached. Camera executor shut down."));
            return "isUseCaseAttached";
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f0(CallbackToFutureAdapter.a aVar, String str) {
        aVar.c(Boolean.valueOf(this.f2816a.l(str)));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g0(String str, SessionConfig sessionConfig, o2 o2Var) {
        O("Use case " + str + " ACTIVE");
        this.f2816a.q(str, sessionConfig, o2Var);
        this.f2816a.u(str, sessionConfig, o2Var);
        J0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h0(String str) {
        O("Use case " + str + " INACTIVE");
        this.f2816a.t(str);
        J0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i0(String str, SessionConfig sessionConfig, o2 o2Var) {
        O("Use case " + str + " RESET");
        this.f2816a.u(str, sessionConfig, o2Var);
        z0(false);
        J0();
        if (this.f2820e == InternalState.OPENED) {
            s0();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j0(String str, SessionConfig sessionConfig, o2 o2Var) {
        O("Use case " + str + " UPDATED");
        this.f2816a.u(str, sessionConfig, o2Var);
        J0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l0(CallbackToFutureAdapter.a aVar) {
        androidx.camera.core.impl.utils.futures.f.k(v0(), aVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object m0(CallbackToFutureAdapter.a aVar) throws Exception {
        this.f2818c.execute(new o0(this, aVar));
        return "Release[request=" + this.f2829n.getAndIncrement() + "]";
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n0(boolean z10) {
        this.B = z10;
        if (z10 && this.f2820e == InternalState.PENDING_OPEN) {
            H0(false);
        }
    }

    @NonNull
    private d2 o0() {
        synchronized (this.f2841z) {
            if (this.A == null) {
                CaptureSession captureSession = new CaptureSession();
                return captureSession;
            }
            ProcessingCaptureSession processingCaptureSession = new ProcessingCaptureSession(this.A, this.f2825j, this.f2818c, this.f2819d);
            return processingCaptureSession;
        }
    }

    private void p0(List<UseCase> list) {
        for (UseCase next : list) {
            String V = V(next);
            if (!this.f2839x.contains(V)) {
                this.f2839x.add(V);
                next.F();
            }
        }
    }

    private void q0(List<UseCase> list) {
        for (UseCase next : list) {
            String V = V(next);
            if (this.f2839x.contains(V)) {
                next.G();
                this.f2839x.remove(V);
            }
        }
    }

    @SuppressLint({"MissingPermission"})
    private void r0(boolean z10) {
        if (!z10) {
            this.f2824i.d();
        }
        this.f2824i.a();
        O("Opening camera.");
        A0(InternalState.OPENING);
        try {
            this.f2817b.f(this.f2825j.b(), this.f2818c, N());
        } catch (CameraAccessExceptionCompat e10) {
            O("Unable to open camera due to " + e10.getMessage());
            if (e10.getReason() == 10001) {
                B0(InternalState.INITIALIZED, CameraState.a.b(7, e10));
            }
        } catch (SecurityException e11) {
            O("Unable to open camera due to " + e11.getMessage());
            A0(InternalState.REOPENING);
            this.f2824i.e();
        }
    }

    /* access modifiers changed from: private */
    public void t0() {
        int i10 = c.f2845a[this.f2820e.ordinal()];
        boolean z10 = false;
        if (i10 == 1 || i10 == 2) {
            H0(false);
        } else if (i10 != 3) {
            O("open() ignored due to being in state: " + this.f2820e);
        } else {
            A0(InternalState.REOPENING);
            if (!X() && this.f2827l == 0) {
                if (this.f2826k != null) {
                    z10 = true;
                }
                r.o(z10, "Camera Device should be open if session close is not complete");
                A0(InternalState.OPENED);
                s0();
            }
        }
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x003d, code lost:
        if (r1 != false) goto L_0x003f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private e3.a<java.lang.Void> v0() {
        /*
            r3 = this;
            e3.a r0 = r3.U()
            int[] r1 = androidx.camera.camera2.internal.Camera2CameraImpl.c.f2845a
            androidx.camera.camera2.internal.Camera2CameraImpl$InternalState r2 = r3.f2820e
            int r2 = r2.ordinal()
            r1 = r1[r2]
            r2 = 0
            switch(r1) {
                case 1: goto L_0x004a;
                case 2: goto L_0x004a;
                case 3: goto L_0x0032;
                case 4: goto L_0x0029;
                case 5: goto L_0x0032;
                case 6: goto L_0x0032;
                case 7: goto L_0x0032;
                default: goto L_0x0012;
            }
        L_0x0012:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "release() ignored due to being in state: "
            r1.append(r2)
            androidx.camera.camera2.internal.Camera2CameraImpl$InternalState r2 = r3.f2820e
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r3.O(r1)
            goto L_0x0058
        L_0x0029:
            androidx.camera.camera2.internal.Camera2CameraImpl$InternalState r1 = androidx.camera.camera2.internal.Camera2CameraImpl.InternalState.RELEASING
            r3.A0(r1)
            r3.K(r2)
            goto L_0x0058
        L_0x0032:
            androidx.camera.camera2.internal.Camera2CameraImpl$f r1 = r3.f2824i
            boolean r1 = r1.a()
            androidx.camera.camera2.internal.Camera2CameraImpl$InternalState r2 = androidx.camera.camera2.internal.Camera2CameraImpl.InternalState.RELEASING
            r3.A0(r2)
            if (r1 == 0) goto L_0x0058
        L_0x003f:
            boolean r1 = r3.X()
            androidx.core.util.r.n(r1)
            r3.R()
            goto L_0x0058
        L_0x004a:
            android.hardware.camera2.CameraDevice r1 = r3.f2826k
            if (r1 != 0) goto L_0x004f
            r2 = 1
        L_0x004f:
            androidx.core.util.r.n(r2)
            androidx.camera.camera2.internal.Camera2CameraImpl$InternalState r1 = androidx.camera.camera2.internal.Camera2CameraImpl.InternalState.RELEASING
            r3.A0(r1)
            goto L_0x003f
        L_0x0058:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.camera2.internal.Camera2CameraImpl.v0():e3.a");
    }

    private void y0() {
        if (this.f2836u != null) {
            n2 n2Var = this.f2816a;
            n2Var.s(this.f2836u.c() + this.f2836u.hashCode());
            n2 n2Var2 = this.f2816a;
            n2Var2.t(this.f2836u.c() + this.f2836u.hashCode());
            this.f2836u.b();
            this.f2836u = null;
        }
    }

    /* access modifiers changed from: package-private */
    public void A0(@NonNull InternalState internalState) {
        B0(internalState, (CameraState.a) null);
    }

    /* access modifiers changed from: package-private */
    public void B0(@NonNull InternalState internalState, @Nullable CameraState.a aVar) {
        C0(internalState, aVar, true);
    }

    /* access modifiers changed from: package-private */
    public void C0(@NonNull InternalState internalState, @Nullable CameraState.a aVar, boolean z10) {
        CameraInternal.State state;
        O("Transitioning camera internal state: " + this.f2820e + " --> " + internalState);
        this.f2820e = internalState;
        switch (c.f2845a[internalState.ordinal()]) {
            case 1:
                state = CameraInternal.State.CLOSED;
                break;
            case 2:
                state = CameraInternal.State.PENDING_OPEN;
                break;
            case 3:
                state = CameraInternal.State.CLOSING;
                break;
            case 4:
                state = CameraInternal.State.OPEN;
                break;
            case 5:
            case 6:
                state = CameraInternal.State.OPENING;
                break;
            case 7:
                state = CameraInternal.State.RELEASING;
                break;
            case 8:
                state = CameraInternal.State.RELEASED;
                break;
            default:
                throw new IllegalStateException("Unknown state: " + internalState);
        }
        this.f2834s.d(this, state, z10);
        this.f2821f.n(state);
        this.f2822g.c(state, aVar);
    }

    /* access modifiers changed from: package-private */
    public void D0(@NonNull List<j0> list) {
        ArrayList arrayList = new ArrayList();
        for (j0 next : list) {
            j0.a k10 = j0.a.k(next);
            if (next.g() == 5 && next.c() != null) {
                k10.s(next.c());
            }
            if (!next.e().isEmpty() || !next.h() || J(k10)) {
                arrayList.add(k10.h());
            }
        }
        O("Issue capture request");
        this.f2828m.d(arrayList);
    }

    /* access modifiers changed from: package-private */
    public void H0(boolean z10) {
        O("Attempting to force open the camera.");
        if (!this.f2834s.g(this)) {
            O("No cameras available. Waiting for available camera before opening camera.");
            A0(InternalState.PENDING_OPEN);
            return;
        }
        r0(z10);
    }

    /* access modifiers changed from: package-private */
    public void I0(boolean z10) {
        O("Attempting to open the camera.");
        if (!(this.f2833r.b() && this.f2834s.g(this))) {
            O("No cameras available. Waiting for available camera before opening camera.");
            A0(InternalState.PENDING_OPEN);
            return;
        }
        r0(z10);
    }

    /* access modifiers changed from: package-private */
    public void J0() {
        SessionConfig.f d10 = this.f2816a.d();
        if (d10.f()) {
            this.f2823h.p0(d10.c().l());
            d10.a(this.f2823h.c());
            this.f2828m.h(d10.c());
            return;
        }
        this.f2823h.m0();
        this.f2828m.h(this.f2823h.c());
    }

    /* access modifiers changed from: package-private */
    public void K(boolean z10) {
        boolean z11 = this.f2820e == InternalState.CLOSING || this.f2820e == InternalState.RELEASING || (this.f2820e == InternalState.REOPENING && this.f2827l != 0);
        r.o(z11, "closeCamera should only be called in a CLOSING, RELEASING or REOPENING (with error) state. Current state: " + this.f2820e + " (error: " + T(this.f2827l) + ")");
        if (Build.VERSION.SDK_INT >= 29 || !W() || this.f2827l != 0) {
            z0(z10);
        } else {
            M(z10);
        }
        this.f2828m.e();
    }

    /* access modifiers changed from: package-private */
    public void O(@NonNull String str) {
        P(str, (Throwable) null);
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public SessionConfig Q(@NonNull DeferrableSurface deferrableSurface) {
        for (SessionConfig next : this.f2816a.g()) {
            if (next.k().contains(deferrableSurface)) {
                return next;
            }
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    public void R() {
        r.n(this.f2820e == InternalState.RELEASING || this.f2820e == InternalState.CLOSING);
        r.n(this.f2832q.isEmpty());
        this.f2826k = null;
        if (this.f2820e == InternalState.CLOSING) {
            A0(InternalState.INITIALIZED);
            return;
        }
        this.f2817b.h(this.f2833r);
        A0(InternalState.RELEASED);
        CallbackToFutureAdapter.a<Void> aVar = this.f2831p;
        if (aVar != null) {
            aVar.c(null);
            this.f2831p = null;
        }
    }

    @RestrictTo({RestrictTo.Scope.TESTS})
    public d S() {
        return this.f2833r;
    }

    /* access modifiers changed from: package-private */
    public boolean X() {
        return this.f2832q.isEmpty() && this.f2835t.isEmpty();
    }

    /* access modifiers changed from: package-private */
    @RestrictTo({RestrictTo.Scope.TESTS})
    public boolean Y(@NonNull UseCase useCase) {
        try {
            return ((Boolean) CallbackToFutureAdapter.a(new q0(this, V(useCase))).get()).booleanValue();
        } catch (InterruptedException | ExecutionException e10) {
            throw new RuntimeException("Unable to check if use case is attached.", e10);
        }
    }

    public void a(@NonNull UseCase useCase) {
        r.l(useCase);
        this.f2818c.execute(new m0(this, V(useCase), useCase.o(), useCase.g()));
    }

    @NonNull
    public CameraConfig c() {
        return this.f2840y;
    }

    public void close() {
        this.f2818c.execute(new d0(this));
    }

    public void e(@Nullable CameraConfig cameraConfig) {
        if (cameraConfig == null) {
            cameraConfig = u.a();
        }
        d2 e02 = cameraConfig.e0((d2) null);
        this.f2840y = cameraConfig;
        synchronized (this.f2841z) {
            this.A = e02;
        }
    }

    @NonNull
    public u1<CameraInternal.State> f() {
        return this.f2821f;
    }

    public void h(@NonNull UseCase useCase) {
        r.l(useCase);
        this.f2818c.execute(new p0(this, V(useCase), useCase.o(), useCase.g()));
    }

    @NonNull
    public CameraControlInternal i() {
        return this.f2823h;
    }

    public void j(boolean z10) {
        this.f2818c.execute(new i0(this, z10));
    }

    public void k(@NonNull Collection<UseCase> collection) {
        ArrayList arrayList = new ArrayList(collection);
        if (!arrayList.isEmpty()) {
            this.f2823h.V();
            p0(new ArrayList(arrayList));
            try {
                this.f2818c.execute(new e0(this, new ArrayList(E0(arrayList))));
            } catch (RejectedExecutionException e10) {
                P("Unable to attach use cases.", e10);
                this.f2823h.D();
            }
        }
    }

    public void l(@NonNull Collection<UseCase> collection) {
        ArrayList arrayList = new ArrayList(collection);
        if (!arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList(E0(arrayList));
            q0(new ArrayList(arrayList));
            this.f2818c.execute(new c0(this, arrayList2));
        }
    }

    @NonNull
    public b0 m() {
        return this.f2825j;
    }

    public void n(@NonNull UseCase useCase) {
        r.l(useCase);
        this.f2818c.execute(new h0(this, V(useCase), useCase.o(), useCase.g()));
    }

    public void open() {
        this.f2818c.execute(new b0(this));
    }

    public void p(@NonNull UseCase useCase) {
        r.l(useCase);
        this.f2818c.execute(new a0(this, V(useCase)));
    }

    @NonNull
    public e3.a<Void> release() {
        return CallbackToFutureAdapter.a(new l0(this));
    }

    /* access modifiers changed from: package-private */
    @OptIn(markerClass = {ExperimentalCamera2Interop.class})
    public void s0() {
        r.n(this.f2820e == InternalState.OPENED);
        SessionConfig.f f10 = this.f2816a.f();
        if (!f10.f()) {
            O("Unable to create capture session due to conflicting configurations");
            return;
        }
        Config d10 = f10.c().d();
        Config.a<Long> aVar = androidx.camera.camera2.impl.b.H;
        if (!d10.d(aVar)) {
            f10.b(aVar, Long.valueOf(i3.a(this.f2816a.h(), this.f2816a.g())));
        }
        androidx.camera.core.impl.utils.futures.f.b(this.f2828m.i(f10.c(), (CameraDevice) r.l(this.f2826k), this.f2838w.a()), new b(), this.f2818c);
    }

    @NonNull
    public String toString() {
        return String.format(Locale.US, "Camera@%x[id=%s]", new Object[]{Integer.valueOf(hashCode()), this.f2825j.b()});
    }

    /* access modifiers changed from: package-private */
    public void u0(@NonNull SessionConfig sessionConfig) {
        ScheduledExecutorService e10 = androidx.camera.core.impl.utils.executor.a.e();
        List<SessionConfig.c> c10 = sessionConfig.c();
        if (!c10.isEmpty()) {
            P("Posting surface closed", new Throwable());
            e10.execute(new n0(c10.get(0), sessionConfig));
        }
    }

    /* access modifiers changed from: package-private */
    /* renamed from: w0 */
    public void b0(@NonNull CaptureSession captureSession, @NonNull DeferrableSurface deferrableSurface, @NonNull Runnable runnable) {
        this.f2835t.remove(captureSession);
        e3.a<Void> x02 = x0(captureSession, false);
        deferrableSurface.c();
        androidx.camera.core.impl.utils.futures.f.n(Arrays.asList(new e3.a[]{x02, deferrableSurface.i()})).addListener(runnable, androidx.camera.core.impl.utils.executor.a.a());
    }

    /* access modifiers changed from: package-private */
    public e3.a<Void> x0(@NonNull d2 d2Var, boolean z10) {
        d2Var.close();
        e3.a<Void> f10 = d2Var.f(z10);
        O("Releasing session in state " + this.f2820e.name());
        this.f2832q.put(d2Var, f10);
        androidx.camera.core.impl.utils.futures.f.b(f10, new a(d2Var), androidx.camera.core.impl.utils.executor.a.a());
        return f10;
    }

    /* access modifiers changed from: package-private */
    public void z0(boolean z10) {
        r.n(this.f2828m != null);
        O("Resetting Capture Session");
        d2 d2Var = this.f2828m;
        SessionConfig c10 = d2Var.c();
        List<j0> g10 = d2Var.g();
        d2 o02 = o0();
        this.f2828m = o02;
        o02.h(c10);
        this.f2828m.d(g10);
        x0(d2Var, z10);
    }
}
