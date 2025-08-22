package com.tplink.tpm5.component.more.preamblepuncturing.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.tpm5.component.more.preamblepuncturing.repository.bo.PreamblePuncturingBean;
import io.reactivex.a;
import io.reactivex.z;
import java.util.concurrent.Callable;
import ol.g;

public class d extends com.tplink.libtpnetwork.mesh.context.base.d {

    /* renamed from: a  reason: collision with root package name */
    private PreamblePuncturingBean f64399a = new PreamblePuncturingBean();

    /* renamed from: b  reason: collision with root package name */
    private final f0<k<PreamblePuncturingBean>> f64400b = new f0<>();

    protected d(c cVar) {
        super(cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ PreamblePuncturingBean j(PreamblePuncturingBean preamblePuncturingBean) throws Exception {
        this.f64399a = preamblePuncturingBean;
        return preamblePuncturingBean;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ PreamblePuncturingBean k(PreamblePuncturingBean preamblePuncturingBean, Boolean bool) throws Exception {
        this.f64399a = preamblePuncturingBean;
        return preamblePuncturingBean;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ PreamblePuncturingBean l(Throwable th2) throws Exception {
        return this.f64399a;
    }

    public LiveData<k<PreamblePuncturingBean>> h() {
        return this.f64400b;
    }

    public z<PreamblePuncturingBean> i() {
        return postRequestForGet(r.Z7, null, PreamblePuncturingBean.class, new c(this), (g<Throwable>) null, (String) null, this.f64400b).N1();
    }

    public a m(PreamblePuncturingBean preamblePuncturingBean) {
        return postRequestForSet(r.f56224a8, preamblePuncturingBean, Boolean.class, PreamblePuncturingBean.class, Boolean.TRUE, (Callable) null, new a(this, preamblePuncturingBean), new b(this), (String) null, this.f64400b).t0();
    }
}
