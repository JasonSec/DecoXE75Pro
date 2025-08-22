package com.tplink.tpm5.component.more.bandwidthenhance.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.libtputility.serialize.a;
import com.tplink.tpm5.component.more.bandwidthenhance.repository.bo.BandwidthEnhanceBean;
import io.reactivex.z;
import ol.g;

public class e extends d {

    /* renamed from: a  reason: collision with root package name */
    private BandwidthEnhanceBean f61380a;

    /* renamed from: b  reason: collision with root package name */
    private BandwidthEnhanceBean f61381b;

    /* renamed from: c  reason: collision with root package name */
    private final f0<k<BandwidthEnhanceBean>> f61382c = new f0<>();

    protected e(c cVar) {
        super(cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ BandwidthEnhanceBean m(long j10, Boolean bool) throws Exception {
        r(j10);
        return this.f61380a;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ BandwidthEnhanceBean n(long j10, Throwable th2) throws Exception {
        return o(j10);
    }

    private BandwidthEnhanceBean o(long j10) {
        BandwidthEnhanceBean bandwidthEnhanceBean = this.f61381b;
        if (bandwidthEnhanceBean == null || j10 < bandwidthEnhanceBean.getTimestamp()) {
            return null;
        }
        this.f61381b.setEnableHt160(this.f61380a.isEnableHt160());
        this.f61381b.setTimestamp(this.f61380a.getTimestamp());
        return this.f61381b;
    }

    /* access modifiers changed from: private */
    /* renamed from: p */
    public BandwidthEnhanceBean l(long j10, boolean z10) {
        if (this.f61381b == null) {
            this.f61381b = new BandwidthEnhanceBean();
        }
        this.f61381b.setTimestamp(j10);
        this.f61381b.setEnableHt160(z10);
        return this.f61381b;
    }

    /* access modifiers changed from: private */
    public BandwidthEnhanceBean q(BandwidthEnhanceBean bandwidthEnhanceBean) {
        this.f61380a = bandwidthEnhanceBean;
        this.f61381b = (BandwidthEnhanceBean) a.a(bandwidthEnhanceBean);
        return this.f61380a;
    }

    private void r(long j10) {
        BandwidthEnhanceBean bandwidthEnhanceBean;
        if (this.f61380a == null) {
            bandwidthEnhanceBean = new BandwidthEnhanceBean(this.f61381b.isEnableHt160());
            this.f61380a = bandwidthEnhanceBean;
        } else if (j10 >= this.f61381b.getTimestamp()) {
            this.f61380a.setEnableHt160(this.f61381b.isEnableHt160());
            bandwidthEnhanceBean = this.f61380a;
        } else {
            return;
        }
        bandwidthEnhanceBean.setTimestamp(this.f61381b.getTimestamp());
    }

    public io.reactivex.a i(boolean z10) {
        long currentTimeMillis = System.currentTimeMillis();
        return postRequestForSet(r.V2, new BandwidthEnhanceBean(z10), Boolean.class, BandwidthEnhanceBean.class, Boolean.TRUE, new b(this, currentTimeMillis, z10), new c(this, currentTimeMillis), new d(this, currentTimeMillis), (String) null, this.f61382c).t0();
    }

    public z<BandwidthEnhanceBean> j() {
        return postRequestForGet(r.U2, null, BandwidthEnhanceBean.class, new a(this), (g<Throwable>) null, (String) null, this.f61382c).N1();
    }

    public LiveData<k<BandwidthEnhanceBean>> k() {
        return this.f61382c;
    }
}
