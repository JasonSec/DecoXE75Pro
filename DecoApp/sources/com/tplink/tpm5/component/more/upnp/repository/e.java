package com.tplink.tpm5.component.more.upnp.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.libtputility.serialize.a;
import com.tplink.tpm5.component.more.upnp.repository.bo.UPnPBean;
import io.reactivex.z;
import ol.g;

public class e extends d {

    /* renamed from: a  reason: collision with root package name */
    private UPnPBean f65595a = new UPnPBean();

    /* renamed from: b  reason: collision with root package name */
    private UPnPBean f65596b;

    /* renamed from: c  reason: collision with root package name */
    private final f0<k<UPnPBean>> f65597c = new f0<>();

    protected e(c cVar) {
        super(cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ UPnPBean m(long j10, Boolean bool) throws Exception {
        r(j10);
        return this.f65595a;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ UPnPBean n(long j10, Throwable th2) throws Exception {
        return o(j10);
    }

    private UPnPBean o(long j10) {
        UPnPBean uPnPBean = this.f65596b;
        if (uPnPBean == null || j10 < uPnPBean.getTimestamp()) {
            return null;
        }
        this.f65596b.setEnable(this.f65595a.isEnable());
        this.f65596b.setTimestamp(this.f65595a.getTimestamp());
        return this.f65596b;
    }

    /* access modifiers changed from: private */
    /* renamed from: p */
    public UPnPBean l(long j10, boolean z10) {
        if (this.f65596b == null) {
            this.f65596b = new UPnPBean();
        }
        this.f65596b.setTimestamp(j10);
        this.f65596b.setEnable(z10);
        return this.f65596b;
    }

    /* access modifiers changed from: private */
    public UPnPBean q(UPnPBean uPnPBean) {
        this.f65595a = uPnPBean;
        this.f65596b = (UPnPBean) a.a(uPnPBean);
        return this.f65595a;
    }

    private void r(long j10) {
        UPnPBean uPnPBean;
        if (this.f65595a == null) {
            uPnPBean = new UPnPBean(this.f65596b.isEnable());
            this.f65595a = uPnPBean;
        } else if (j10 >= this.f65596b.getTimestamp()) {
            this.f65595a.setEnable(this.f65596b.isEnable());
            uPnPBean = this.f65595a;
        } else {
            return;
        }
        uPnPBean.setTimestamp(this.f65596b.getTimestamp());
    }

    public io.reactivex.a i(boolean z10) {
        long currentTimeMillis = System.currentTimeMillis();
        return postRequestForSet(r.N2, new UPnPBean(z10), Boolean.class, UPnPBean.class, Boolean.TRUE, new a(this, currentTimeMillis, z10), new b(this, currentTimeMillis), new c(this, currentTimeMillis), (String) null, this.f65597c).t0();
    }

    public z<UPnPBean> j() {
        return postRequestForGet(r.M2, null, UPnPBean.class, new d(this), (g<Throwable>) null, (String) null, this.f65597c).N1();
    }

    public LiveData<k<UPnPBean>> k() {
        return this.f65597c;
    }
}
