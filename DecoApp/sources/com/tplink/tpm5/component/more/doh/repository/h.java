package com.tplink.tpm5.component.more.doh.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.tpm5.component.more.doh.repository.bo.DohSettingBean;
import io.reactivex.a;
import io.reactivex.disposables.b;
import io.reactivex.z;
import ol.g;

public class h extends d {

    /* renamed from: c  reason: collision with root package name */
    private static final String f62555c = "DohModule";

    /* renamed from: d  reason: collision with root package name */
    private static final String f62556d = "DohSettingInfo";

    /* renamed from: a  reason: collision with root package name */
    private final f0<k<DohSettingBean>> f62557a = new f0<>();

    /* renamed from: b  reason: collision with root package name */
    private final DohSettingBean f62558b = new DohSettingBean();

    protected h(c cVar) {
        super(cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o(DohSettingBean dohSettingBean, boolean z10, b bVar) throws Exception {
        if (dohSettingBean == null && !z10) {
            this.f62557a.n(k.k(this.f62558b));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q(DohSettingBean dohSettingBean, boolean z10, Throwable th2) throws Exception {
        p(dohSettingBean, (DohSettingBean) null, z10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ DohSettingBean s(DohSettingBean dohSettingBean, Boolean bool) throws Exception {
        return r(dohSettingBean);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ DohSettingBean t(Throwable th2) throws Exception {
        return this.f62558b;
    }

    /* access modifiers changed from: private */
    /* renamed from: v */
    public void p(DohSettingBean dohSettingBean, DohSettingBean dohSettingBean2, boolean z10) {
        if (dohSettingBean2 != null) {
            this.f62558b.setUnavailableServer(dohSettingBean2.getUnavailableServer());
        }
        if (dohSettingBean == null && !z10) {
            if (dohSettingBean2 != null) {
                this.f62558b.setEnable(dohSettingBean2.isEnable());
                this.f62558b.setConfig(dohSettingBean2.getConfig());
            }
            this.f62557a.n(k.m(this.f62558b));
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: w */
    public DohSettingBean r(DohSettingBean dohSettingBean) {
        this.f62558b.setEnable(dohSettingBean.isEnable());
        if (dohSettingBean.getConfig() != null) {
            this.f62558b.setConfig(dohSettingBean.getConfig());
        }
        if (dohSettingBean.isSupportDohUrl() != null) {
            this.f62558b.setSupportDohUrl(dohSettingBean.isSupportDohUrl().booleanValue());
        }
        return this.f62558b;
    }

    /* access modifiers changed from: protected */
    public String getModuleTag() {
        return f62555c;
    }

    public z<DohSettingBean> l(DohSettingBean dohSettingBean, boolean z10) {
        return postRequestForGet(r.f56465v8, dohSettingBean, DohSettingBean.class).U(new a(this, dohSettingBean, z10)).V(new b(this, dohSettingBean, z10)).S(new c(this, dohSettingBean, z10)).N1();
    }

    public z<DohSettingBean> m() {
        return postRequestForGet(r.f56443t8, null, DohSettingBean.class, new g(this), (g<Throwable>) null, f62556d, this.f62557a).N1();
    }

    public LiveData<k<DohSettingBean>> n() {
        return this.f62557a;
    }

    public a u(DohSettingBean dohSettingBean) {
        return postRequestForSet(r.f56454u8, dohSettingBean, Boolean.class, DohSettingBean.class, Boolean.TRUE, new d(this, dohSettingBean), new e(this, dohSettingBean), new f(this), f62556d, this.f62557a).t0();
    }
}
