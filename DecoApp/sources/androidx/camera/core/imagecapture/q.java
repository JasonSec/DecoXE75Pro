package androidx.camera.core.imagecapture;

import android.util.Size;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import androidx.camera.core.imagecapture.n;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.a1;
import androidx.camera.core.impl.i0;
import androidx.camera.core.impl.j0;
import androidx.camera.core.impl.l0;
import androidx.camera.core.impl.utils.t;
import androidx.camera.core.impl.utils.u;
import androidx.camera.core.internal.compat.workaround.a;
import androidx.camera.core.j0;
import androidx.camera.core.y;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;

@RequiresApi(api = 21)
public class q {

    /* renamed from: g  reason: collision with root package name */
    static final byte f4102g = 100;

    /* renamed from: h  reason: collision with root package name */
    static final byte f4103h = 95;

    /* renamed from: i  reason: collision with root package name */
    static final a f4104i = new a();
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final a1 f4105a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final j0 f4106b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    private final n f4107c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    private final i0 f4108d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    private final b0 f4109e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    private final n.a f4110f;

    @MainThread
    public q(@NonNull a1 a1Var, @NonNull Size size) {
        t.b();
        this.f4105a = a1Var;
        this.f4106b = j0.a.j(a1Var).h();
        n nVar = new n();
        this.f4107c = nVar;
        i0 i0Var = new i0();
        this.f4108d = i0Var;
        Executor N = a1Var.N(androidx.camera.core.impl.utils.executor.a.c());
        Objects.requireNonNull(N);
        b0 b0Var = new b0(N);
        this.f4109e = b0Var;
        n.a g10 = n.a.g(size, a1Var.o());
        this.f4110f = g10;
        b0Var.a(i0Var.a(nVar.a(g10)));
    }

    private k b(@NonNull i0 i0Var, @NonNull r0 r0Var, @NonNull j0 j0Var) {
        ArrayList arrayList = new ArrayList();
        String valueOf = String.valueOf(i0Var.hashCode());
        List<l0> c10 = i0Var.c();
        Objects.requireNonNull(c10);
        for (l0 l0Var : c10) {
            j0.a aVar = new j0.a();
            aVar.u(this.f4106b.g());
            aVar.e(this.f4106b.d());
            aVar.a(r0Var.m());
            aVar.f(this.f4110f.f());
            if (this.f4110f.c() == 256) {
                if (f4104i.a()) {
                    aVar.d(j0.f4264i, Integer.valueOf(r0Var.k()));
                }
                aVar.d(j0.f4265j, Integer.valueOf(g(r0Var)));
            }
            aVar.e(l0Var.a().d());
            aVar.g(valueOf, Integer.valueOf(l0Var.getId()));
            aVar.c(this.f4110f.b());
            arrayList.add(aVar.h());
        }
        return new k(arrayList, j0Var);
    }

    @NonNull
    private i0 c() {
        i0 j02 = this.f4105a.j0(y.c());
        Objects.requireNonNull(j02);
        return j02;
    }

    @NonNull
    private c0 d(@NonNull i0 i0Var, @NonNull r0 r0Var, @NonNull j0 j0Var) {
        return new c0(i0Var, r0Var.j(), r0Var.f(), r0Var.k(), r0Var.h(), r0Var.l(), j0Var);
    }

    @MainThread
    public void a() {
        t.b();
        this.f4107c.release();
        this.f4108d.release();
        this.f4109e.release();
    }

    /* access modifiers changed from: package-private */
    @MainThread
    @NonNull
    public androidx.core.util.n<k, c0> e(@NonNull r0 r0Var, @NonNull j0 j0Var) {
        t.b();
        i0 c10 = c();
        return new androidx.core.util.n<>(b(c10, r0Var, j0Var), d(c10, r0Var, j0Var));
    }

    @NonNull
    public SessionConfig.b f() {
        SessionConfig.b q10 = SessionConfig.b.q(this.f4105a);
        q10.i(this.f4110f.f());
        return q10;
    }

    /* access modifiers changed from: package-private */
    public int g(@NonNull r0 r0Var) {
        return (!(r0Var.i() != null) || !u.f(r0Var.f(), this.f4110f.e())) ? r0Var.h() : r0Var.e() == 0 ? 100 : 95;
    }

    @MainThread
    public int h() {
        t.b();
        return this.f4107c.c();
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    @NonNull
    public n i() {
        return this.f4107c;
    }

    /* access modifiers changed from: package-private */
    @MainThread
    public void j(@NonNull c0 c0Var) {
        t.b();
        this.f4110f.d().accept(c0Var);
    }

    @MainThread
    public void k(@NonNull j0.a aVar) {
        t.b();
        this.f4107c.i(aVar);
    }
}
