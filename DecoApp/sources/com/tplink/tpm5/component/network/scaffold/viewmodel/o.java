package com.tplink.tpm5.component.network.scaffold.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.analysis.bean.EasyMeshAnalysisBean;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.easymesh.repository.bo.EasyMeshInfoBean;
import com.tplink.tpm5.component.more.easymesh.repository.d;
import com.tplink.tpm5.component.more.wireless.repository.MeshWirelessRepository;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessHostBean;
import io.reactivex.disposables.b;

public class o extends h {

    /* renamed from: e  reason: collision with root package name */
    private final d f75073e = ((d) t.a(this.f60585c, d.class));

    /* renamed from: f  reason: collision with root package name */
    private final MeshWirelessRepository f75074f = ((MeshWirelessRepository) t.a(this.f60585c, MeshWirelessRepository.class));

    /* renamed from: g  reason: collision with root package name */
    private final SingleLiveEvent<Boolean> f75075g = new SingleLiveEvent<>();

    /* renamed from: h  reason: collision with root package name */
    private final SingleLiveEvent<Boolean> f75076h = new SingleLiveEvent<>();

    public o(@NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o(b bVar) throws Exception {
        this.f75075g.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p() throws Exception {
        this.f75075g.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q(Throwable th2) throws Exception {
        this.f75075g.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r(b bVar) throws Exception {
        this.f75076h.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s() throws Exception {
        this.f75076h.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t(Throwable th2) throws Exception {
        this.f75076h.n(Boolean.FALSE);
    }

    public void i() {
        this.f75073e.l(new EasyMeshInfoBean(true)).R(new i(this)).N0(io.reactivex.schedulers.b.d()).L0(new j(this), new k(this));
    }

    public LiveData<Boolean> j() {
        return this.f75075g;
    }

    public LiveData<Boolean> k() {
        return this.f75076h;
    }

    public boolean l() {
        k f10 = this.f75073e.h().f();
        return (f10 == null || f10.c() == null || !((EasyMeshInfoBean) f10.c()).isEnable()) ? false : true;
    }

    public boolean m() {
        WirelessHostBean k02 = this.f75074f.k0();
        return k02 != null && "wpa3".equals(k02.getEncryptionMode());
    }

    public boolean n() {
        WirelessHostBean k02 = this.f75074f.k0();
        return k02 != null && k02.isEnableHideSSID();
    }

    public void u() {
        WirelessHostBean l02 = this.f75074f.l0(MeshWirelessRepository.f70962i);
        if (l02 != null) {
            l02.setEnableHideSSID(Boolean.FALSE);
        }
        WirelessHostBean l03 = this.f75074f.l0(MeshWirelessRepository.f70963j);
        if (l03 != null) {
            l03.setEnableHideSSID(Boolean.FALSE);
        }
        WirelessHostBean l04 = this.f75074f.l0(MeshWirelessRepository.f70964k);
        if (l04 != null) {
            l04.setEnableHideSSID(Boolean.FALSE);
        }
        this.f75074f.P1(l02, l03, l04).R(new l(this)).N0(io.reactivex.schedulers.b.d()).L0(new m(this), new n(this));
    }

    public void v() {
        sk.c.k().v(a.b.f59273d1, a.C0470a.E5, new EasyMeshAnalysisBean(this.f60585c.r()).toString());
    }
}
