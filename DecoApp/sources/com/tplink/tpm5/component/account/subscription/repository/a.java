package com.tplink.tpm5.component.account.subscription.repository;

import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.cloud.nbu.repo.subscription.NbuBillingIntegratedRepository;
import com.tplink.apps.network.cloud.nbu.repo.subscription.n;
import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.nbu.bean.billing.ProductGroupInfoBean;
import com.tplink.nbu.bean.billing.ServiceBean;
import com.tplink.tpm5.component.account.subscription.repository.bo.AviraServiceFeatures;
import com.tplink.tpm5.component.account.subscription.repository.bo.AviraServiceStateParams;
import com.tplink.tpm5.component.account.subscription.repository.bo.HomeCareServiceStateParams;
import java.util.Iterator;
import java.util.Map;

public class a extends d {

    /* renamed from: a  reason: collision with root package name */
    private final n f59040a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f59041b;

    protected a(c cVar) {
        super(cVar);
        this.f59040a = (n) com.tplink.apps.network.cloud.c.a(cVar.g(), NbuBillingIntegratedRepository.class);
    }

    private boolean i() {
        ProductGroupInfoBean productGroupInfoBean;
        if (!((c) this.networkContext).P()) {
            return false;
        }
        k f10 = this.f59040a.e().f();
        ServiceBean.ServiceDeviceBean serviceDeviceBean = null;
        Map map = f10 == null ? null : (Map) f10.c();
        if (map != null && (productGroupInfoBean = (ProductGroupInfoBean) map.get("HOMECARE_PRO")) != null && productGroupInfoBean.getSupportedDevices() != null) {
            Iterator<ServiceBean.ServiceDeviceBean> it2 = productGroupInfoBean.getSupportedDevices().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                ServiceBean.ServiceDeviceBean next = it2.next();
                if (((c) this.networkContext).B().equals(next.getDeviceId())) {
                    serviceDeviceBean = next;
                    break;
                }
            }
        }
        return ((c) this.networkContext).h4() ? serviceDeviceBean == null || serviceDeviceBean.getState() != 1 : serviceDeviceBean != null && serviceDeviceBean.getState() == 1;
    }

    private boolean j() {
        return ((c) this.networkContext).e4() || ((c) this.networkContext).d4() || ((c) this.networkContext).s4();
    }

    private boolean k() {
        return ((c) this.networkContext).V3() && ((c) this.networkContext).f4();
    }

    public io.reactivex.a e(boolean z10) {
        return postRequestForSet(r.F3, new AviraServiceStateParams(z10), Boolean.class).t0();
    }

    public io.reactivex.a f() {
        return (i() || k()) ? postRequestForSet(r.G3, null, Boolean.class).t0() : io.reactivex.a.w();
    }

    public io.reactivex.a g() {
        Map<String, String> q12 = this.f59040a.q1();
        if (this.f59041b || q12.isEmpty()) {
            return io.reactivex.a.w();
        }
        this.f59041b = true;
        HomeCareServiceStateParams homeCareServiceStateParams = new HomeCareServiceStateParams();
        if (((c) this.networkContext).o4() || j()) {
            homeCareServiceStateParams.setAviraFeatures(new AviraServiceFeatures(q12.get(NbuBillingIntegratedRepository.f44051t), q12.get(NbuBillingIntegratedRepository.f44052u), q12.get(NbuBillingIntegratedRepository.f44053v)));
        } else {
            homeCareServiceStateParams.setAviraServiceStatus(q12.get(NbuBillingIntegratedRepository.f44050s));
        }
        return postRequestForSet(r.H3, homeCareServiceStateParams, Boolean.class).t0();
    }

    public long h() {
        return this.mNetworkDataStoreDAO.C(((c) this.networkContext).z());
    }

    public void l() {
        this.mNetworkDataStoreDAO.U0(((c) this.networkContext).z(), System.currentTimeMillis() / 1000);
    }
}
