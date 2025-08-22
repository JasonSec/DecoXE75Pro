package com.tplink.tpm5.component.network.qos.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.tplink.apps.data.qos.dpi.model.b;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent;
import com.tplink.tpm5.component.network.qos.repository.bo.BandWidthBean;
import com.tplink.tpm5.component.network.qos.repository.bo.EnumBandwidthMode;
import io.reactivex.a;
import io.reactivex.z;
import ol.g;

public class e extends d {

    /* renamed from: e  reason: collision with root package name */
    private static final String f74358e = "BandWidthModel";

    /* renamed from: f  reason: collision with root package name */
    private static final String f74359f = "BandWidthBean";

    /* renamed from: a  reason: collision with root package name */
    private BandWidthBean f74360a;

    /* renamed from: b  reason: collision with root package name */
    private BandWidthBean f74361b;

    /* renamed from: c  reason: collision with root package name */
    private final f0<k<BandWidthBean>> f74362c = new f0<>();

    /* renamed from: d  reason: collision with root package name */
    private final SingleLiveEvent<Boolean> f74363d = new SingleLiveEvent<>();

    protected e(c cVar) {
        super(cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ BandWidthBean n(BandWidthBean bandWidthBean) throws Exception {
        this.f74360a = bandWidthBean;
        return j();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ BandWidthBean o(BandWidthBean bandWidthBean) throws Exception {
        BandWidthBean bandWidthBean2 = this.f74360a;
        if (bandWidthBean2 == null) {
            this.f74360a = bandWidthBean.clone();
        } else {
            this.f74361b = bandWidthBean2.clone();
            this.f74360a.setEnable(bandWidthBean.isEnable());
            this.f74360a.setHasSetBandwidth(bandWidthBean.isHasSetBandwidth());
            this.f74360a.setDownstreamBandwidth(bandWidthBean.getDownstreamBandwidth());
            this.f74360a.setUpstreamBandwidth(bandWidthBean.getUpstreamBandwidth());
            if (bandWidthBean.getBandwidthMode() != null) {
                this.f74360a.setBandwidthMode(bandWidthBean.getBandwidthMode());
            }
            if (bandWidthBean.getNetworkServices() != null && this.f74360a.isSupportServicePriority()) {
                this.f74360a.setNetworkServices(bandWidthBean.getNetworkServices());
            }
        }
        return j();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ BandWidthBean p(Boolean bool) throws Exception {
        this.f74363d.n(Boolean.TRUE);
        return j();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ BandWidthBean q(Throwable th2) throws Exception {
        BandWidthBean bandWidthBean = this.f74361b;
        if (bandWidthBean != null) {
            this.f74360a = bandWidthBean.clone();
        }
        return j();
    }

    private void s(BandWidthBean bandWidthBean, b bVar) {
        bandWidthBean.setHasSetBandwidth(bVar.s());
        bandWidthBean.setEnable(bVar.d());
        Integer c10 = bVar.c();
        Integer e10 = bVar.e();
        if (c10 != null && c10.intValue() > 0) {
            bandWidthBean.setDownstreamBandwidth(c10.intValue());
        }
        if (e10 != null && e10.intValue() > 0) {
            bandWidthBean.setUpstreamBandwidth(e10.intValue());
        }
    }

    /* access modifiers changed from: protected */
    public String getModuleTag() {
        return f74358e;
    }

    public z<BandWidthBean> i() {
        return postRequestForGet(r.Y1, null, BandWidthBean.class, new d(this), (g<Throwable>) null, f74359f, this.f74362c).N1();
    }

    public BandWidthBean j() {
        BandWidthBean bandWidthBean = this.f74360a;
        if (bandWidthBean != null) {
            return bandWidthBean.clone();
        }
        return null;
    }

    public BandWidthBean k(b bVar, BandWidthBean bandWidthBean) {
        if (!(bVar == null || bandWidthBean == null)) {
            s(bandWidthBean, bVar);
        }
        return bandWidthBean;
    }

    public LiveData<Boolean> l() {
        return this.f74363d;
    }

    public LiveData<k<BandWidthBean>> m() {
        return this.f74362c;
    }

    public a r(BandWidthBean bandWidthBean) {
        if (bandWidthBean.getBandwidthMode() == null) {
            bandWidthBean.setBandwidthMode(EnumBandwidthMode.CUSTOM);
        }
        return postRequestForSet(r.Z1, bandWidthBean, Boolean.class, BandWidthBean.class, Boolean.TRUE, new a(this, bandWidthBean), new b(this), new c(this), f74359f, this.f74362c).t0();
    }
}
