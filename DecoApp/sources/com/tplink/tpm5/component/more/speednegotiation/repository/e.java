package com.tplink.tpm5.component.more.speednegotiation.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.libtputility.serialize.a;
import com.tplink.tpm5.component.more.speednegotiation.repository.bo.SpeedNegotiationBean;
import io.reactivex.z;
import ol.g;

public class e extends d {

    /* renamed from: a  reason: collision with root package name */
    private SpeedNegotiationBean f65225a;

    /* renamed from: b  reason: collision with root package name */
    private SpeedNegotiationBean f65226b;

    /* renamed from: c  reason: collision with root package name */
    private final f0<k<SpeedNegotiationBean>> f65227c = new f0<>();

    protected e(c cVar) {
        super(cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ SpeedNegotiationBean k(SpeedNegotiationBean speedNegotiationBean) throws Exception {
        this.f65225a = speedNegotiationBean;
        this.f65226b = (SpeedNegotiationBean) a.a(speedNegotiationBean);
        return this.f65225a;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ SpeedNegotiationBean m(Boolean bool) throws Exception {
        SpeedNegotiationBean speedNegotiationBean = (SpeedNegotiationBean) a.a(this.f65225a);
        this.f65226b = speedNegotiationBean;
        return speedNegotiationBean;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ SpeedNegotiationBean n(Throwable th2) throws Exception {
        SpeedNegotiationBean speedNegotiationBean = (SpeedNegotiationBean) a.a(this.f65226b);
        this.f65225a = speedNegotiationBean;
        return speedNegotiationBean;
    }

    /* access modifiers changed from: private */
    /* renamed from: p */
    public SpeedNegotiationBean l(SpeedNegotiationBean speedNegotiationBean) {
        if (this.f65225a == null) {
            this.f65225a = new SpeedNegotiationBean();
        }
        this.f65225a.setNegotiationSpeed(speedNegotiationBean.getNegotiationSpeed());
        return this.f65225a;
    }

    public z<SpeedNegotiationBean> i() {
        return postRequestForGet(r.f56508z7, null, SpeedNegotiationBean.class, new a(this), (g<Throwable>) null, (String) null, this.f65227c).N1();
    }

    public LiveData<k<SpeedNegotiationBean>> j() {
        return this.f65227c;
    }

    public io.reactivex.a o(SpeedNegotiationBean speedNegotiationBean) {
        return postRequestForSet(r.A7, speedNegotiationBean, Boolean.class, SpeedNegotiationBean.class, Boolean.TRUE, new b(this, speedNegotiationBean), new c(this), new d(this), (String) null, this.f65227c).t0();
    }
}
