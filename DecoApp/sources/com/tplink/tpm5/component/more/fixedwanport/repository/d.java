package com.tplink.tpm5.component.more.fixedwanport.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.tpm5.component.more.fixedwanport.repository.bo.FixedWanPortBean;
import io.reactivex.a;
import io.reactivex.g;
import java.util.ArrayList;

public class d extends com.tplink.libtpnetwork.mesh.context.base.d {

    /* renamed from: a  reason: collision with root package name */
    private FixedWanPortBean f63058a;

    /* renamed from: b  reason: collision with root package name */
    private final f0<FixedWanPortBean> f63059b = new f0<>();

    protected d(c cVar) {
        super(cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ g j(FixedWanPortBean fixedWanPortBean) throws Exception {
        this.f63058a = fixedWanPortBean;
        this.f63059b.n(fixedWanPortBean);
        return a.w();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k(int i10) throws Exception {
        if (this.f63058a == null) {
            FixedWanPortBean fixedWanPortBean = new FixedWanPortBean();
            this.f63058a = fixedWanPortBean;
            fixedWanPortBean.setPortList(new ArrayList());
        }
        this.f63058a.setFixedWanPort(Integer.valueOf(i10));
        this.f63059b.n(this.f63058a);
    }

    /* access modifiers changed from: private */
    /* renamed from: o */
    public void l(FixedWanPortBean fixedWanPortBean) {
        if (fixedWanPortBean != null) {
            if (this.f63058a == null) {
                FixedWanPortBean fixedWanPortBean2 = new FixedWanPortBean();
                this.f63058a = fixedWanPortBean2;
                fixedWanPortBean2.setPortList(new ArrayList());
            }
            if (fixedWanPortBean.getWanPortType() != null) {
                this.f63058a.setWanPortType(fixedWanPortBean.getWanPortType());
            }
            if (fixedWanPortBean.getFixedWanPort() != null) {
                this.f63058a.setFixedWanPort(fixedWanPortBean.getFixedWanPort());
            }
            this.f63059b.n(this.f63058a);
        }
    }

    public a h() {
        return postRequestForGet(r.f56485x6, null, FixedWanPortBean.class).e0(new a(this));
    }

    public LiveData<FixedWanPortBean> i() {
        return this.f63059b;
    }

    public a m(int i10) {
        return postRequestForSet(r.f56496y6, new FixedWanPortBean(i10), Boolean.class).t0().M(new c(this, i10));
    }

    public a n(FixedWanPortBean fixedWanPortBean) {
        return postRequestForSet(r.f56496y6, fixedWanPortBean, Boolean.class).t0().M(new b(this, fixedWanPortBean));
    }
}
