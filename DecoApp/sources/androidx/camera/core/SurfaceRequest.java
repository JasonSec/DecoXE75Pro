package androidx.camera.core;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.util.Range;
import android.util.Size;
import android.view.Surface;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.util.r;
import com.google.auto.value.AutoValue;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

@RequiresApi(21)
public final class SurfaceRequest {

    /* renamed from: a  reason: collision with root package name */
    private final Object f3771a;

    /* renamed from: b  reason: collision with root package name */
    private final Size f3772b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private final Range<Integer> f3773c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f3774d;

    /* renamed from: e  reason: collision with root package name */
    private final CameraInternal f3775e;

    /* renamed from: f  reason: collision with root package name */
    final e3.a<Surface> f3776f;

    /* renamed from: g  reason: collision with root package name */
    private final CallbackToFutureAdapter.a<Surface> f3777g;

    /* renamed from: h  reason: collision with root package name */
    private final e3.a<Void> f3778h;

    /* renamed from: i  reason: collision with root package name */
    private final CallbackToFutureAdapter.a<Void> f3779i;

    /* renamed from: j  reason: collision with root package name */
    private final DeferrableSurface f3780j;
    @GuardedBy("mLock")
    @Nullable

    /* renamed from: k  reason: collision with root package name */
    private e f3781k;
    @GuardedBy("mLock")
    @Nullable

    /* renamed from: l  reason: collision with root package name */
    private f f3782l;
    @GuardedBy("mLock")
    @Nullable

    /* renamed from: m  reason: collision with root package name */
    private Executor f3783m;

    private static final class RequestCancelledException extends RuntimeException {
        RequestCancelledException(@NonNull String str, @NonNull Throwable th2) {
            super(str, th2);
        }
    }

    @AutoValue
    public static abstract class Result {

        /* renamed from: a  reason: collision with root package name */
        public static final int f3784a = 0;

        /* renamed from: b  reason: collision with root package name */
        public static final int f3785b = 1;

        /* renamed from: c  reason: collision with root package name */
        public static final int f3786c = 2;

        /* renamed from: d  reason: collision with root package name */
        public static final int f3787d = 3;

        /* renamed from: e  reason: collision with root package name */
        public static final int f3788e = 4;

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        @Retention(RetentionPolicy.SOURCE)
        public @interface ResultCode {
        }

        Result() {
        }

        @NonNull
        static Result c(int i10, @NonNull Surface surface) {
            return new k(i10, surface);
        }

        public abstract int a();

        @NonNull
        public abstract Surface b();
    }

    class a implements androidx.camera.core.impl.utils.futures.c<Void> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ CallbackToFutureAdapter.a f3789a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ e3.a f3790b;

        a(CallbackToFutureAdapter.a aVar, e3.a aVar2) {
            this.f3789a = aVar;
            this.f3790b = aVar2;
        }

        public void a(@NonNull Throwable th2) {
            r.n(th2 instanceof RequestCancelledException ? this.f3790b.cancel(false) : this.f3789a.c(null));
        }

        /* renamed from: b */
        public void onSuccess(@Nullable Void voidR) {
            r.n(this.f3789a.c(null));
        }
    }

    class b extends DeferrableSurface {
        b(Size size, int i10) {
            super(size, i10);
        }

        /* access modifiers changed from: protected */
        @NonNull
        public e3.a<Surface> o() {
            return SurfaceRequest.this.f3776f;
        }
    }

    class c implements androidx.camera.core.impl.utils.futures.c<Surface> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ e3.a f3793a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ CallbackToFutureAdapter.a f3794b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String f3795c;

        c(e3.a aVar, CallbackToFutureAdapter.a aVar2, String str) {
            this.f3793a = aVar;
            this.f3794b = aVar2;
            this.f3795c = str;
        }

        public void a(@NonNull Throwable th2) {
            if (th2 instanceof CancellationException) {
                CallbackToFutureAdapter.a aVar = this.f3794b;
                r.n(aVar.f(new RequestCancelledException(this.f3795c + " cancelled.", th2)));
                return;
            }
            this.f3794b.c(null);
        }

        /* renamed from: b */
        public void onSuccess(@Nullable Surface surface) {
            androidx.camera.core.impl.utils.futures.f.k(this.f3793a, this.f3794b);
        }
    }

    class d implements androidx.camera.core.impl.utils.futures.c<Void> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ androidx.core.util.d f3797a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Surface f3798b;

        d(androidx.core.util.d dVar, Surface surface) {
            this.f3797a = dVar;
            this.f3798b = surface;
        }

        public void a(@NonNull Throwable th2) {
            r.o(th2 instanceof RequestCancelledException, "Camera surface session should only fail with request cancellation. Instead failed due to:\n" + th2);
            this.f3797a.accept(Result.c(1, this.f3798b));
        }

        /* renamed from: b */
        public void onSuccess(@Nullable Void voidR) {
            this.f3797a.accept(Result.c(0, this.f3798b));
        }
    }

    @AutoValue
    public static abstract class e {
        e() {
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public static e d(@NonNull Rect rect, int i10, int i11) {
            return new l(rect, i10, i11);
        }

        @NonNull
        public abstract Rect a();

        public abstract int b();

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public abstract int c();
    }

    public interface f {
        void a(@NonNull e eVar);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public SurfaceRequest(@NonNull Size size, @NonNull CameraInternal cameraInternal, boolean z10) {
        this(size, cameraInternal, z10, (Range<Integer>) null);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public SurfaceRequest(@NonNull Size size, @NonNull CameraInternal cameraInternal, boolean z10, @Nullable Range<Integer> range) {
        this.f3771a = new Object();
        this.f3772b = size;
        this.f3775e = cameraInternal;
        this.f3774d = z10;
        this.f3773c = range;
        String str = "SurfaceRequest[size: " + size + ", id: " + hashCode() + "]";
        AtomicReference atomicReference = new AtomicReference((Object) null);
        e3.a a10 = CallbackToFutureAdapter.a(new d3(atomicReference, str));
        CallbackToFutureAdapter.a<Void> aVar = (CallbackToFutureAdapter.a) r.l((CallbackToFutureAdapter.a) atomicReference.get());
        this.f3779i = aVar;
        AtomicReference atomicReference2 = new AtomicReference((Object) null);
        e3.a<Void> a11 = CallbackToFutureAdapter.a(new e3(atomicReference2, str));
        this.f3778h = a11;
        androidx.camera.core.impl.utils.futures.f.b(a11, new a(aVar, a10), androidx.camera.core.impl.utils.executor.a.a());
        AtomicReference atomicReference3 = new AtomicReference((Object) null);
        e3.a<Surface> a12 = CallbackToFutureAdapter.a(new f3(atomicReference3, str));
        this.f3776f = a12;
        this.f3777g = (CallbackToFutureAdapter.a) r.l((CallbackToFutureAdapter.a) atomicReference3.get());
        b bVar = new b(size, 34);
        this.f3780j = bVar;
        e3.a<Void> i10 = bVar.i();
        androidx.camera.core.impl.utils.futures.f.b(a12, new c(i10, (CallbackToFutureAdapter.a) r.l((CallbackToFutureAdapter.a) atomicReference2.get()), str), androidx.camera.core.impl.utils.executor.a.a());
        i10.addListener(new g3(this), androidx.camera.core.impl.utils.executor.a.a());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s() {
        this.f3776f.cancel(true);
    }

    public boolean A() {
        return this.f3777g.f(new DeferrableSurface.SurfaceUnavailableException("Surface request will not complete."));
    }

    @SuppressLint({"PairedRegistration"})
    public void i(@NonNull Executor executor, @NonNull Runnable runnable) {
        this.f3779i.a(runnable, executor);
    }

    public void j() {
        synchronized (this.f3771a) {
            this.f3782l = null;
            this.f3783m = null;
        }
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public CameraInternal k() {
        return this.f3775e;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public DeferrableSurface l() {
        return this.f3780j;
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public Range<Integer> m() {
        return this.f3773c;
    }

    @NonNull
    public Size n() {
        return this.f3772b;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public boolean o() {
        return this.f3774d;
    }

    public void x(@NonNull Surface surface, @NonNull Executor executor, @NonNull androidx.core.util.d<Result> dVar) {
        if (this.f3777g.c(surface) || this.f3776f.isCancelled()) {
            androidx.camera.core.impl.utils.futures.f.b(this.f3778h, new d(dVar, surface), executor);
            return;
        }
        r.n(this.f3776f.isDone());
        try {
            this.f3776f.get();
            executor.execute(new h3(dVar, surface));
        } catch (InterruptedException | ExecutionException unused) {
            executor.execute(new i3(dVar, surface));
        }
    }

    public void y(@NonNull Executor executor, @NonNull f fVar) {
        e eVar;
        synchronized (this.f3771a) {
            this.f3782l = fVar;
            this.f3783m = executor;
            eVar = this.f3781k;
        }
        if (eVar != null) {
            executor.execute(new j3(fVar, eVar));
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void z(@NonNull e eVar) {
        f fVar;
        Executor executor;
        synchronized (this.f3771a) {
            this.f3781k = eVar;
            fVar = this.f3782l;
            executor = this.f3783m;
        }
        if (fVar != null && executor != null) {
            executor.execute(new k3(fVar, eVar));
        }
    }
}
