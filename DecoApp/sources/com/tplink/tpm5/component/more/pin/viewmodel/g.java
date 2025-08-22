package com.tplink.tpm5.component.more.pin.viewmodel;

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
import com.tplink.tpm5.component.more.pin.repository.bo.PinSettingsBean;
import com.tplink.tpm5.component.more.pin.repository.j;
import org.jetbrains.annotations.NotNull;

public class g extends h {

    /* renamed from: e  reason: collision with root package name */
    private final j f64203e = ((j) t.a(this.f60585c, j()));

    /* renamed from: f  reason: collision with root package name */
    private final f0<Boolean> f64204f = new f0<>();

    public g(@NotNull @NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean r(GenericNetwork genericNetwork) {
        return Boolean.valueOf(o());
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ PinSettingsBean s(k kVar) {
        if (kVar == null) {
            return null;
        }
        return (PinSettingsBean) kVar.c();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t(PinSettingsBean pinSettingsBean) throws Exception {
        this.f64204f.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u(Throwable th2) throws Exception {
        this.f64204f.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v(boolean z10) throws Exception {
        this.f64204f.n(Boolean.TRUE);
        p.t().Q1(z10, true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w(boolean z10, Throwable th2) throws Exception {
        this.f64204f.n(Boolean.FALSE);
        p.t().Q1(z10, false);
    }

    public LiveData<Boolean> i() {
        return r0.b(this.f60585c.w(), new a(this));
    }

    /* access modifiers changed from: protected */
    public Class<? extends j> j() {
        return j.class;
    }

    public LiveData<PinSettingsBean> k() {
        return r0.b(this.f64203e.u(), new f());
    }

    public LiveData<Boolean> l() {
        return this.f64204f;
    }

    public void m() {
        this.f64203e.t().subscribe(new b(this), new c(this));
    }

    public boolean n() {
        return this.f60585c.o0();
    }

    public boolean o() {
        return !this.f60585c.G();
    }

    public boolean p() {
        return this.f60585c.P6();
    }

    public boolean q() {
        return this.f60585c.P();
    }

    public void x(boolean z10) {
        this.f64203e.F(new PinSettingsBean(z10)).L0(new d(this, z10), new e(this, z10));
    }
}
