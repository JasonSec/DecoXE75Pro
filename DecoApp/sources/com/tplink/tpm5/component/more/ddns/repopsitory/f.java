package com.tplink.tpm5.component.more.ddns.repopsitory;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.tpm5.component.more.ddns.repopsitory.bo.DDNSInfoBean;
import com.tplink.tpm5.component.more.ddns.repopsitory.bo.DDNSSettingBean;
import io.reactivex.a;
import io.reactivex.z;
import java.util.concurrent.Callable;
import ol.g;

public class f extends d {

    /* renamed from: c  reason: collision with root package name */
    private static final String f62404c = "DDNSModel";

    /* renamed from: d  reason: collision with root package name */
    private static final String f62405d = "mDDNSSettingInfo";

    /* renamed from: a  reason: collision with root package name */
    private DDNSSettingBean f62406a = new DDNSSettingBean();

    /* renamed from: b  reason: collision with root package name */
    private final f0<k<DDNSSettingBean>> f62407b = new f0<>();

    protected f(c cVar) {
        super(cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ DDNSSettingBean n(boolean z10, String str, Boolean bool) throws Exception {
        return w(z10, str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ DDNSSettingBean o(Throwable th2) throws Exception {
        return this.f62406a;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ DDNSSettingBean p(DDNSInfoBean dDNSInfoBean, Boolean bool) throws Exception {
        return u(dDNSInfoBean);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ DDNSSettingBean q(Throwable th2) throws Exception {
        return this.f62406a;
    }

    private DDNSSettingBean u(DDNSInfoBean dDNSInfoBean) {
        this.f62406a.setDdnsEnable(true);
        this.f62406a.setApChanged(false);
        this.f62406a.setDDNSInfo(dDNSInfoBean);
        return this.f62406a;
    }

    /* access modifiers changed from: private */
    public DDNSSettingBean v(DDNSSettingBean dDNSSettingBean) {
        this.f62406a = dDNSSettingBean;
        if (!dDNSSettingBean.isApChanged()) {
            t(true);
        }
        return this.f62406a;
    }

    private DDNSSettingBean w(boolean z10, String str) {
        this.f62406a.setDdnsEnable(true);
        this.f62406a.setApChanged(false);
        if (this.f62406a.getDDNSInfo() == null) {
            this.f62406a.setDDNSInfo(new DDNSInfoBean(z10, str));
        } else {
            this.f62406a.getDDNSInfo().setDdnsStatus(z10);
            this.f62406a.getDDNSInfo().setDomainName(str);
        }
        return this.f62406a;
    }

    /* access modifiers changed from: protected */
    public String getModuleTag() {
        return f62404c;
    }

    public z<DDNSSettingBean> j() {
        return postRequestForGet(r.B1, null, DDNSSettingBean.class, new a(this), (g<Throwable>) null, f62405d, this.f62407b).N1();
    }

    public LiveData<k<DDNSSettingBean>> k() {
        return this.f62407b;
    }

    public DDNSSettingBean l() {
        return this.f62406a;
    }

    public boolean m() {
        return this.mAccountDataStoreDAO.w(((c) this.networkContext).g().d().getCloudUserName());
    }

    public a r(DDNSInfoBean dDNSInfoBean) {
        return postRequestForSet(r.C1, dDNSInfoBean, Boolean.class, DDNSSettingBean.class, Boolean.TRUE, (Callable) null, new b(this, dDNSInfoBean), new c(this), f62405d, this.f62407b).t0();
    }

    public a s(boolean z10, String str) {
        return postRequestForSet(r.C1, new DDNSInfoBean(z10, str), Boolean.class, DDNSSettingBean.class, Boolean.TRUE, (Callable) null, new d(this, z10, str), new e(this), f62405d, this.f62407b).t0();
    }

    public void t(boolean z10) {
        this.mAccountDataStoreDAO.S(((c) this.networkContext).g().d().getCloudUserName(), z10);
    }
}
