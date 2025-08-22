package com.tplink.apps.extensions.resource;

import android.os.Looper;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import gm.l;
import io.reactivex.q;
import io.reactivex.w;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003B!\u0012\u0018\u0010'\u001a\u0014\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u0004\u0018\u00010$¢\u0006\u0004\b(\u0010)J\u0018\u0010\u0007\u001a\u00020\u00062\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0004H\u0002J*\u0010\n\u001a\u00020\t2\u0010\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0004H\u0002J\u001f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f2\b\u0010\u000b\u001a\u0004\u0018\u00018\u0000H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00010\fH\u0002J\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\fJ\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00010\fJ\u000e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\fH$J\u0011\u0010\u0013\u001a\u0004\u0018\u00018\u0000H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00028\u0000H$¢\u0006\u0004\b\u0016\u0010\u0017J\u000e\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00010\fH$J\u0019\u0010\u001a\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0019\u001a\u00028\u0001H$¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001c\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00018\u0000H$¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010 \u001a\u0004\u0018\u00018\u00002\u0006\u0010\u001f\u001a\u00020\u001eH\u0014¢\u0006\u0004\b \u0010!J\u0018\u0010#\u001a\u0014\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u0004\u0018\u00010\"R&\u0010'\u001a\u0014\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u0004\u0018\u00010$8\u0002X\u0004¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006*"}, d2 = {"Lcom/tplink/apps/extensions/resource/NetworkBoundResource;", "ResultType", "ResponseType", "", "Lcom/tplink/apps/extensions/resource/k;", "newValue", "Lkotlin/d1;", "G", "cacheResource", "", "v", "cacheResult", "Lio/reactivex/q;", "n", "(Ljava/lang/Object;)Lio/reactivex/q;", "A", "s", "F", "w", "x", "()Ljava/lang/Object;", "result", "H", "(Ljava/lang/Object;)Z", "m", "responseType", "z", "(Ljava/lang/Object;)Ljava/lang/Object;", "E", "(Ljava/lang/Object;)V", "", "throwable", "y", "(Ljava/lang/Throwable;)Ljava/lang/Object;", "Landroidx/lifecycle/LiveData;", "l", "Landroidx/lifecycle/f0;", "a", "Landroidx/lifecycle/f0;", "resourceResult", "<init>", "(Landroidx/lifecycle/f0;)V", "extensions_release"}, k = 1, mv = {1, 7, 1})
public abstract class NetworkBoundResource<ResultType, ResponseType> {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final f0<k<ResultType>> f29743a;

    public NetworkBoundResource(@Nullable f0<k<ResultType>> f0Var) {
        this.f29743a = f0Var;
    }

    private final q<ResponseType> A() {
        q<ResponseType> U = m().V(new g(new NetworkBoundResource$pushToNetwork$1(this))).S(new h(new NetworkBoundResource$pushToNetwork$2(this))).U(new i(new NetworkBoundResource$pushToNetwork$3(this)));
        kotlin.jvm.internal.f0.o(U, "private fun pushToNetwor…        }\n        }\n    }");
        return U;
    }

    /* access modifiers changed from: private */
    public static final void B(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void C(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void D(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final void G(k<ResultType> kVar) {
        f0<k<ResultType>> f0Var = this.f29743a;
        if (f0Var != null) {
            k f10 = f0Var.f();
            if (!kotlin.jvm.internal.f0.g(f10, kVar) && !v(f10, kVar)) {
                if (kVar.e() == ResourceStatus.LOADING && kVar.c() == null && f10 != null && f10.c() != null) {
                    kVar = k.f29754e.f(f10.c(), kVar.i());
                }
                if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
                    this.f29743a.q(kVar);
                } else {
                    this.f29743a.n(kVar);
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public final q<ResultType> n(ResultType resulttype) {
        q<ResultType> U = m().b0(new a(new NetworkBoundResource$fetchFromNetwork$1(this))).V(new b(new NetworkBoundResource$fetchFromNetwork$2(this))).S(new c(new NetworkBoundResource$fetchFromNetwork$3(this, resulttype))).U(new d(new NetworkBoundResource$fetchFromNetwork$4(this, resulttype)));
        kotlin.jvm.internal.f0.o(U, "private fun fetchFromNet…heResult, false)) }\n    }");
        return U;
    }

    /* access modifiers changed from: private */
    public static final w o(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (w) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void p(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void q(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void r(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final w t(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (w) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void u(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0006, code lost:
        r3 = r3.e();
        r0 = com.tplink.apps.extensions.resource.ResourceStatus.LOADING;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final boolean v(com.tplink.apps.extensions.resource.k<ResultType> r2, com.tplink.apps.extensions.resource.k<ResultType> r3) {
        /*
            r1 = this;
            boolean r0 = r3.i()
            if (r0 != 0) goto L_0x001e
            com.tplink.apps.extensions.resource.ResourceStatus r3 = r3.e()
            com.tplink.apps.extensions.resource.ResourceStatus r0 = com.tplink.apps.extensions.resource.ResourceStatus.LOADING
            if (r3 != r0) goto L_0x001e
            if (r2 == 0) goto L_0x001e
            com.tplink.apps.extensions.resource.ResourceStatus r3 = r2.e()
            if (r3 != r0) goto L_0x001e
            boolean r2 = r2.i()
            if (r2 == 0) goto L_0x001e
            r2 = 1
            goto L_0x001f
        L_0x001e:
            r2 = 0
        L_0x001f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.extensions.resource.NetworkBoundResource.v(com.tplink.apps.extensions.resource.k, com.tplink.apps.extensions.resource.k):boolean");
    }

    /* access modifiers changed from: protected */
    public abstract void E(@Nullable ResultType resulttype);

    @NotNull
    public final q<ResponseType> F() {
        return A();
    }

    /* access modifiers changed from: protected */
    public abstract boolean H(ResultType resulttype);

    @Nullable
    public final LiveData<k<ResultType>> l() {
        return this.f29743a;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public abstract q<ResponseType> m();

    @NotNull
    public final q<ResultType> s() {
        q<ResultType> U = w().b0(new e(new NetworkBoundResource$getBoundResource$1(this))).v1(n((Object) null)).U(new f(new NetworkBoundResource$getBoundResource$2(this)));
        kotlin.jvm.internal.f0.o(U, "fun getBoundResource(): …Memory(), false)) }\n    }");
        return U;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public abstract q<ResultType> w();

    /* access modifiers changed from: protected */
    @Nullable
    public ResultType x() throws Exception {
        return null;
    }

    /* access modifiers changed from: protected */
    @Nullable
    public ResultType y(@NotNull Throwable th2) throws Exception {
        kotlin.jvm.internal.f0.p(th2, "throwable");
        return null;
    }

    /* access modifiers changed from: protected */
    @Nullable
    public abstract ResultType z(ResponseType responsetype) throws Exception;
}
