package com.tplink.tpm5.component.network.device.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.m0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSpeedBean;
import com.tplink.libtpnetwork.mesh.repository.c0;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.datasetting.repository.b;
import com.tplink.tpm5.component.more.datasetting.repository.bo.DataSettingBean;
import com.tplink.tpm5.component.more.hybridmesh.repository.a;
import com.tplink.tpm5.component.network.client.repository.k0;
import com.tplink.tpm5.component.smart.client.repository.r;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.TimeUnit;

public class e5 extends h {

    /* renamed from: m  reason: collision with root package name */
    private static final int f73795m = 2;

    /* renamed from: e  reason: collision with root package name */
    private final k0 f73796e;

    /* renamed from: f  reason: collision with root package name */
    private final r f73797f;

    /* renamed from: g  reason: collision with root package name */
    private final b f73798g;

    /* renamed from: h  reason: collision with root package name */
    private final a f73799h;

    /* renamed from: i  reason: collision with root package name */
    private final d0<DeviceSpeedBean> f73800i;

    /* renamed from: j  reason: collision with root package name */
    private final d0<Void> f73801j;

    /* renamed from: k  reason: collision with root package name */
    private final c0 f73802k;

    /* renamed from: l  reason: collision with root package name */
    private io.reactivex.disposables.b f73803l = null;

    public e5(@NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
        d0<DeviceSpeedBean> d0Var = new d0<>();
        this.f73800i = d0Var;
        d0<Void> d0Var2 = new d0<>();
        this.f73801j = d0Var2;
        k0 k0Var = (k0) t.a(this.f60585c, k0.class);
        this.f73796e = k0Var;
        this.f73797f = (r) t.a(this.f60585c, r.class);
        c0 c0Var = (c0) t.a(this.f60585c, c0.class);
        this.f73802k = c0Var;
        this.f73798g = (b) t.a(this.f60585c, b.class);
        this.f73799h = (a) t.a(this.f60585c, a.class);
        if (this.f60585c.U2()) {
            d0Var.r(c0Var.R(), new x4(this));
        }
        d0Var2.r(k0Var.m0(), new y4(this));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ e0 A(z zVar) throws Exception {
        return zVar;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u(Map map) {
        if (map != null) {
            this.f73800i.n((DeviceSpeedBean) map.get(this.f60585c.B()));
        } else {
            this.f73800i.n(null);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v(k kVar) {
        this.f73801j.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean w(Long l10) throws Exception {
        return this.f60585c.U2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ z x(Long l10) throws Exception {
        return p() ? this.f73798g.f() : s() ? this.f73799h.f() : this.f73802k.Q(Collections.singletonList(this.f60585c.B()));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 y(Throwable th2) throws Exception {
        if (!ta.a.f(th2)) {
            return z.just(Boolean.TRUE);
        }
        this.f73803l = null;
        return z.error(th2);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 z(z zVar) throws Exception {
        return zVar.flatMap(new d5(this));
    }

    public void B() {
        if (this.f60585c.U2()) {
            C();
            this.f73803l = z.timer(2, TimeUnit.SECONDS, io.reactivex.schedulers.b.d()).filter(new z4(this)).flatMap(new a5(this)).retryWhen(new b5(this)).repeatWhen(new c5()).subscribe();
        }
    }

    public void C() {
        io.reactivex.disposables.b bVar = this.f73803l;
        if (bVar != null && !bVar.isDisposed()) {
            this.f73803l.dispose();
            this.f73803l = null;
        }
    }

    public LiveData<Void> j() {
        return this.f73801j;
    }

    public LiveData<GenericNetwork> k() {
        return this.f60585c.w();
    }

    public LiveData<k<DataSettingBean>> l() {
        return this.f73798g.g();
    }

    public LiveData<DeviceSpeedBean> m() {
        return this.f73800i;
    }

    public LiveData<k<DataSettingBean>> n() {
        return this.f73799h.g();
    }

    public int o() {
        return this.f73796e.Q0() + this.f73797f.u0();
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        C();
        super.onCleared();
    }

    public boolean p() {
        return (this.f60585c.S1() && this.f60585c.j6() && this.f60585c.u2()) || this.f60585c.b5();
    }

    public boolean q() {
        return p() || s();
    }

    public boolean r() {
        return this.f60585c.t3();
    }

    public boolean s() {
        return this.f60585c.y4() && this.f60585c.I4();
    }

    public boolean t() {
        return this.f60585c.N() || this.f60585c.O();
    }
}
