package androidx.camera.lifecycle;

import android.content.Context;
import androidx.annotation.GuardedBy;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.camera.core.CameraEffect;
import androidx.camera.core.CameraInfo;
import androidx.camera.core.CameraInfoUnavailableException;
import androidx.camera.core.CameraSelector;
import androidx.camera.core.CameraX;
import androidx.camera.core.UseCase;
import androidx.camera.core.ViewPort;
import androidx.camera.core.impl.CameraConfig;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.utils.futures.c;
import androidx.camera.core.impl.utils.futures.d;
import androidx.camera.core.impl.utils.futures.f;
import androidx.camera.core.impl.utils.l;
import androidx.camera.core.impl.utils.t;
import androidx.camera.core.impl.x0;
import androidx.camera.core.internal.CameraUseCaseAdapter;
import androidx.camera.core.l3;
import androidx.camera.core.m;
import androidx.camera.core.p;
import androidx.camera.core.w;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.util.r;
import androidx.lifecycle.x;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

@RequiresApi(21)
public final class g implements b {

    /* renamed from: h  reason: collision with root package name */
    private static final g f5143h = new g();

    /* renamed from: a  reason: collision with root package name */
    private final Object f5144a = new Object();
    @GuardedBy("mLock")

    /* renamed from: b  reason: collision with root package name */
    private w.b f5145b = null;
    @GuardedBy("mLock")

    /* renamed from: c  reason: collision with root package name */
    private e3.a<CameraX> f5146c;
    @GuardedBy("mLock")

    /* renamed from: d  reason: collision with root package name */
    private e3.a<Void> f5147d = f.h(null);

    /* renamed from: e  reason: collision with root package name */
    private final LifecycleCameraRepository f5148e = new LifecycleCameraRepository();

    /* renamed from: f  reason: collision with root package name */
    private CameraX f5149f;

    /* renamed from: g  reason: collision with root package name */
    private Context f5150g;

    class a implements c<Void> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ CallbackToFutureAdapter.a f5151a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ CameraX f5152b;

        a(CallbackToFutureAdapter.a aVar, CameraX cameraX) {
            this.f5151a = aVar;
            this.f5152b = cameraX;
        }

        public void a(@NonNull Throwable th2) {
            this.f5151a.f(th2);
        }

        /* renamed from: b */
        public void onSuccess(@Nullable Void voidR) {
            this.f5151a.c(this.f5152b);
        }
    }

    private g() {
    }

    @ExperimentalCameraProviderConfiguration
    public static void m(@NonNull w wVar) {
        f5143h.n(wVar);
    }

    private void n(@NonNull w wVar) {
        synchronized (this.f5144a) {
            r.l(wVar);
            r.o(this.f5145b == null, "CameraX has already been configured. To use a different configuration, shutdown() must be called.");
            this.f5145b = new d(wVar);
        }
    }

    @NonNull
    public static e3.a<g> o(@NonNull Context context) {
        r.l(context);
        return f.o(f5143h.p(context), new e(context), androidx.camera.core.impl.utils.executor.a.a());
    }

    private e3.a<CameraX> p(@NonNull Context context) {
        synchronized (this.f5144a) {
            e3.a<CameraX> aVar = this.f5146c;
            if (aVar != null) {
                return aVar;
            }
            e3.a<CameraX> a10 = CallbackToFutureAdapter.a(new f(this, new CameraX(context, this.f5145b)));
            this.f5146c = a10;
            return a10;
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ w q(w wVar) {
        return wVar;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ g r(Context context, CameraX cameraX) {
        g gVar = f5143h;
        gVar.u(cameraX);
        gVar.v(l.a(context));
        return gVar;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object t(CameraX cameraX, CallbackToFutureAdapter.a aVar) throws Exception {
        synchronized (this.f5144a) {
            f.b(d.b(this.f5147d).f(new c(cameraX), androidx.camera.core.impl.utils.executor.a.a()), new a(aVar, cameraX), androidx.camera.core.impl.utils.executor.a.a());
        }
        return "ProcessCameraProvider-initializeCameraX";
    }

    private void u(CameraX cameraX) {
        this.f5149f = cameraX;
    }

    private void v(Context context) {
        this.f5150g = context;
    }

    @MainThread
    public void a() {
        t.b();
        this.f5148e.m();
    }

    public boolean b(@NonNull UseCase useCase) {
        for (LifecycleCamera t10 : this.f5148e.f()) {
            if (t10.t(useCase)) {
                return true;
            }
        }
        return false;
    }

    public boolean c(@NonNull CameraSelector cameraSelector) throws CameraInfoUnavailableException {
        try {
            cameraSelector.e(this.f5149f.i().f());
            return true;
        } catch (IllegalArgumentException unused) {
            return false;
        }
    }

    @NonNull
    public List<CameraInfo> d() {
        ArrayList arrayList = new ArrayList();
        for (CameraInternal d10 : this.f5149f.i().f()) {
            arrayList.add(d10.d());
        }
        return arrayList;
    }

    @MainThread
    public void e(@NonNull UseCase... useCaseArr) {
        t.b();
        this.f5148e.l(Arrays.asList(useCaseArr));
    }

    @MainThread
    @NonNull
    public m j(@NonNull x xVar, @NonNull CameraSelector cameraSelector, @NonNull l3 l3Var) {
        return k(xVar, cameraSelector, l3Var.c(), l3Var.a(), (UseCase[]) l3Var.b().toArray(new UseCase[0]));
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public m k(@NonNull x xVar, @NonNull CameraSelector cameraSelector, @Nullable ViewPort viewPort, @NonNull List<CameraEffect> list, @NonNull UseCase... useCaseArr) {
        CameraConfig cameraConfig;
        CameraConfig a10;
        x xVar2 = xVar;
        UseCase[] useCaseArr2 = useCaseArr;
        t.b();
        CameraSelector.a c10 = CameraSelector.a.c(cameraSelector);
        int length = useCaseArr2.length;
        int i10 = 0;
        while (true) {
            cameraConfig = null;
            if (i10 >= length) {
                break;
            }
            CameraSelector b02 = useCaseArr2[i10].g().b0((CameraSelector) null);
            if (b02 != null) {
                Iterator<p> it2 = b02.c().iterator();
                while (it2.hasNext()) {
                    c10.a(it2.next());
                }
            }
            i10++;
        }
        LinkedHashSet<CameraInternal> a11 = c10.b().a(this.f5149f.i().f());
        if (!a11.isEmpty()) {
            LifecycleCamera d10 = this.f5148e.d(xVar, CameraUseCaseAdapter.y(a11));
            Collection<LifecycleCamera> f10 = this.f5148e.f();
            for (UseCase useCase : useCaseArr2) {
                for (LifecycleCamera next : f10) {
                    if (next.t(useCase) && next != d10) {
                        throw new IllegalStateException(String.format("Use case %s already bound to a different lifecycle.", new Object[]{useCase}));
                    }
                }
            }
            if (d10 == null) {
                d10 = this.f5148e.c(xVar, new CameraUseCaseAdapter(a11, this.f5149f.g(), this.f5149f.k()));
            }
            Iterator<p> it3 = cameraSelector.c().iterator();
            while (it3.hasNext()) {
                p next2 = it3.next();
                if (!(next2.a() == p.f4708a || (a10 = x0.b(next2.a()).a(d10.d(), this.f5150g)) == null)) {
                    if (cameraConfig == null) {
                        cameraConfig = a10;
                    } else {
                        throw new IllegalArgumentException("Cannot apply multiple extended camera configs at the same time.");
                    }
                }
            }
            d10.e(cameraConfig);
            if (useCaseArr2.length == 0) {
                return d10;
            }
            this.f5148e.a(d10, viewPort, list, Arrays.asList(useCaseArr));
            return d10;
        }
        throw new IllegalArgumentException("Provided camera selector unable to resolve a camera for the given use case");
    }

    @MainThread
    @NonNull
    public m l(@NonNull x xVar, @NonNull CameraSelector cameraSelector, @NonNull UseCase... useCaseArr) {
        return k(xVar, cameraSelector, (ViewPort) null, Collections.emptyList(), useCaseArr);
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.TESTS})
    public e3.a<Void> w() {
        this.f5148e.b();
        CameraX cameraX = this.f5149f;
        e3.a<Void> w10 = cameraX != null ? cameraX.w() : f.h(null);
        synchronized (this.f5144a) {
            this.f5145b = null;
            this.f5146c = null;
            this.f5147d = w10;
        }
        this.f5149f = null;
        this.f5150g = null;
        return w10;
    }
}
