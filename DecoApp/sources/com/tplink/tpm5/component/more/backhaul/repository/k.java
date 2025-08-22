package com.tplink.tpm5.component.more.backhaul.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.libtputility.serialize.a;
import com.tplink.tpm5.component.more.backhaul.repository.bo.DedicatedBackhaulBean;
import io.reactivex.z;
import ol.g;

public class k extends d {

    /* renamed from: a  reason: collision with root package name */
    private DedicatedBackhaulBean f61355a;

    /* renamed from: b  reason: collision with root package name */
    private DedicatedBackhaulBean f61356b;

    /* renamed from: c  reason: collision with root package name */
    private final f0<com.tplink.apps.extensions.resource.k<DedicatedBackhaulBean>> f61357c = new f0<>();

    protected k(c cVar) {
        super(cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ DedicatedBackhaulBean l(long j10, Boolean bool) throws Exception {
        r(j10);
        return this.f61355a;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ DedicatedBackhaulBean m(long j10, Throwable th2) throws Exception {
        return n(j10);
    }

    private DedicatedBackhaulBean n(long j10) {
        DedicatedBackhaulBean dedicatedBackhaulBean = this.f61356b;
        if (dedicatedBackhaulBean == null || j10 < dedicatedBackhaulBean.getTimestamp()) {
            return null;
        }
        this.f61356b.setEnable5g2(this.f61355a.getEnable5g2());
        this.f61356b.setEnable6g(this.f61355a.getEnable6g());
        this.f61356b.setTimestamp(this.f61355a.getTimestamp());
        return this.f61356b;
    }

    /* access modifiers changed from: private */
    /* renamed from: p */
    public DedicatedBackhaulBean k(long j10, DedicatedBackhaulBean dedicatedBackhaulBean) {
        if (this.f61356b == null) {
            this.f61356b = new DedicatedBackhaulBean();
        }
        this.f61356b.setTimestamp(j10);
        this.f61356b.setEnable5g2(dedicatedBackhaulBean.getEnable5g2());
        this.f61356b.setEnable6g(dedicatedBackhaulBean.getEnable6g());
        return this.f61356b;
    }

    /* access modifiers changed from: private */
    public DedicatedBackhaulBean q(DedicatedBackhaulBean dedicatedBackhaulBean) {
        this.f61355a = dedicatedBackhaulBean;
        this.f61356b = (DedicatedBackhaulBean) a.a(dedicatedBackhaulBean);
        return this.f61355a;
    }

    private void r(long j10) {
        DedicatedBackhaulBean dedicatedBackhaulBean;
        if (this.f61355a == null) {
            dedicatedBackhaulBean = new DedicatedBackhaulBean();
            this.f61355a = dedicatedBackhaulBean;
        } else if (j10 >= this.f61356b.getTimestamp()) {
            dedicatedBackhaulBean = this.f61355a;
        } else {
            return;
        }
        dedicatedBackhaulBean.setEnable5g2(this.f61356b.getEnable5g2());
        this.f61355a.setEnable6g(this.f61356b.getEnable6g());
        this.f61355a.setTimestamp(this.f61356b.getTimestamp());
    }

    public LiveData<com.tplink.apps.extensions.resource.k<DedicatedBackhaulBean>> i() {
        return this.f61357c;
    }

    public z<DedicatedBackhaulBean> j() {
        return postRequestForGet(r.f56484x5, null, DedicatedBackhaulBean.class, new j(this), (g<Throwable>) null, (String) null, this.f61357c).N1();
    }

    public io.reactivex.a o(DedicatedBackhaulBean dedicatedBackhaulBean) {
        long currentTimeMillis = System.currentTimeMillis();
        return postRequestForSet(r.f56495y5, dedicatedBackhaulBean, Boolean.class, DedicatedBackhaulBean.class, Boolean.TRUE, new g(this, currentTimeMillis, dedicatedBackhaulBean), new h(this, currentTimeMillis), new i(this, currentTimeMillis), (String) null, this.f61357c).t0();
    }
}
