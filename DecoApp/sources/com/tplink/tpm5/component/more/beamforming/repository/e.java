package com.tplink.tpm5.component.more.beamforming.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.libtputility.serialize.a;
import com.tplink.tpm5.component.more.beamforming.repository.bo.BeamformingBean;
import io.reactivex.z;
import ol.g;

public class e extends d {

    /* renamed from: d  reason: collision with root package name */
    private static final String f61394d = "AdvancedV2Model";

    /* renamed from: e  reason: collision with root package name */
    private static final String f61395e = "mBeamformingInfo";

    /* renamed from: a  reason: collision with root package name */
    private BeamformingBean f61396a = new BeamformingBean();

    /* renamed from: b  reason: collision with root package name */
    private BeamformingBean f61397b;

    /* renamed from: c  reason: collision with root package name */
    private final f0<k<BeamformingBean>> f61398c = new f0<>();

    protected e(c cVar) {
        super(cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ BeamformingBean m(long j10, Boolean bool) throws Exception {
        r(j10);
        return this.f61396a;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ BeamformingBean n(long j10, Throwable th2) throws Exception {
        return o(j10);
    }

    private BeamformingBean o(long j10) {
        BeamformingBean beamformingBean = this.f61397b;
        if (beamformingBean == null || j10 < beamformingBean.getTimestamp()) {
            return null;
        }
        this.f61397b.setEnable(this.f61396a.isEnable());
        this.f61397b.setTimestamp(this.f61396a.getTimestamp());
        return this.f61397b;
    }

    /* access modifiers changed from: private */
    /* renamed from: p */
    public BeamformingBean l(long j10, boolean z10) {
        if (this.f61397b == null) {
            this.f61397b = new BeamformingBean();
        }
        this.f61397b.setTimestamp(j10);
        this.f61397b.setEnable(z10);
        return this.f61397b;
    }

    /* access modifiers changed from: private */
    public BeamformingBean q(BeamformingBean beamformingBean) {
        this.f61396a = beamformingBean;
        this.f61397b = (BeamformingBean) a.a(beamformingBean);
        return this.f61396a;
    }

    private void r(long j10) {
        BeamformingBean beamformingBean;
        if (this.f61396a == null) {
            beamformingBean = new BeamformingBean(this.f61397b.isEnable());
            this.f61396a = beamformingBean;
        } else if (j10 >= this.f61397b.getTimestamp()) {
            this.f61396a.setEnable(this.f61397b.isEnable());
            beamformingBean = this.f61396a;
        } else {
            return;
        }
        beamformingBean.setTimestamp(this.f61397b.getTimestamp());
    }

    /* access modifiers changed from: protected */
    public String getModuleTag() {
        return f61394d;
    }

    public io.reactivex.a i(boolean z10) {
        long currentTimeMillis = System.currentTimeMillis();
        return postRequestForSet(r.f56230b2, new BeamformingBean(z10), Boolean.class, BeamformingBean.class, Boolean.TRUE, new a(this, currentTimeMillis, z10), new b(this, currentTimeMillis), new c(this, currentTimeMillis), f61395e, this.f61398c).t0();
    }

    public z<BeamformingBean> j() {
        return postRequestForGet(r.f56218a2, null, BeamformingBean.class, new d(this), (g<Throwable>) null, f61395e, this.f61398c).N1();
    }

    public LiveData<k<BeamformingBean>> k() {
        return this.f61398c;
    }
}
