package com.tplink.tpm5.component.more.wifischedule.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.libtputility.serialize.a;
import com.tplink.tpm5.component.more.wifischedule.repository.bo.WifiScheduleBean;
import io.reactivex.z;
import ol.g;

public class e extends d {

    /* renamed from: d  reason: collision with root package name */
    private static final String f70888d = "WifiSchedule";

    /* renamed from: e  reason: collision with root package name */
    private static final String f70889e = "mWifiScheduleBean";

    /* renamed from: a  reason: collision with root package name */
    private WifiScheduleBean f70890a = null;

    /* renamed from: b  reason: collision with root package name */
    private WifiScheduleBean f70891b = null;

    /* renamed from: c  reason: collision with root package name */
    private final f0<k<WifiScheduleBean>> f70892c = new f0<>();

    protected e(c cVar) {
        super(cVar);
    }

    /* access modifiers changed from: private */
    public WifiScheduleBean k(WifiScheduleBean wifiScheduleBean) {
        this.f70890a = wifiScheduleBean;
        this.f70891b = (WifiScheduleBean) a.a(wifiScheduleBean);
        return this.f70890a;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ WifiScheduleBean m(Boolean bool) throws Exception {
        WifiScheduleBean wifiScheduleBean = (WifiScheduleBean) a.a(this.f70890a);
        this.f70891b = wifiScheduleBean;
        return wifiScheduleBean;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ WifiScheduleBean n(Throwable th2) throws Exception {
        WifiScheduleBean wifiScheduleBean = (WifiScheduleBean) a.a(this.f70891b);
        this.f70890a = wifiScheduleBean;
        return wifiScheduleBean;
    }

    /* access modifiers changed from: private */
    /* renamed from: p */
    public WifiScheduleBean l(WifiScheduleBean wifiScheduleBean) {
        if (this.f70890a == null) {
            this.f70890a = new WifiScheduleBean();
        }
        if (wifiScheduleBean != null) {
            this.f70890a.setEnable(wifiScheduleBean.isEnable());
            if (wifiScheduleBean.getTimeBegin() != null) {
                this.f70890a.setTimeBegin(wifiScheduleBean.getTimeBegin());
            }
            if (wifiScheduleBean.getTimeEnd() != null) {
                this.f70890a.setTimeEnd(wifiScheduleBean.getTimeEnd());
            }
            if (wifiScheduleBean.isEnableBand24() != null) {
                this.f70890a.setEnableBand24(wifiScheduleBean.isEnableBand24());
            }
        }
        return this.f70890a;
    }

    /* access modifiers changed from: protected */
    public String getModuleTag() {
        return f70888d;
    }

    public LiveData<k<WifiScheduleBean>> i() {
        return this.f70892c;
    }

    public z<WifiScheduleBean> j() {
        return postRequestForGet(r.f56307h7, null, WifiScheduleBean.class, new a(this), (g<Throwable>) null, f70889e, this.f70892c).N1();
    }

    public io.reactivex.a o(WifiScheduleBean wifiScheduleBean) {
        return postRequestForSet(r.f56319i7, wifiScheduleBean, Boolean.class, WifiScheduleBean.class, Boolean.TRUE, new b(this, wifiScheduleBean), new c(this), new d(this), f70889e, this.f70892c).t0();
    }
}
