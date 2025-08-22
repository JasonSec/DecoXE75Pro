package com.tplink.tpm5.component.network.device.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.tplink.apps.extensions.rx.b;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.cloud.repository.f;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.MeshNetworkManager;
import com.tplink.libtpnetwork.mesh.repository.bo.device.result.DeviceGatewayResult;
import com.tplink.libtpnetwork.mesh.repository.c0;
import com.tplink.libtpwifi.l;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.easymesh.repository.bo.EasyMeshInfoBean;
import com.tplink.tpm5.component.more.easymesh.repository.d;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class m1 extends h {

    /* renamed from: i  reason: collision with root package name */
    private static final int f73881i = 2;

    /* renamed from: j  reason: collision with root package name */
    private static final int f73882j = 3000;

    /* renamed from: k  reason: collision with root package name */
    private static final int f73883k = 10;

    /* renamed from: e  reason: collision with root package name */
    private final c0 f73884e = ((c0) t.a(this.f60585c, c0.class));

    /* renamed from: f  reason: collision with root package name */
    private final d f73885f = ((d) t.a(this.f60585c, d.class));

    /* renamed from: g  reason: collision with root package name */
    private final f0<Integer> f73886g = new f0<>();

    /* renamed from: h  reason: collision with root package name */
    private final f0<Boolean> f73887h = new f0<>();

    class a extends b {
        a(int i10, int i11) {
            super(i10, i11);
        }

        /* renamed from: d */
        public boolean test(Throwable th2) {
            return l.s().A(m1.this.f60585c.u().L());
        }
    }

    public m1(@NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ List r(GenericNetwork genericNetwork) {
        ArrayList arrayList = new ArrayList();
        if (genericNetwork != null) {
            for (GenericDevice next : genericNetwork.j()) {
                lj.b bVar = new lj.b(next);
                bVar.C(this.f60585c.Z2(4) ? ld.b.p0(next) : OnboardingDeviceModel.fromModelOrDefault(next.getDeviceModel()).isDefaultSupportGateway());
                if (o() && next.getTmpDevice() != null) {
                    bVar.y(Boolean.valueOf(ld.b.f0(next)));
                }
                if (bVar.l() || (bVar.m() && bVar.q())) {
                    arrayList.add(bVar);
                }
            }
        }
        return arrayList;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s(Throwable th2) throws Exception {
        this.f73887h.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t() throws Exception {
        this.f73887h.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u(io.reactivex.disposables.b bVar) throws Exception {
        this.f73886g.q(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v(DeviceGatewayResult deviceGatewayResult) throws Exception {
        this.f73886g.n(Integer.valueOf(deviceGatewayResult.getWaitTime()));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w(Throwable th2) throws Exception {
        this.f73886g.n(-1);
    }

    public LiveData<List<lj.b>> j() {
        return r0.b(this.f60585c.w(), new l1(this));
    }

    public List<GenericDevice> k() {
        return this.f60585c.i();
    }

    public LiveData<Integer> l() {
        return this.f73886g;
    }

    public LiveData<Boolean> m() {
        return this.f73887h;
    }

    public boolean n() {
        return (this.f73885f.h().f() == null || this.f73885f.h().f().c() == null || !((EasyMeshInfoBean) this.f73885f.h().f().c()).isEnable()) ? false : true;
    }

    public boolean o() {
        return this.f60585c.x3();
    }

    public boolean p() {
        return this.f73884e.f0();
    }

    public boolean q() {
        return this.f60585c.Y3();
    }

    public void setGateway(String str) {
        this.f73884e.M0(str).doOnSubscribe(new i1(this)).subscribe(new j1(this), new k1(this));
    }

    public void x(String str) {
        ((MeshNetworkManager) f.a(this.f60392b, MeshNetworkManager.class)).N2(getApplication(), str).d1().timeout(10, TimeUnit.SECONDS).retryWhen(new a(2, 3000)).doOnError(new g1(this)).doOnComplete(new h1(this)).subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
    }
}
