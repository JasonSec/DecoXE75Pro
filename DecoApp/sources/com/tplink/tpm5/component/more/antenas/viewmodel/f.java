package com.tplink.tpm5.component.more.antenas.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.antenas.repository.bo.AntennaSwitchBean;
import com.tplink.tpm5.component.more.antenas.repository.d;
import io.reactivex.disposables.b;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

public class f extends h {

    /* renamed from: e  reason: collision with root package name */
    private final d f61206e = ((d) t.a(this.f60585c, l()));

    /* renamed from: f  reason: collision with root package name */
    private final f0<Boolean> f61207f = new f0<>();

    /* renamed from: g  reason: collision with root package name */
    private final List<String> f61208g = new ArrayList();

    public f(@NotNull @NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ AntennaSwitchBean t(k kVar) {
        if (kVar == null) {
            return null;
        }
        return (AntennaSwitchBean) kVar.c();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean u(GenericNetwork genericNetwork) {
        return Boolean.valueOf(!this.f60585c.G());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v(b bVar) throws Exception {
        this.f61207f.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w(AntennaSwitchBean antennaSwitchBean, AntennaSwitchBean antennaSwitchBean2) throws Exception {
        this.f61207f.n(Boolean.TRUE);
        A(antennaSwitchBean2.getRebootDevices());
        p.t().D2(antennaSwitchBean.isEnable(), true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x(AntennaSwitchBean antennaSwitchBean, Throwable th2) throws Exception {
        this.f61207f.n(Boolean.FALSE);
        p.t().D2(antennaSwitchBean.isEnable(), false);
    }

    public void A(List<String> list) {
        if (list != null) {
            this.f61208g.clear();
            this.f61208g.addAll(list);
        }
    }

    public void h() {
        this.f61206e.getAntennaSwitchResult().subscribe();
    }

    public LiveData<AntennaSwitchBean> i() {
        return r0.b(this.f61206e.getAntennasSwitchEvent(), new a());
    }

    public LiveData<Boolean> j() {
        return this.f61207f;
    }

    public LiveData<Boolean> k() {
        return r0.b(this.f60585c.w(), new b(this));
    }

    /* access modifiers changed from: protected */
    public Class<? extends d> l() {
        return d.class;
    }

    public List<String> m() {
        return this.f61208g;
    }

    public boolean n() {
        return this.f61208g.contains(this.f60585c.B());
    }

    public boolean o() {
        return this.f60585c.C3();
    }

    public boolean p() {
        if (this.f61206e.getAntennasSwitchEvent() == null || this.f61206e.getAntennasSwitchEvent().f() == null || this.f61206e.getAntennasSwitchEvent().f().c() == null) {
            return false;
        }
        return ((AntennaSwitchBean) this.f61206e.getAntennasSwitchEvent().f().c()).isEnable();
    }

    public boolean q() {
        return this.f61206e.isExternalAntennasFirstIn();
    }

    public boolean r() {
        return this.f60585c.o0();
    }

    public boolean s() {
        return this.f60585c.P();
    }

    public void y(AntennaSwitchBean antennaSwitchBean) {
        this.f61206e.setAntennaSwitchInfo(antennaSwitchBean).doOnSubscribe(new c(this)).subscribe(new d(this, antennaSwitchBean), new e(this, antennaSwitchBean));
    }

    public void z(boolean z10) {
        this.f61206e.setExternalAntennasFirstIn(z10);
    }
}
