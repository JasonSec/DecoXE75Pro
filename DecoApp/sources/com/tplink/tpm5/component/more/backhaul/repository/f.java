package com.tplink.tpm5.component.more.backhaul.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.tpm5.component.more.backhaul.repository.bo.BackhaulOptimizationBean;
import io.reactivex.a;
import io.reactivex.z;
import ol.g;

public class f extends d {

    /* renamed from: c  reason: collision with root package name */
    private static final String f61343c = "backhaulOptimization";

    /* renamed from: d  reason: collision with root package name */
    private static final String f61344d = "mBackhaulOptimization";

    /* renamed from: a  reason: collision with root package name */
    private final f0<k<BackhaulOptimizationBean>> f61345a = new f0<>();

    /* renamed from: b  reason: collision with root package name */
    private BackhaulOptimizationBean f61346b;

    protected f(c cVar) {
        super(cVar);
        loadFromDatabase(f61344d, BackhaulOptimizationBean.class).p1(new a(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ BackhaulOptimizationBean l(BackhaulOptimizationBean backhaulOptimizationBean) throws Exception {
        if (!(backhaulOptimizationBean == null || backhaulOptimizationBean.getBand24() == null || !"auto".equals(backhaulOptimizationBean.getMode()))) {
            q(new BackhaulOptimizationBean(BackhaulOptimizationBean.LinkMode.MODE_WIRELESS_LINK_UP)).J0();
        }
        r(backhaulOptimizationBean);
        return this.f61346b;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m(BackhaulOptimizationBean backhaulOptimizationBean) throws Exception {
        this.f61346b = backhaulOptimizationBean;
        this.f61345a.n(k.m(backhaulOptimizationBean));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ BackhaulOptimizationBean n(BackhaulOptimizationBean backhaulOptimizationBean) throws Exception {
        return backhaulOptimizationBean;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ BackhaulOptimizationBean o(BackhaulOptimizationBean backhaulOptimizationBean, Boolean bool) throws Exception {
        return r(backhaulOptimizationBean);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ BackhaulOptimizationBean p(Throwable th2) throws Exception {
        return this.f61346b;
    }

    private BackhaulOptimizationBean r(BackhaulOptimizationBean backhaulOptimizationBean) {
        if (this.f61346b == null) {
            this.f61346b = new BackhaulOptimizationBean();
        }
        if (!(backhaulOptimizationBean == null || backhaulOptimizationBean.getBand24() == null)) {
            if ("auto".equals(backhaulOptimizationBean.getMode())) {
                backhaulOptimizationBean.getBand24().setMode(BackhaulOptimizationBean.LinkMode.MODE_WIRELESS_LINK_UP);
            }
            if (((c) getNetworkContext()).M2()) {
                backhaulOptimizationBean.getBand24().setMode(BackhaulOptimizationBean.LinkMode.MODE_WIRELESS_LINK_DOWN);
            }
            this.f61346b.setBand24(backhaulOptimizationBean.getBand24());
        }
        return this.f61346b;
    }

    /* access modifiers changed from: protected */
    public String getModuleTag() {
        return "backhaulOptimization";
    }

    public LiveData<k<BackhaulOptimizationBean>> j() {
        return this.f61345a;
    }

    public z<BackhaulOptimizationBean> k() {
        return postRequestForGet(r.C8, null, BackhaulOptimizationBean.class, new b(this), (g<Throwable>) null, f61344d, this.f61345a).N1();
    }

    public a q(BackhaulOptimizationBean backhaulOptimizationBean) {
        return postRequestForSet(r.D8, backhaulOptimizationBean, Boolean.class, BackhaulOptimizationBean.class, Boolean.TRUE, new c(backhaulOptimizationBean), new d(this, backhaulOptimizationBean), new e(this), f61344d, this.f61345a).t0();
    }
}
