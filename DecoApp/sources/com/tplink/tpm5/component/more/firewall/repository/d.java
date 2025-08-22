package com.tplink.tpm5.component.more.firewall.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.tpm5.component.more.firewall.repository.bo.FirewallBean;
import io.reactivex.a;
import io.reactivex.z;
import java.util.concurrent.Callable;
import ol.g;

public class d extends com.tplink.libtpnetwork.mesh.context.base.d {

    /* renamed from: a  reason: collision with root package name */
    private final f0<k<FirewallBean>> f62756a = new f0<>();

    /* renamed from: b  reason: collision with root package name */
    private FirewallBean f62757b = new FirewallBean();

    protected d(c cVar) {
        super(cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ FirewallBean j(FirewallBean firewallBean) throws Exception {
        n(firewallBean);
        return firewallBean;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ FirewallBean k(FirewallBean firewallBean, Boolean bool) throws Exception {
        n(firewallBean);
        return firewallBean;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ FirewallBean l(Throwable th2) throws Exception {
        return this.f62757b;
    }

    private void n(FirewallBean firewallBean) {
        this.f62757b = firewallBean;
    }

    public z<FirewallBean> h() {
        return postRequestForGet(r.C5, null, FirewallBean.class, new a(this), (g<Throwable>) null, (String) null, this.f62756a).N1();
    }

    public LiveData<k<FirewallBean>> i() {
        return this.f62756a;
    }

    public a m(FirewallBean firewallBean) {
        return postRequestForSet(r.D5, firewallBean, Boolean.class, FirewallBean.class, Boolean.TRUE, (Callable) null, new b(this, firewallBean), new c(this), (String) null, this.f62756a).t0();
    }
}
