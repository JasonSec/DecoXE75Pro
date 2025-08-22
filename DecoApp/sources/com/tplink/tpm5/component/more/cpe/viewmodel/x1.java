package com.tplink.tpm5.component.more.cpe.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.cpe.repository.bo.CpeInternetInfoBean;
import com.tplink.tpm5.component.more.cpe.repository.bo.CpeProfileBean;
import com.tplink.tpm5.component.more.cpe.repository.bo.params.CpeProfileRemoveParams;
import com.tplink.tpm5.component.more.cpe.repository.bo.results.CpeProfileAddResult;
import com.tplink.tpm5.component.more.cpe.repository.q;
import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.g;
import io.reactivex.z;
import java.util.Collections;
import java.util.List;
import ld.c;
import org.jetbrains.annotations.NotNull;

public class x1 extends h {

    /* renamed from: g  reason: collision with root package name */
    private static final int f62301g = 1;

    /* renamed from: h  reason: collision with root package name */
    public static final int f62302h = -1;

    /* renamed from: i  reason: collision with root package name */
    public static final int f62303i = -2;

    /* renamed from: e  reason: collision with root package name */
    protected q f62304e = ((q) t.a(this.f60585c, r()));

    /* renamed from: f  reason: collision with root package name */
    private final f0<c<Integer>> f62305f = new f0<>();

    public x1(@NotNull @NonNull Application application, m0 m0Var, com.tplink.libtpnetwork.mesh.context.c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A(b bVar) throws Exception {
        this.f62305f.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ g B(CpeProfileBean cpeProfileBean, Boolean bool) throws Exception {
        return this.f62304e.G0(cpeProfileBean);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C(Throwable th2) throws Exception {
        if (!TMPException.isCancelException(th2)) {
            t(-1);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D(b bVar) throws Exception {
        this.f62305f.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E(Throwable th2) throws Exception {
        if (!TMPException.isCancelException(th2)) {
            t(-1);
        }
    }

    private z<Boolean> o(CpeProfileBean cpeProfileBean) {
        return z.just(Boolean.valueOf(p(cpeProfileBean))).filter(new m1(this));
    }

    private boolean p(CpeProfileBean cpeProfileBean) {
        List<CpeProfileBean> k02 = this.f62304e.k0();
        if (k02 != null && !k02.isEmpty()) {
            for (CpeProfileBean next : k02) {
                if (next.getName().equals(cpeProfileBean.getName()) && !next.getId().equals(cpeProfileBean.getId())) {
                    return true;
                }
            }
        }
        return false;
    }

    private void t(int i10) {
        this.f62305f.n(new c(1, Integer.valueOf(i10)));
    }

    /* access modifiers changed from: private */
    public void u() {
        this.f62305f.n(new c(0, 1));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v(b bVar) throws Exception {
        this.f62305f.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 w(CpeProfileBean cpeProfileBean, Boolean bool) throws Exception {
        return this.f62304e.u(cpeProfileBean);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x(CpeProfileBean cpeProfileBean, CpeProfileAddResult cpeProfileAddResult) throws Exception {
        cpeProfileBean.setId(Integer.valueOf(cpeProfileAddResult.getProfileId()));
        this.f62304e.R0(new CpeInternetInfoBean(cpeProfileBean)).J0();
        p.t().M1(true);
        u();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y(Throwable th2) throws Exception {
        if (!TMPException.isCancelException(th2)) {
            p.t().M1(false);
            t(-1);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean z(Boolean bool) throws Exception {
        if (Boolean.TRUE.equals(bool)) {
            t(-2);
        }
        return !bool.booleanValue();
    }

    public void F(CpeProfileBean cpeProfileBean) {
        o(cpeProfileBean).doOnSubscribe(new v1(this)).flatMapCompletable(new w1(this, cpeProfileBean)).L0(new t1(this), new n1(this));
    }

    public void G(CpeProfileBean cpeProfileBean) {
        this.f62304e.J0(new CpeProfileRemoveParams(Collections.singletonList(cpeProfileBean.getId()))).R(new s1(this)).L0(new t1(this), new u1(this));
    }

    public void n(CpeProfileBean cpeProfileBean) {
        o(cpeProfileBean).doOnSubscribe(new o1(this)).flatMap(new p1(this, cpeProfileBean)).subscribe(new q1(this, cpeProfileBean), new r1(this));
    }

    public String q() {
        return xd.b.i(this.f62304e.M()) ? CpeProfileBean.PdpType.IPV4 : this.f62304e.M();
    }

    /* access modifiers changed from: protected */
    public Class<? extends q> r() {
        return q.class;
    }

    public LiveData<c<Integer>> s() {
        return this.f62305f;
    }
}
