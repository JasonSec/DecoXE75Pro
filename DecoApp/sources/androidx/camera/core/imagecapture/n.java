package androidx.camera.core.imagecapture;

import android.util.Size;
import android.view.Surface;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import androidx.camera.core.b2;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.f1;
import androidx.camera.core.impl.g1;
import androidx.camera.core.impl.o;
import androidx.camera.core.impl.utils.t;
import androidx.camera.core.j0;
import androidx.camera.core.processing.l;
import androidx.camera.core.processing.q;
import androidx.camera.core.q1;
import androidx.camera.core.x2;
import androidx.core.util.r;
import com.google.auto.value.AutoValue;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

@RequiresApi(api = 21)
class n implements q<a, b> {
    @VisibleForTesting

    /* renamed from: g  reason: collision with root package name */
    static final int f4080g = 4;
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final Set<Integer> f4081a = new HashSet();

    /* renamed from: b  reason: collision with root package name */
    private final Set<q1> f4082b = new HashSet();

    /* renamed from: c  reason: collision with root package name */
    private c0 f4083c = null;

    /* renamed from: d  reason: collision with root package name */
    x2 f4084d;

    /* renamed from: e  reason: collision with root package name */
    private b f4085e;

    /* renamed from: f  reason: collision with root package name */
    private a f4086f;

    @AutoValue
    static abstract class a {

        /* renamed from: a  reason: collision with root package name */
        private o f4087a;

        /* renamed from: b  reason: collision with root package name */
        private DeferrableSurface f4088b;

        a() {
        }

        @NonNull
        static a g(Size size, int i10) {
            return new b(size, i10, new l());
        }

        /* access modifiers changed from: package-private */
        public void a() {
            this.f4088b.c();
        }

        /* access modifiers changed from: package-private */
        public o b() {
            return this.f4087a;
        }

        /* access modifiers changed from: package-private */
        public abstract int c();

        /* access modifiers changed from: package-private */
        @NonNull
        public abstract l<c0> d();

        /* access modifiers changed from: package-private */
        public abstract Size e();

        /* access modifiers changed from: package-private */
        @NonNull
        public DeferrableSurface f() {
            return this.f4088b;
        }

        /* access modifiers changed from: package-private */
        public void h(@NonNull o oVar) {
            this.f4087a = oVar;
        }

        /* access modifiers changed from: package-private */
        public void i(@NonNull Surface surface) {
            r.o(this.f4088b == null, "The surface is already set.");
            this.f4088b = new g1(surface);
        }
    }

    @AutoValue
    static abstract class b {
        b() {
        }

        static b d(int i10) {
            return new c(new l(), new l(), i10);
        }

        /* access modifiers changed from: package-private */
        public abstract int a();

        /* access modifiers changed from: package-private */
        public abstract l<q1> b();

        /* access modifiers changed from: package-private */
        public abstract l<c0> c();
    }

    n() {
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e(f1 f1Var) {
        q1 h10 = f1Var.h();
        Objects.requireNonNull(h10);
        g(h10);
    }

    private void f(@NonNull q1 q1Var) {
        Object d10 = q1Var.e3().b().d(this.f4083c.g());
        Objects.requireNonNull(d10);
        int intValue = ((Integer) d10).intValue();
        boolean contains = this.f4081a.contains(Integer.valueOf(intValue));
        r.o(contains, "Received an unexpected stage id" + intValue);
        this.f4081a.remove(Integer.valueOf(intValue));
        if (this.f4081a.isEmpty()) {
            this.f4083c.l();
            this.f4083c = null;
        }
        this.f4085e.b().accept(q1Var);
    }

    @MainThread
    public int c() {
        t.b();
        r.o(this.f4084d != null, "The ImageReader is not initialized.");
        return this.f4084d.j();
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    @NonNull
    public a d() {
        return this.f4086f;
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    @MainThread
    public void g(@NonNull q1 q1Var) {
        t.b();
        if (this.f4083c == null) {
            this.f4082b.add(q1Var);
        } else {
            f(q1Var);
        }
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    @MainThread
    public void h(@NonNull c0 c0Var) {
        t.b();
        boolean z10 = true;
        r.o(c() > 0, "Too many acquire images. Close image to be able to process next.");
        if (this.f4083c != null && !this.f4081a.isEmpty()) {
            z10 = false;
        }
        r.o(z10, "The previous request is not complete");
        this.f4083c = c0Var;
        this.f4081a.addAll(c0Var.f());
        this.f4085e.c().accept(c0Var);
        for (q1 f10 : this.f4082b) {
            f(f10);
        }
        this.f4082b.clear();
    }

    @MainThread
    public void i(j0.a aVar) {
        t.b();
        r.o(this.f4084d != null, "The ImageReader is not initialized.");
        this.f4084d.n(aVar);
    }

    @NonNull
    /* renamed from: j */
    public b a(@NonNull a aVar) {
        this.f4086f = aVar;
        Size e10 = aVar.e();
        b2 b2Var = new b2(e10.getWidth(), e10.getHeight(), aVar.c(), 4);
        this.f4084d = new x2(b2Var);
        aVar.h(b2Var.n());
        Surface c10 = b2Var.c();
        Objects.requireNonNull(c10);
        aVar.i(c10);
        b2Var.g(new l(this), androidx.camera.core.impl.utils.executor.a.e());
        aVar.d().a(new m(this));
        b d10 = b.d(aVar.c());
        this.f4085e = d10;
        return d10;
    }

    @MainThread
    public void release() {
        t.b();
        x2 x2Var = this.f4084d;
        if (x2Var != null) {
            x2Var.m();
        }
        a aVar = this.f4086f;
        if (aVar != null) {
            aVar.a();
        }
    }
}
