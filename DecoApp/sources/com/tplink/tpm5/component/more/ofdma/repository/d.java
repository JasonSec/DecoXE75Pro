package com.tplink.tpm5.component.more.ofdma.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.tpm5.component.more.ofdma.repository.bo.OfdmaBean;
import io.reactivex.a;
import io.reactivex.z;
import java.util.concurrent.Callable;
import ol.g;

public class d extends com.tplink.libtpnetwork.mesh.context.base.d {

    /* renamed from: c  reason: collision with root package name */
    private static final String f64011c = "OFDMA";

    /* renamed from: d  reason: collision with root package name */
    private static final String f64012d = "EXTRA_TAG_OFDMA";

    /* renamed from: a  reason: collision with root package name */
    private final f0<k<OfdmaBean>> f64013a = new f0<>();

    /* renamed from: b  reason: collision with root package name */
    private final OfdmaBean f64014b = new OfdmaBean();

    protected d(c cVar) {
        super(cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ OfdmaBean j(OfdmaBean ofdmaBean, Boolean bool) throws Exception {
        return m(ofdmaBean);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ OfdmaBean k(Throwable th2) throws Exception {
        return this.f64014b;
    }

    /* access modifiers changed from: private */
    public OfdmaBean m(OfdmaBean ofdmaBean) {
        this.f64014b.setEnable(ofdmaBean.isEnable());
        if (ofdmaBean.getMode() != null) {
            this.f64014b.setMode(ofdmaBean.getMode());
        }
        return this.f64014b;
    }

    /* access modifiers changed from: protected */
    public String getModuleTag() {
        return f64011c;
    }

    public z<OfdmaBean> h() {
        return postRequestForGet(r.K7, null, OfdmaBean.class, new a(this), (g<Throwable>) null, f64012d, this.f64013a).N1();
    }

    public LiveData<k<OfdmaBean>> i() {
        return this.f64013a;
    }

    public a l(OfdmaBean ofdmaBean) {
        return postRequestForSet(r.L7, ofdmaBean, Boolean.class, OfdmaBean.class, Boolean.TRUE, (Callable) null, new b(this, ofdmaBean), new c(this), f64012d, this.f64013a).t0();
    }
}
