package com.tplink.tpm5.component.more.clientisolation.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.tpm5.component.more.clientisolation.repository.bo.ClientIsolationBean;
import io.reactivex.a;
import io.reactivex.z;
import java.util.concurrent.Callable;
import ol.g;

public final class d extends com.tplink.libtpnetwork.mesh.context.base.d {

    /* renamed from: a  reason: collision with root package name */
    private ClientIsolationBean f61866a;

    /* renamed from: b  reason: collision with root package name */
    private final f0<k<ClientIsolationBean>> f61867b = new f0<>();

    protected d(c cVar) {
        super(cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ ClientIsolationBean l(ClientIsolationBean clientIsolationBean) throws Exception {
        this.f61866a = clientIsolationBean;
        return clientIsolationBean;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ ClientIsolationBean m(ClientIsolationBean clientIsolationBean, Boolean bool) throws Exception {
        this.f61866a = clientIsolationBean;
        return clientIsolationBean;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ ClientIsolationBean n(Throwable th2) throws Exception {
        return this.f61866a;
    }

    public z<ClientIsolationBean> h() {
        return postRequestForGet(r.f56463v6, null, ClientIsolationBean.class, new a(this), (g<Throwable>) null, (String) null, this.f61867b).N1();
    }

    public LiveData<k<ClientIsolationBean>> i() {
        return this.f61867b;
    }

    public boolean j() {
        ClientIsolationBean clientIsolationBean = this.f61866a;
        return clientIsolationBean == null || !clientIsolationBean.isEnable();
    }

    public boolean k() {
        return this.mNetworkDataStoreDAO.d0();
    }

    public a o(ClientIsolationBean clientIsolationBean) {
        return postRequestForSet(r.f56474w6, clientIsolationBean, Boolean.class, ClientIsolationBean.class, Boolean.TRUE, (Callable) null, new b(this, clientIsolationBean), new c(this), (String) null, this.f61867b).t0();
    }

    public void p() {
        this.mNetworkDataStoreDAO.D0();
    }
}
