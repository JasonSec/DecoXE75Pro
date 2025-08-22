package com.tplink.tpm5.component.network.qos.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.r0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.libtputility.serialize.a;
import com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode;
import com.tplink.tpm5.component.network.qos.repository.bo.QosBean;
import io.reactivex.disposables.b;
import io.reactivex.z;
import java.util.concurrent.Callable;
import ol.g;

public class m extends d {

    /* renamed from: f  reason: collision with root package name */
    private static final String f74370f = "qosModel";

    /* renamed from: g  reason: collision with root package name */
    private static final String f74371g = "mLocalQosBean";

    /* renamed from: a  reason: collision with root package name */
    private QosBean f74372a;

    /* renamed from: b  reason: collision with root package name */
    private QosBean f74373b = new QosBean();

    /* renamed from: c  reason: collision with root package name */
    private EnumQosMode f74374c = null;

    /* renamed from: d  reason: collision with root package name */
    private volatile boolean f74375d = false;

    /* renamed from: e  reason: collision with root package name */
    private final f0<k<QosBean>> f74376e = new f0<>();

    protected m(c cVar) {
        super(cVar);
        loadFromDatabase(f74371g, QosBean.class).p1(new l(this));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ QosBean q(k kVar) {
        if (kVar == null) {
            return null;
        }
        return (QosBean) kVar.c();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ QosBean r(QosBean qosBean) throws Exception {
        if (qosBean.getQosMode() != null) {
            this.f74373b.setQosMode(qosBean.getQosMode());
        }
        if (qosBean.getCustomDetail() != null) {
            this.f74373b.setCustomDetail(qosBean.getCustomDetail());
        }
        this.f74372a = (QosBean) a.a(this.f74373b);
        return this.f74373b;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s(QosBean qosBean) throws Exception {
        this.f74373b = qosBean.clone();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ QosBean t(Boolean bool) throws Exception {
        return this.f74373b;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ QosBean u(Throwable th2) throws Exception {
        QosBean qosBean = this.f74372a;
        if (qosBean != null) {
            this.f74373b = qosBean;
            this.f74374c = qosBean.getQosMode();
        }
        return this.f74373b;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v(b bVar) throws Exception {
        this.f74375d = true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w() throws Exception {
        this.f74375d = false;
    }

    /* access modifiers changed from: protected */
    public String getModuleTag() {
        return f74370f;
    }

    public EnumQosMode l() {
        return this.f74374c;
    }

    public QosBean m() {
        return this.f74373b;
    }

    public LiveData<QosBean> n() {
        return r0.b(this.f74376e, new k());
    }

    public z<QosBean> o() {
        return postRequestForGet(r.f56276f0, null, QosBean.class, new f(this), (g<Throwable>) null, f74371g, this.f74376e).N1();
    }

    public boolean p() {
        return this.f74375d;
    }

    public io.reactivex.a x(QosBean qosBean) {
        if (qosBean.getQosMode() == EnumQosMode.CUSTOM) {
            this.f74373b = qosBean.clone();
        } else {
            this.f74373b.setQosMode(qosBean.getQosMode());
        }
        this.f74372a = this.f74373b.clone();
        this.f74374c = qosBean.getQosMode();
        return postRequestForSet(r.f56288g0, qosBean, Boolean.class, QosBean.class, Boolean.TRUE, (Callable) null, new g(this), new h(this), f74371g, this.f74376e).U(new i(this)).P(new j(this)).t0();
    }
}
