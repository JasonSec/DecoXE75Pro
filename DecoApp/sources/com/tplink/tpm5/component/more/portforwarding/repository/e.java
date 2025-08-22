package com.tplink.tpm5.component.more.portforwarding.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.tpm5.component.more.portforwarding.repository.bo.PortForwardingBean;
import com.tplink.tpm5.component.more.portforwarding.repository.bo.PortForwardingIdBean;
import com.tplink.tpm5.component.more.portforwarding.repository.bo.result.PortForwardingListResult;
import io.reactivex.a;
import io.reactivex.z;
import java.util.concurrent.Callable;
import ol.g;
import ol.o;

public class e extends d {

    /* renamed from: c  reason: collision with root package name */
    private static final String f64235c = "PortForwardingModel";

    /* renamed from: d  reason: collision with root package name */
    private static final String f64236d = "mPortForwardingList";

    /* renamed from: e  reason: collision with root package name */
    private static final int f64237e = 16;

    /* renamed from: a  reason: collision with root package name */
    private PortForwardingListResult f64238a = new PortForwardingListResult();

    /* renamed from: b  reason: collision with root package name */
    private final f0<k<PortForwardingListResult>> f64239b = new f0<>();

    protected e(c cVar) {
        super(cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ PortForwardingListResult p(PortForwardingBean portForwardingBean, PortForwardingIdBean portForwardingIdBean) throws Exception {
        u(portForwardingBean, portForwardingIdBean);
        return this.f64238a;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ PortForwardingListResult q(String str, Boolean bool) throws Exception {
        this.f64238a.removePortForwardingItem(str);
        return this.f64238a;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ PortForwardingListResult r(PortForwardingListResult portForwardingListResult) throws Exception {
        this.f64238a = portForwardingListResult;
        return portForwardingListResult;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ PortForwardingListResult s(PortForwardingBean portForwardingBean, Boolean bool) throws Exception {
        this.f64238a.modifyPortForwardingItem(portForwardingBean);
        return this.f64238a;
    }

    private void u(PortForwardingBean portForwardingBean, PortForwardingIdBean portForwardingIdBean) {
        portForwardingBean.setPortForwardingId(portForwardingIdBean.getPortForwardingId());
        this.f64238a.addPortForwardingItem(portForwardingBean);
    }

    /* access modifiers changed from: protected */
    public String getModuleTag() {
        return f64235c;
    }

    public a i(PortForwardingBean portForwardingBean) {
        return postRequestForSet(r.f56447u1, portForwardingBean, PortForwardingIdBean.class, PortForwardingListResult.class, null, (Callable) null, new b(this, portForwardingBean), (o) null, f64236d, this.f64239b).t0();
    }

    public a j(String str) {
        return postRequestForSet(r.f56469w1, new PortForwardingIdBean(str), Boolean.class, PortForwardingListResult.class, Boolean.TRUE, (Callable) null, new d(this, str), (o) null, f64236d, this.f64239b).t0();
    }

    public z<PortForwardingListResult> k() {
        return postRequestForGet(r.f56436t1, null, PortForwardingListResult.class, new c(this), (g<Throwable>) null, f64236d, this.f64239b).N1();
    }

    public LiveData<k<PortForwardingListResult>> l() {
        return this.f64239b;
    }

    public int m() {
        PortForwardingListResult portForwardingListResult = this.f64238a;
        if (portForwardingListResult == null) {
            return 16;
        }
        return portForwardingListResult.getMaxCount();
    }

    public PortForwardingListResult n() {
        return this.f64238a;
    }

    public boolean o() {
        return this.f64238a.getPortForwardingList().size() >= m();
    }

    public a t(PortForwardingBean portForwardingBean) {
        return postRequestForSet(r.f56458v1, portForwardingBean, Boolean.class, PortForwardingListResult.class, Boolean.TRUE, (Callable) null, new a(this, portForwardingBean), (o) null, f64236d, this.f64239b).t0();
    }
}
