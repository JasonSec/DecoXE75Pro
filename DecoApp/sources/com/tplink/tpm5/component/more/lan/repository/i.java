package com.tplink.tpm5.component.more.lan.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.tpm5.component.more.lan.repository.bo.DHCPServerBean;
import com.tplink.tpm5.component.more.lan.repository.bo.LanIPBean;
import com.tplink.tpm5.component.more.lan.repository.bo.params.LanIPParam;
import com.tplink.tpm5.component.more.lan.repository.bo.results.LanIPResult;
import io.reactivex.a;
import io.reactivex.z;
import ol.g;
import vd.b;

public class i extends d {

    /* renamed from: e  reason: collision with root package name */
    private static final String f63596e = "AdvancedV2Model";

    /* renamed from: f  reason: collision with root package name */
    private static final String f63597f = "mDHCPInfo";

    /* renamed from: g  reason: collision with root package name */
    private static final String f63598g = "mLanIPInfo";

    /* renamed from: a  reason: collision with root package name */
    private DHCPServerBean f63599a = new DHCPServerBean();

    /* renamed from: b  reason: collision with root package name */
    private LanIPResult f63600b = new LanIPResult();

    /* renamed from: c  reason: collision with root package name */
    private final f0<k<DHCPServerBean>> f63601c = new f0<>();

    /* renamed from: d  reason: collision with root package name */
    private final f0<k<LanIPResult>> f63602d = new f0<>();

    protected i(c cVar) {
        super(cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ LanIPResult A(LanIPBean lanIPBean, Throwable th2) throws Exception {
        if (lanIPBean != null) {
            this.f63600b.setLanIPBean(lanIPBean);
        }
        return this.f63600b.clone();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ DHCPServerBean t(DHCPServerBean dHCPServerBean) throws Exception {
        this.f63599a = dHCPServerBean;
        return dHCPServerBean.clone();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ LanIPResult u(LanIPResult lanIPResult) throws Exception {
        this.f63600b = lanIPResult;
        return lanIPResult.clone();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ DHCPServerBean v(DHCPServerBean dHCPServerBean) throws Exception {
        this.f63599a.setStartIP(dHCPServerBean.getStartIP());
        this.f63599a.setEndIP(dHCPServerBean.getEndIP());
        this.f63599a.setPrimaryDNS(dHCPServerBean.getPrimaryDNS());
        this.f63599a.setSecondaryDNS(dHCPServerBean.getSecondaryDNS());
        return this.f63599a.clone();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ DHCPServerBean w(Boolean bool) throws Exception {
        return this.f63599a.clone();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ DHCPServerBean x(DHCPServerBean dHCPServerBean, Throwable th2) throws Exception {
        this.f63599a = dHCPServerBean;
        return dHCPServerBean.clone();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ LanIPResult y(LanIPBean lanIPBean) throws Exception {
        ((c) this.networkContext).F(Boolean.TRUE);
        this.f63600b.setLanIPBean(lanIPBean);
        return this.f63600b.clone();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ LanIPResult z(Boolean bool) throws Exception {
        return this.f63600b.clone();
    }

    public a B(DHCPServerBean dHCPServerBean) {
        return postRequestForSet(r.T1, dHCPServerBean, Boolean.class, DHCPServerBean.class, Boolean.TRUE, new a(this, dHCPServerBean), new b(this), new c(this, this.f63599a.clone()), f63597f, this.f63601c).t0();
    }

    public a C(LanIPBean lanIPBean) {
        return postRequestForSet(r.R1, new LanIPParam(lanIPBean), Boolean.class, LanIPResult.class, Boolean.TRUE, new d(this, lanIPBean), new e(this), new f(this, this.f63600b.getLanIPBean() != null ? this.f63600b.getLanIPBean().clone() : null), f63598g, this.f63602d).t0();
    }

    /* access modifiers changed from: protected */
    public String getModuleTag() {
        return f63596e;
    }

    public LiveData<k<DHCPServerBean>> m() {
        return this.f63601c;
    }

    public z<DHCPServerBean> n() {
        return postRequestForGet(r.S1, null, DHCPServerBean.class, new h(this), (g<Throwable>) null, f63597f, this.f63601c).N1();
    }

    public z<LanIPResult> o() {
        return postRequestForGet(r.Q1, null, LanIPResult.class, new g(this), (g<Throwable>) null, f63598g, this.f63602d).N1();
    }

    public LanIPResult p() {
        return this.f63600b;
    }

    public LiveData<k<LanIPResult>> q() {
        return this.f63602d;
    }

    public boolean r(String str) {
        LanIPBean lanIPBean = this.f63600b.getLanIPBean();
        if (lanIPBean != null) {
            if ((b.a(str) & b.a(lanIPBean.getMask())) != (b.a(lanIPBean.getMask()) & b.a(lanIPBean.getIp()))) {
                return true;
            }
        }
        int a10 = b.a(str);
        return a10 < b.a(this.f63599a.getStartIP()) || a10 > b.a(this.f63599a.getEndIP());
    }

    public boolean s(String str) {
        LanIPBean lanIPBean = this.f63600b.getLanIPBean();
        if (lanIPBean == null) {
            return false;
        }
        return (b.a(str) & b.a(lanIPBean.getMask())) == (b.a(lanIPBean.getMask()) & b.a(lanIPBean.getIp()));
    }
}
