package com.tplink.tpm5.component.more.wireless.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessChannelLimitsBean;
import io.reactivex.a;
import io.reactivex.z;
import java.util.concurrent.Callable;
import ol.g;

public class m extends d {

    /* renamed from: a  reason: collision with root package name */
    private WirelessChannelLimitsBean f71016a = new WirelessChannelLimitsBean();

    /* renamed from: b  reason: collision with root package name */
    private final f0<k<WirelessChannelLimitsBean>> f71017b = new f0<>();

    protected m(c cVar) {
        super(cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ WirelessChannelLimitsBean k(WirelessChannelLimitsBean wirelessChannelLimitsBean) throws Exception {
        this.f71016a = wirelessChannelLimitsBean;
        return wirelessChannelLimitsBean;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ WirelessChannelLimitsBean l(WirelessChannelLimitsBean wirelessChannelLimitsBean, Boolean bool) throws Exception {
        this.f71016a = wirelessChannelLimitsBean;
        return wirelessChannelLimitsBean;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ WirelessChannelLimitsBean m(Throwable th2) throws Exception {
        return this.f71016a;
    }

    public z<WirelessChannelLimitsBean> h() {
        return postRequestForGet(r.J6, null, WirelessChannelLimitsBean.class, new l(this), (g<Throwable>) null, (String) null, this.f71017b).N1();
    }

    public z<Long> i() {
        return this.mNetworkDataStoreDAO.o();
    }

    public LiveData<k<WirelessChannelLimitsBean>> j() {
        return this.f71017b;
    }

    public a n(WirelessChannelLimitsBean wirelessChannelLimitsBean) {
        return postRequestForSet(r.K6, wirelessChannelLimitsBean, Boolean.class, WirelessChannelLimitsBean.class, Boolean.TRUE, (Callable) null, new j(this, wirelessChannelLimitsBean), new k(this), (String) null, this.f71017b).t0();
    }

    public void o(long j10) {
        this.mNetworkDataStoreDAO.B0(j10);
    }
}
