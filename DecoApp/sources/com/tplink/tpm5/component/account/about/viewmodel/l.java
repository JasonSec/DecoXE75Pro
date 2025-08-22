package com.tplink.tpm5.component.account.about.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import com.tplink.cloud.repository.f;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.global.MeshNetworkManager;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent2;
import com.tplink.tpm5.component.core.a;
import io.reactivex.z;
import java.util.Objects;
import mb.d;
import sk.c;
import yf.b;
import yf.e;

public class l extends a {

    /* renamed from: e  reason: collision with root package name */
    public static final int f58265e = -1;

    /* renamed from: f  reason: collision with root package name */
    public static final int f58266f = 0;

    /* renamed from: g  reason: collision with root package name */
    public static final int f58267g = 1;

    /* renamed from: h  reason: collision with root package name */
    public static final int f58268h = 2;

    /* renamed from: i  reason: collision with root package name */
    public static final int f58269i = 3;

    /* renamed from: j  reason: collision with root package name */
    public static final int f58270j = 4;

    /* renamed from: k  reason: collision with root package name */
    public static final int f58271k = 5;

    /* renamed from: c  reason: collision with root package name */
    private final MeshNetworkManager f58272c;

    /* renamed from: d  reason: collision with root package name */
    private final SingleLiveEvent2<Integer> f58273d = new SingleLiveEvent2<>();

    public l(@NonNull Application application, m0 m0Var, d dVar) {
        super(application, m0Var, dVar);
        this.f58272c = (MeshNetworkManager) f.a(dVar, MeshNetworkManager.class);
    }

    private void f(boolean z10) {
        c.k().j(z10);
        if (l()) {
            com.tplink.apps.network.manager.context.a U2 = this.f58272c.U2();
            if (U2 instanceof com.tplink.libtpnetwork.mesh.context.c) {
                ((com.tplink.tpm5.component.analysis.repository.c) t.a((com.tplink.libtpnetwork.mesh.context.c) U2, com.tplink.tpm5.component.analysis.repository.c.class)).e(z10).J0();
            }
        }
    }

    private boolean g() {
        return this.f58272c.V2();
    }

    /* access modifiers changed from: private */
    public int j(int i10) {
        td.a.e("UEIPPolicyUpdate-getUEIPUpdateStatus", String.valueOf(i10));
        if (i10 != -1) {
            if (i10 != 1) {
                if (i10 != 4) {
                    if (i10 == 5) {
                        if (l()) {
                            f(false);
                        }
                    }
                } else if (l()) {
                    f(true);
                    o(3);
                }
                o(1);
            } else if (l()) {
                if (g()) {
                    f(true);
                    i10 = 2;
                }
            }
            o(0);
        } else {
            i10 = !g() ? 0 : !l() ? 1 : 3;
        }
        td.a.e("UEIPPolicyUpdate-getUEIPUpdateStatus-newStatus", String.valueOf(i10));
        return i10;
    }

    private boolean l() {
        com.tplink.apps.network.manager.context.a U2 = this.f58272c.U2();
        return (U2 instanceof com.tplink.libtpnetwork.mesh.context.c) && ((com.tplink.libtpnetwork.mesh.context.c) U2).E2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean m(Integer num) throws Exception {
        return Boolean.valueOf(j(num.intValue()) != num.intValue());
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void n(Boolean bool) throws Exception {
        Boolean bool2 = Boolean.TRUE;
        if (bool2.equals(bool)) {
            b.m().n(new yf.a(e.L, bool2), e.V);
        }
    }

    public void e(boolean z10, boolean z11) {
        this.f58272c.O2(z10, z11);
    }

    public LiveData<Integer> h() {
        return this.f58273d;
    }

    public void i() {
        this.f58272c.e3().map(new h(this)).doOnNext(new i()).subscribe();
    }

    public void k() {
        z<R> map = this.f58272c.e3().map(new j(this));
        SingleLiveEvent2<Integer> singleLiveEvent2 = this.f58273d;
        Objects.requireNonNull(singleLiveEvent2);
        map.doOnNext(new k(singleLiveEvent2)).subscribe();
    }

    public void o(int i10) {
        this.f58272c.X3(i10);
    }
}
