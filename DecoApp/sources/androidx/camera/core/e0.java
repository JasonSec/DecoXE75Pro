package androidx.camera.core;

import android.media.ImageReader;
import android.util.Size;
import android.view.Surface;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.e1;
import androidx.camera.core.impl.f1;
import androidx.camera.core.impl.k0;
import androidx.camera.core.impl.utils.futures.f;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.util.r;
import e3.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

@RequiresApi(21)
class e0 implements k0 {

    /* renamed from: m  reason: collision with root package name */
    private static final String f3935m = "CaptureProcessorPipeline";
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final k0 f3936a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final k0 f3937b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    private final a<List<Void>> f3938c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    final Executor f3939d;

    /* renamed from: e  reason: collision with root package name */
    private final int f3940e;

    /* renamed from: f  reason: collision with root package name */
    private f1 f3941f = null;

    /* renamed from: g  reason: collision with root package name */
    private m1 f3942g = null;

    /* renamed from: h  reason: collision with root package name */
    private final Object f3943h = new Object();
    @GuardedBy("mLock")

    /* renamed from: i  reason: collision with root package name */
    private boolean f3944i = false;
    @GuardedBy("mLock")

    /* renamed from: j  reason: collision with root package name */
    private boolean f3945j = false;
    @GuardedBy("mLock")

    /* renamed from: k  reason: collision with root package name */
    CallbackToFutureAdapter.a<Void> f3946k;
    @GuardedBy("mLock")

    /* renamed from: l  reason: collision with root package name */
    private a<Void> f3947l;

    e0(@NonNull k0 k0Var, int i10, @NonNull k0 k0Var2, @NonNull Executor executor) {
        this.f3936a = k0Var;
        this.f3937b = k0Var2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(k0Var.b());
        arrayList.add(k0Var2.b());
        this.f3938c = f.c(arrayList);
        this.f3939d = executor;
        this.f3940e = i10;
    }

    private void j() {
        boolean z10;
        boolean z11;
        CallbackToFutureAdapter.a<Void> aVar;
        synchronized (this.f3943h) {
            z10 = this.f3944i;
            z11 = this.f3945j;
            aVar = this.f3946k;
            if (z10 && !z11) {
                this.f3941f.close();
            }
        }
        if (z10 && !z11 && aVar != null) {
            this.f3938c.addListener(new d0(aVar), androidx.camera.core.impl.utils.executor.a.a());
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Void l(List list) {
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object m(CallbackToFutureAdapter.a aVar) throws Exception {
        synchronized (this.f3943h) {
            this.f3946k = aVar;
        }
        return "CaptureProcessorPipeline-close";
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o(f1 f1Var) {
        q1 h10 = f1Var.h();
        try {
            this.f3939d.execute(new c0(this, h10));
        } catch (RejectedExecutionException unused) {
            y1.c(f3935m, "The executor for post-processing might have been shutting down or terminated!");
            h10.close();
        }
    }

    public void a(@NonNull Surface surface, int i10) {
        this.f3937b.a(surface, i10);
    }

    @NonNull
    public a<Void> b() {
        a<Void> aVar;
        synchronized (this.f3943h) {
            if (!this.f3944i || this.f3945j) {
                if (this.f3947l == null) {
                    this.f3947l = CallbackToFutureAdapter.a(new b0(this));
                }
                aVar = f.j(this.f3947l);
            } else {
                aVar = f.o(this.f3938c, new a0(), androidx.camera.core.impl.utils.executor.a.a());
            }
        }
        return aVar;
    }

    public void c(@NonNull Size size) {
        d dVar = new d(ImageReader.newInstance(size.getWidth(), size.getHeight(), 35, this.f3940e));
        this.f3941f = dVar;
        this.f3936a.a(dVar.c(), 35);
        this.f3936a.c(size);
        this.f3937b.c(size);
        this.f3941f.g(new z(this), androidx.camera.core.impl.utils.executor.a.a());
    }

    public void close() {
        synchronized (this.f3943h) {
            if (!this.f3944i) {
                this.f3944i = true;
                this.f3936a.close();
                this.f3937b.close();
                j();
            }
        }
    }

    public void e(@NonNull e1 e1Var) {
        synchronized (this.f3943h) {
            if (!this.f3944i) {
                this.f3945j = true;
                a<q1> b10 = e1Var.b(e1Var.a().get(0).intValue());
                r.a(b10.isDone());
                try {
                    this.f3942g = b10.get().e3();
                    this.f3936a.e(e1Var);
                } catch (InterruptedException | ExecutionException unused) {
                    throw new IllegalArgumentException("Can not successfully extract ImageProxy from the ImageProxyBundle.");
                }
            }
        }
    }

    /* access modifiers changed from: package-private */
    /* renamed from: p */
    public void n(q1 q1Var) {
        boolean z10;
        synchronized (this.f3943h) {
            z10 = this.f3944i;
        }
        if (!z10) {
            Size size = new Size(q1Var.getWidth(), q1Var.getHeight());
            r.l(this.f3942g);
            String next = this.f3942g.b().e().iterator().next();
            int intValue = ((Integer) this.f3942g.b().d(next)).intValue();
            y2 y2Var = new y2(q1Var, size, this.f3942g);
            this.f3942g = null;
            z2 z2Var = new z2(Collections.singletonList(Integer.valueOf(intValue)), next);
            z2Var.c(y2Var);
            try {
                this.f3937b.e(z2Var);
            } catch (Exception e10) {
                y1.c(f3935m, "Post processing image failed! " + e10.getMessage());
            }
        }
        synchronized (this.f3943h) {
            this.f3945j = false;
        }
        j();
    }
}
