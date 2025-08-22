package androidx.camera.core;

import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.util.SparseArray;
import androidx.annotation.GuardedBy;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.camera.core.impl.CameraValidator;
import androidx.camera.core.impl.MetadataHolderService;
import androidx.camera.core.impl.UseCaseConfigFactory;
import androidx.camera.core.impl.e0;
import androidx.camera.core.impl.h0;
import androidx.camera.core.impl.utils.futures.f;
import androidx.camera.core.impl.utils.l;
import androidx.camera.core.impl.v;
import androidx.camera.core.impl.w;
import androidx.camera.core.w;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.os.j;
import androidx.core.util.r;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.Executor;

@RequiresApi(21)
@MainThread
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class CameraX {

    /* renamed from: o  reason: collision with root package name */
    private static final String f3618o = "CameraX";

    /* renamed from: p  reason: collision with root package name */
    private static final String f3619p = "retry_token";

    /* renamed from: q  reason: collision with root package name */
    private static final long f3620q = 3000;

    /* renamed from: r  reason: collision with root package name */
    private static final long f3621r = 500;

    /* renamed from: s  reason: collision with root package name */
    private static final Object f3622s = new Object();
    @GuardedBy("MIN_LOG_LEVEL_LOCK")

    /* renamed from: t  reason: collision with root package name */
    private static final SparseArray<Integer> f3623t = new SparseArray<>();

    /* renamed from: a  reason: collision with root package name */
    final e0 f3624a = new e0();

    /* renamed from: b  reason: collision with root package name */
    private final Object f3625b = new Object();

    /* renamed from: c  reason: collision with root package name */
    private final w f3626c;

    /* renamed from: d  reason: collision with root package name */
    private final Executor f3627d;

    /* renamed from: e  reason: collision with root package name */
    private final Handler f3628e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private final HandlerThread f3629f;

    /* renamed from: g  reason: collision with root package name */
    private w f3630g;

    /* renamed from: h  reason: collision with root package name */
    private v f3631h;

    /* renamed from: i  reason: collision with root package name */
    private UseCaseConfigFactory f3632i;

    /* renamed from: j  reason: collision with root package name */
    private Context f3633j;

    /* renamed from: k  reason: collision with root package name */
    private final e3.a<Void> f3634k;
    @GuardedBy("mInitializeLock")

    /* renamed from: l  reason: collision with root package name */
    private InternalInitState f3635l = InternalInitState.UNINITIALIZED;
    @GuardedBy("mInitializeLock")

    /* renamed from: m  reason: collision with root package name */
    private e3.a<Void> f3636m = f.h(null);

    /* renamed from: n  reason: collision with root package name */
    private final Integer f3637n;

    private enum InternalInitState {
        UNINITIALIZED,
        INITIALIZING,
        INITIALIZING_ERROR,
        INITIALIZED,
        SHUTDOWN
    }

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f3638a;

        /* JADX WARNING: Can't wrap try/catch for region: R(12:0|1|2|3|4|5|6|7|8|9|10|12) */
        /* JADX WARNING: Code restructure failed: missing block: B:13:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                androidx.camera.core.CameraX$InternalInitState[] r0 = androidx.camera.core.CameraX.InternalInitState.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f3638a = r0
                androidx.camera.core.CameraX$InternalInitState r1 = androidx.camera.core.CameraX.InternalInitState.UNINITIALIZED     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f3638a     // Catch:{ NoSuchFieldError -> 0x001d }
                androidx.camera.core.CameraX$InternalInitState r1 = androidx.camera.core.CameraX.InternalInitState.INITIALIZING     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f3638a     // Catch:{ NoSuchFieldError -> 0x0028 }
                androidx.camera.core.CameraX$InternalInitState r1 = androidx.camera.core.CameraX.InternalInitState.INITIALIZING_ERROR     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f3638a     // Catch:{ NoSuchFieldError -> 0x0033 }
                androidx.camera.core.CameraX$InternalInitState r1 = androidx.camera.core.CameraX.InternalInitState.INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f3638a     // Catch:{ NoSuchFieldError -> 0x003e }
                androidx.camera.core.CameraX$InternalInitState r1 = androidx.camera.core.CameraX.InternalInitState.SHUTDOWN     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.CameraX.a.<clinit>():void");
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public CameraX(@NonNull Context context, @Nullable w.b bVar) {
        if (bVar == null && (bVar = j(context)) == null) {
            throw new IllegalStateException("CameraX is not configured properly. The most likely cause is you did not include a default implementation in your build such as 'camera-camera2'.");
        }
        this.f3626c = bVar.getCameraXConfig();
        Executor h02 = this.f3626c.h0((Executor) null);
        Handler l02 = this.f3626c.l0((Handler) null);
        this.f3627d = h02 == null ? new o() : h02;
        if (l02 == null) {
            HandlerThread handlerThread = new HandlerThread("CameraX-scheduler", 10);
            this.f3629f = handlerThread;
            handlerThread.start();
            this.f3628e = j.a(handlerThread.getLooper());
        } else {
            this.f3629f = null;
            this.f3628e = l02;
        }
        Integer num = (Integer) this.f3626c.i(w.K, null);
        this.f3637n = num;
        m(num);
        this.f3634k = o(context);
    }

    private static void f(@Nullable Integer num) {
        synchronized (f3622s) {
            if (num != null) {
                SparseArray<Integer> sparseArray = f3623t;
                int intValue = sparseArray.get(num.intValue()).intValue() - 1;
                if (intValue == 0) {
                    sparseArray.remove(num.intValue());
                } else {
                    sparseArray.put(num.intValue(), Integer.valueOf(intValue));
                }
                y();
            }
        }
    }

    @Nullable
    private static w.b j(@NonNull Context context) {
        Application b10 = l.b(context);
        if (b10 instanceof w.b) {
            return (w.b) b10;
        }
        try {
            Context a10 = l.a(context);
            Bundle bundle = a10.getPackageManager().getServiceInfo(new ComponentName(a10, MetadataHolderService.class), 640).metaData;
            String string = bundle != null ? bundle.getString("androidx.camera.core.impl.MetadataHolderService.DEFAULT_CONFIG_PROVIDER") : null;
            if (string != null) {
                return (w.b) Class.forName(string).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
            }
            y1.c(f3618o, "No default CameraXConfig.Provider specified in meta-data. The most likely cause is you did not include a default implementation in your build such as 'camera-camera2'.");
            return null;
        } catch (PackageManager.NameNotFoundException | ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | NullPointerException | InvocationTargetException e10) {
            y1.d(f3618o, "Failed to retrieve default CameraXConfig.Provider from meta-data", e10);
            return null;
        }
    }

    private static void m(@Nullable Integer num) {
        synchronized (f3622s) {
            if (num != null) {
                r.g(num.intValue(), 3, 6, "minLogLevel");
                SparseArray<Integer> sparseArray = f3623t;
                int i10 = 1;
                if (sparseArray.get(num.intValue()) != null) {
                    i10 = 1 + sparseArray.get(num.intValue()).intValue();
                }
                sparseArray.put(num.intValue(), Integer.valueOf(i10));
                y();
            }
        }
    }

    private void n(@NonNull Executor executor, long j10, @NonNull Context context, @NonNull CallbackToFutureAdapter.a<Void> aVar) {
        executor.execute(new u(this, context, executor, aVar, j10));
    }

    private e3.a<Void> o(@NonNull Context context) {
        e3.a<Void> a10;
        synchronized (this.f3625b) {
            r.o(this.f3635l == InternalInitState.UNINITIALIZED, "CameraX.initInternal() should only be called once per instance");
            this.f3635l = InternalInitState.INITIALIZING;
            a10 = CallbackToFutureAdapter.a(new v(this, context));
        }
        return a10;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q(Executor executor, long j10, CallbackToFutureAdapter.a aVar) {
        n(executor, j10, this.f3633j, aVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r(Context context, Executor executor, CallbackToFutureAdapter.a aVar, long j10) {
        try {
            Application b10 = l.b(context);
            this.f3633j = b10;
            if (b10 == null) {
                this.f3633j = l.a(context);
            }
            w.a i02 = this.f3626c.i0((w.a) null);
            if (i02 != null) {
                h0 a10 = h0.a(this.f3627d, this.f3628e);
                CameraSelector g02 = this.f3626c.g0((CameraSelector) null);
                this.f3630g = i02.a(this.f3633j, a10, g02);
                v.a j02 = this.f3626c.j0((v.a) null);
                if (j02 != null) {
                    this.f3631h = j02.a(this.f3633j, this.f3630g.a(), this.f3630g.c());
                    UseCaseConfigFactory.b m02 = this.f3626c.m0((UseCaseConfigFactory.b) null);
                    if (m02 != null) {
                        this.f3632i = m02.a(this.f3633j);
                        if (executor instanceof o) {
                            ((o) executor).d(this.f3630g);
                        }
                        this.f3624a.g(this.f3630g);
                        CameraValidator.a(this.f3633j, this.f3624a, g02);
                        v();
                        aVar.c(null);
                        return;
                    }
                    throw new InitializationException((Throwable) new IllegalArgumentException("Invalid app configuration provided. Missing UseCaseConfigFactory."));
                }
                throw new InitializationException((Throwable) new IllegalArgumentException("Invalid app configuration provided. Missing CameraDeviceSurfaceManager."));
            }
            throw new InitializationException((Throwable) new IllegalArgumentException("Invalid app configuration provided. Missing CameraFactory."));
        } catch (InitializationException | CameraValidator.CameraIdListIncorrectException | RuntimeException e10) {
            if (SystemClock.elapsedRealtime() - j10 < 2500) {
                y1.q(f3618o, "Retry init. Start time " + j10 + " current time " + SystemClock.elapsedRealtime(), e10);
                j.d(this.f3628e, new s(this, executor, j10, aVar), f3619p, 500);
                return;
            }
            synchronized (this.f3625b) {
                this.f3635l = InternalInitState.INITIALIZING_ERROR;
                if (e10 instanceof CameraValidator.CameraIdListIncorrectException) {
                    y1.c(f3618o, "The device might underreport the amount of the cameras. Finish the initialize task since we are already reaching the maximum number of retries.");
                    aVar.c(null);
                } else if (e10 instanceof InitializationException) {
                    aVar.f(e10);
                } else {
                    aVar.f(new InitializationException(e10));
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object s(Context context, CallbackToFutureAdapter.a aVar) throws Exception {
        n(this.f3627d, SystemClock.elapsedRealtime(), context, aVar);
        return "CameraX initInternal";
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t(CallbackToFutureAdapter.a aVar) {
        if (this.f3629f != null) {
            Executor executor = this.f3627d;
            if (executor instanceof o) {
                ((o) executor).c();
            }
            this.f3629f.quit();
        }
        aVar.c(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object u(CallbackToFutureAdapter.a aVar) throws Exception {
        this.f3624a.c().addListener(new t(this, aVar), this.f3627d);
        return "CameraX shutdownInternal";
    }

    private void v() {
        synchronized (this.f3625b) {
            this.f3635l = InternalInitState.INITIALIZED;
        }
    }

    @NonNull
    private e3.a<Void> x() {
        synchronized (this.f3625b) {
            this.f3628e.removeCallbacksAndMessages(f3619p);
            int i10 = a.f3638a[this.f3635l.ordinal()];
            if (i10 == 1) {
                this.f3635l = InternalInitState.SHUTDOWN;
                e3.a<Void> h10 = f.h(null);
                return h10;
            } else if (i10 != 2) {
                if (i10 == 3 || i10 == 4) {
                    this.f3635l = InternalInitState.SHUTDOWN;
                    f(this.f3637n);
                    this.f3636m = CallbackToFutureAdapter.a(new r(this));
                }
                e3.a<Void> aVar = this.f3636m;
                return aVar;
            } else {
                throw new IllegalStateException("CameraX could not be shutdown when it is initializing.");
            }
        }
    }

    @GuardedBy("MIN_LOG_LEVEL_LOCK")
    private static void y() {
        SparseArray<Integer> sparseArray = f3623t;
        if (sparseArray.size() == 0) {
            y1.m();
            return;
        }
        int i10 = 3;
        if (sparseArray.get(3) == null) {
            i10 = 4;
            if (sparseArray.get(4) == null) {
                i10 = 5;
                if (sparseArray.get(5) == null) {
                    i10 = 6;
                    if (sparseArray.get(6) == null) {
                        return;
                    }
                }
            }
        }
        y1.n(i10);
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public v g() {
        v vVar = this.f3631h;
        if (vVar != null) {
            return vVar;
        }
        throw new IllegalStateException("CameraX not initialized yet.");
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public androidx.camera.core.impl.w h() {
        androidx.camera.core.impl.w wVar = this.f3630g;
        if (wVar != null) {
            return wVar;
        }
        throw new IllegalStateException("CameraX not initialized yet.");
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public e0 i() {
        return this.f3624a;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public UseCaseConfigFactory k() {
        UseCaseConfigFactory useCaseConfigFactory = this.f3632i;
        if (useCaseConfigFactory != null) {
            return useCaseConfigFactory;
        }
        throw new IllegalStateException("CameraX not initialized yet.");
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public e3.a<Void> l() {
        return this.f3634k;
    }

    /* access modifiers changed from: package-private */
    public boolean p() {
        boolean z10;
        synchronized (this.f3625b) {
            z10 = this.f3635l == InternalInitState.INITIALIZED;
        }
        return z10;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public e3.a<Void> w() {
        return x();
    }
}
