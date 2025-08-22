package androidx.camera.core.impl;

import android.util.Log;
import android.util.Size;
import android.view.Surface;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.camera.core.impl.utils.futures.f;
import androidx.camera.core.y1;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import e3.a;
import java.util.concurrent.atomic.AtomicInteger;

@RequiresApi(21)
public abstract class DeferrableSurface {

    /* renamed from: i  reason: collision with root package name */
    public static final Size f4136i = new Size(0, 0);

    /* renamed from: j  reason: collision with root package name */
    private static final String f4137j = "DeferrableSurface";

    /* renamed from: k  reason: collision with root package name */
    private static final boolean f4138k = y1.h(f4137j);

    /* renamed from: l  reason: collision with root package name */
    private static final AtomicInteger f4139l = new AtomicInteger(0);

    /* renamed from: m  reason: collision with root package name */
    private static final AtomicInteger f4140m = new AtomicInteger(0);

    /* renamed from: a  reason: collision with root package name */
    private final Object f4141a;
    @GuardedBy("mLock")

    /* renamed from: b  reason: collision with root package name */
    private int f4142b;
    @GuardedBy("mLock")

    /* renamed from: c  reason: collision with root package name */
    private boolean f4143c;
    @GuardedBy("mLock")

    /* renamed from: d  reason: collision with root package name */
    private CallbackToFutureAdapter.a<Void> f4144d;

    /* renamed from: e  reason: collision with root package name */
    private final a<Void> f4145e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    private final Size f4146f;

    /* renamed from: g  reason: collision with root package name */
    private final int f4147g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    Class<?> f4148h;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static final class SurfaceClosedException extends Exception {
        DeferrableSurface mDeferrableSurface;

        public SurfaceClosedException(@NonNull String str, @NonNull DeferrableSurface deferrableSurface) {
            super(str);
            this.mDeferrableSurface = deferrableSurface;
        }

        @NonNull
        public DeferrableSurface getDeferrableSurface() {
            return this.mDeferrableSurface;
        }
    }

    public static final class SurfaceUnavailableException extends Exception {
        public SurfaceUnavailableException(@NonNull String str) {
            super(str);
        }
    }

    public DeferrableSurface() {
        this(f4136i, 0);
    }

    public DeferrableSurface(@NonNull Size size, int i10) {
        this.f4141a = new Object();
        this.f4142b = 0;
        this.f4143c = false;
        this.f4146f = size;
        this.f4147g = i10;
        a<Void> a10 = CallbackToFutureAdapter.a(new p0(this));
        this.f4145e = a10;
        if (y1.h(f4137j)) {
            n("Surface created", f4140m.incrementAndGet(), f4139l.get());
            a10.addListener(new q0(this, Log.getStackTraceString(new Exception())), androidx.camera.core.impl.utils.executor.a.a());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object l(CallbackToFutureAdapter.a aVar) throws Exception {
        synchronized (this.f4141a) {
            this.f4144d = aVar;
        }
        return "DeferrableSurface-termination(" + this + ")";
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m(String str) {
        try {
            this.f4145e.get();
            n("Surface terminated", f4140m.decrementAndGet(), f4139l.get());
        } catch (Exception e10) {
            y1.c(f4137j, "Unexpected surface termination for " + this + "\nStack Trace:\n" + str);
            synchronized (this.f4141a) {
                throw new IllegalArgumentException(String.format("DeferrableSurface %s [closed: %b, use_count: %s] terminated with unexpected exception.", new Object[]{this, Boolean.valueOf(this.f4143c), Integer.valueOf(this.f4142b)}), e10);
            }
        }
    }

    private void n(@NonNull String str, int i10, int i11) {
        if (!f4138k && y1.h(f4137j)) {
            y1.a(f4137j, "DeferrableSurface usage statistics may be inaccurate since debug logging was not enabled at static initialization time. App restart may be required to enable accurate usage statistics.");
        }
        y1.a(f4137j, str + "[total_surfaces=" + i10 + ", used_surfaces=" + i11 + "](" + this + "}");
    }

    public void c() {
        CallbackToFutureAdapter.a<Void> aVar;
        synchronized (this.f4141a) {
            if (!this.f4143c) {
                this.f4143c = true;
                if (this.f4142b == 0) {
                    aVar = this.f4144d;
                    this.f4144d = null;
                } else {
                    aVar = null;
                }
                if (y1.h(f4137j)) {
                    y1.a(f4137j, "surface closed,  useCount=" + this.f4142b + " closed=true " + this);
                }
            } else {
                aVar = null;
            }
        }
        if (aVar != null) {
            aVar.c(null);
        }
    }

    public void d() {
        CallbackToFutureAdapter.a<Void> aVar;
        synchronized (this.f4141a) {
            int i10 = this.f4142b;
            if (i10 != 0) {
                int i11 = i10 - 1;
                this.f4142b = i11;
                if (i11 != 0 || !this.f4143c) {
                    aVar = null;
                } else {
                    aVar = this.f4144d;
                    this.f4144d = null;
                }
                if (y1.h(f4137j)) {
                    y1.a(f4137j, "use count-1,  useCount=" + this.f4142b + " closed=" + this.f4143c + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this);
                    if (this.f4142b == 0) {
                        n("Surface no longer in use", f4140m.get(), f4139l.decrementAndGet());
                    }
                }
            } else {
                throw new IllegalStateException("Decrementing use count occurs more times than incrementing");
            }
        }
        if (aVar != null) {
            aVar.c(null);
        }
    }

    @Nullable
    public Class<?> e() {
        return this.f4148h;
    }

    @NonNull
    public Size f() {
        return this.f4146f;
    }

    public int g() {
        return this.f4147g;
    }

    @NonNull
    public final a<Surface> h() {
        synchronized (this.f4141a) {
            if (this.f4143c) {
                a<Surface> f10 = f.f(new SurfaceClosedException("DeferrableSurface already closed.", this));
                return f10;
            }
            a<Surface> o10 = o();
            return o10;
        }
    }

    @NonNull
    public a<Void> i() {
        return f.j(this.f4145e);
    }

    @RestrictTo({RestrictTo.Scope.TESTS})
    public int j() {
        int i10;
        synchronized (this.f4141a) {
            i10 = this.f4142b;
        }
        return i10;
    }

    public void k() throws SurfaceClosedException {
        synchronized (this.f4141a) {
            int i10 = this.f4142b;
            if (i10 == 0) {
                if (this.f4143c) {
                    throw new SurfaceClosedException("Cannot begin use on a closed surface.", this);
                }
            }
            this.f4142b = i10 + 1;
            if (y1.h(f4137j)) {
                if (this.f4142b == 1) {
                    n("New surface in use", f4140m.get(), f4139l.incrementAndGet());
                }
                y1.a(f4137j, "use count+1, useCount=" + this.f4142b + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this);
            }
        }
    }

    /* access modifiers changed from: protected */
    @NonNull
    public abstract a<Surface> o();

    public void p(@NonNull Class<?> cls) {
        this.f4148h = cls;
    }
}
