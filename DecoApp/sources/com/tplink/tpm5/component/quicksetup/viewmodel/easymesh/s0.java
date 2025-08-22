package com.tplink.tpm5.component.quicksetup.viewmodel.easymesh;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.apps.feature.parentalcontrols.onthego.viewmodel.g0;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent2;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsEasyMeshAliasBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsEasyMeshBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsNickNameBean;
import com.tplink.tpm5.component.quicksetup.repository.c;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.a;
import io.reactivex.e0;
import io.reactivex.schedulers.b;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class s0 extends a {

    /* renamed from: p  reason: collision with root package name */
    private static final int f78847p = 120;

    /* renamed from: q  reason: collision with root package name */
    private static final int f78848q = 3;

    /* renamed from: g  reason: collision with root package name */
    private final c f78849g;

    /* renamed from: h  reason: collision with root package name */
    private final io.reactivex.disposables.a f78850h = new io.reactivex.disposables.a();

    /* renamed from: i  reason: collision with root package name */
    private final f0<List<GenericDevice>> f78851i;

    /* renamed from: j  reason: collision with root package name */
    private final SingleLiveEvent2<Integer> f78852j;

    /* renamed from: k  reason: collision with root package name */
    private final SingleLiveEvent2<QsEasyMeshBean> f78853k;

    /* renamed from: l  reason: collision with root package name */
    private GenericDevice f78854l;

    /* renamed from: m  reason: collision with root package name */
    private QsEasyMeshBean f78855m;

    /* renamed from: n  reason: collision with root package name */
    private QsNickNameBean f78856n;

    /* renamed from: o  reason: collision with root package name */
    private volatile long f78857o;

    public s0(@NonNull Application application, m0 m0Var, com.tplink.libtpnetwork.mesh.context.c cVar, @Nullable MeshOnboardingCriteria meshOnboardingCriteria) {
        super(application, m0Var, cVar, meshOnboardingCriteria);
        f0<List<GenericDevice>> f0Var = new f0<>();
        this.f78851i = f0Var;
        this.f78852j = new SingleLiveEvent2<>();
        this.f78853k = new SingleLiveEvent2<>();
        this.f78857o = 0;
        this.f78849g = (c) t.a(this.f60585c, c.class);
        if (this.f60585c.j() != null) {
            GenericDevice j10 = this.f60585c.j();
            this.f78854l = j10;
            f0Var.q(Collections.singletonList(j10));
        }
        o();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A() throws Exception {
        this.f78852j.n(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B(Throwable th2) throws Exception {
        if (th2 instanceof TMPException) {
            this.f78852j.n(Integer.valueOf(((TMPException) th2).getErrCode()));
        } else {
            this.f78852j.n(1);
        }
    }

    private void o() {
        z subscribeOn = z.fromCallable(new p0(this)).subscribeOn(b.d());
        f0<List<GenericDevice>> f0Var = this.f78851i;
        Objects.requireNonNull(f0Var);
        subscribeOn.subscribe(new g0(f0Var));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ List t() throws Exception {
        ArrayList arrayList = new ArrayList();
        for (GenericDevice next : this.f60585c.u().j()) {
            if (ld.b.f0(next) && ld.b.q0(next)) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 u(QsEasyMeshBean qsEasyMeshBean) throws Exception {
        Exception exc;
        if (qsEasyMeshBean == null) {
            return z.empty();
        }
        int intValue = qsEasyMeshBean.getMaxScanningTime() != null ? qsEasyMeshBean.getMaxScanningTime().intValue() : 120;
        if (!"scanning".equals(qsEasyMeshBean.getStatus())) {
            this.f78855m = qsEasyMeshBean;
            this.f78853k.n(qsEasyMeshBean);
            exc = new Exception("Easy Mesh Finish");
        } else if ((System.currentTimeMillis() - this.f78857o) / 1000 <= ((long) intValue)) {
            return z.just(qsEasyMeshBean);
        } else {
            exc = new Exception("Easy Mesh Timeout");
        }
        return z.error((Throwable) exc);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x(Throwable th2) throws Exception {
        if (!"Easy Mesh Finish".equals(th2.getMessage())) {
            this.f78853k.n(null);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y() throws Exception {
        this.f78852j.n(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z(Throwable th2) throws Exception {
        this.f78852j.n(1);
    }

    public void C() {
        if (this.f78855m == null) {
            this.f78852j.n(1);
        }
        this.f78849g.z(new QsEasyMeshAliasBean(this.f78855m.getDeviceId(), this.f78855m.getDeviceMac(), this.f78856n)).N0(b.d()).L0(new q0(this), new r0(this));
    }

    public void D(QsNickNameBean qsNickNameBean) {
        this.f78856n = qsNickNameBean;
    }

    public void E(GenericDevice genericDevice) {
        this.f78854l = genericDevice;
    }

    public void F() {
        this.f78849g.G(new QsEasyMeshBean(this.f78854l.getDeviceId())).N0(b.d()).L0(new n0(this), new o0(this));
    }

    public void G() {
        this.f78849g.H(new QsEasyMeshBean(this.f78854l.getDeviceId())).N0(b.d()).J0();
    }

    public LiveData<QsEasyMeshBean> l() {
        return this.f78853k;
    }

    public LiveData<Integer> m() {
        return this.f78852j;
    }

    public String n() {
        QsEasyMeshBean qsEasyMeshBean = this.f78855m;
        return qsEasyMeshBean == null ? "" : qsEasyMeshBean.getDeviceMac();
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        if (this.f78850h.g() > 0) {
            G();
        }
        this.f78850h.e();
        super.onCleared();
    }

    public void p() {
        this.f78857o = System.currentTimeMillis();
        this.f78850h.e();
        this.f78850h.b(this.f78849g.k().flatMap(new k0(this)).repeatWhen(new l0()).doOnError(new m0(this)).subscribeOn(b.d()).subscribe());
    }

    public LiveData<List<GenericDevice>> q() {
        return this.f78851i;
    }

    public GenericDevice r() {
        return this.f78854l;
    }

    public OnboardingDeviceModel s() {
        return OnboardingDeviceModel.fromModelOrDefault(this.f78854l.getDeviceModel());
    }
}
