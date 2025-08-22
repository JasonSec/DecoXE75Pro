package com.tplink.tpm5.component.more.sip.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.libtputility.serialize.a;
import com.tplink.tpm5.component.more.sip.repository.bo.SipAlgBean;
import io.reactivex.z;
import ol.g;

public class e extends d {

    /* renamed from: a  reason: collision with root package name */
    private SipAlgBean f64898a = new SipAlgBean();

    /* renamed from: b  reason: collision with root package name */
    private SipAlgBean f64899b;

    /* renamed from: c  reason: collision with root package name */
    private final f0<k<SipAlgBean>> f64900c = new f0<>();

    protected e(c cVar) {
        super(cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ SipAlgBean m(long j10, Boolean bool) throws Exception {
        r(j10);
        return this.f64898a;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ SipAlgBean n(long j10, Throwable th2) throws Exception {
        return o(j10);
    }

    private SipAlgBean o(long j10) {
        SipAlgBean sipAlgBean = this.f64899b;
        if (sipAlgBean == null || j10 < sipAlgBean.getTimestamp()) {
            return null;
        }
        this.f64899b.setEnable(this.f64898a.isEnable());
        this.f64899b.setTimestamp(this.f64898a.getTimestamp());
        return this.f64899b;
    }

    /* access modifiers changed from: private */
    /* renamed from: p */
    public SipAlgBean l(long j10, boolean z10) {
        if (this.f64899b == null) {
            this.f64899b = new SipAlgBean();
        }
        this.f64899b.setTimestamp(j10);
        this.f64899b.setEnable(z10);
        return this.f64899b;
    }

    /* access modifiers changed from: private */
    public SipAlgBean q(SipAlgBean sipAlgBean) {
        this.f64898a = sipAlgBean;
        this.f64899b = (SipAlgBean) a.a(sipAlgBean);
        return this.f64898a;
    }

    private void r(long j10) {
        SipAlgBean sipAlgBean;
        if (this.f64898a == null) {
            sipAlgBean = new SipAlgBean(this.f64899b.isEnable());
            this.f64898a = sipAlgBean;
        } else if (j10 >= this.f64899b.getTimestamp()) {
            this.f64898a.setEnable(this.f64899b.isEnable());
            sipAlgBean = this.f64898a;
        } else {
            return;
        }
        sipAlgBean.setTimestamp(this.f64899b.getTimestamp());
    }

    public io.reactivex.a i(boolean z10) {
        long currentTimeMillis = System.currentTimeMillis();
        return postRequestForSet(r.f56254d2, new SipAlgBean(z10), Boolean.class, SipAlgBean.class, Boolean.TRUE, new a(this, currentTimeMillis, z10), new b(this, currentTimeMillis), new c(this, currentTimeMillis), (String) null, this.f64900c).t0();
    }

    public z<SipAlgBean> j() {
        return postRequestForGet(r.f56242c2, null, SipAlgBean.class, new d(this), (g<Throwable>) null, (String) null, this.f64900c).N1();
    }

    public LiveData<k<SipAlgBean>> k() {
        return this.f64900c;
    }
}
