package com.tplink.tpm5.component.antivirus.tm.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.antivirus.tm.repository.bo.EnumTMPSecurityModuleStatus;
import com.tplink.tpm5.component.antivirus.tm.repository.bo.result.SettingInfoResult;
import com.tplink.tpm5.component.antivirus.tm.repository.w;
import com.tplink.tpm5.component.core.h;
import io.reactivex.android.schedulers.a;
import io.reactivex.disposables.b;
import org.jetbrains.annotations.NotNull;

public class q extends h {

    /* renamed from: e  reason: collision with root package name */
    private final w f60076e = ((w) t.a(this.f60585c, w.class));

    /* renamed from: f  reason: collision with root package name */
    private final f0<Boolean> f60077f = new f0<>();

    /* renamed from: g  reason: collision with root package name */
    private b f60078g = null;

    public q(@NotNull @NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n(b bVar) throws Exception {
        b bVar2 = this.f60078g;
        if (bVar2 != null && !bVar2.isDisposed()) {
            this.f60078g.dispose();
        }
        this.f60078g = bVar;
        this.f60077f.q(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o(SettingInfoResult settingInfoResult) throws Exception {
        this.f60077f.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p(Throwable th2) throws Exception {
        this.f60077f.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q() throws Exception {
        p.t().P1((c) this.f60076e.getNetworkContext(), this.f60076e.O().getModulesStatus(), false);
    }

    public void g() {
        this.f60076e.M().doOnSubscribe(new m(this)).subscribe(new n(this), new o(this));
    }

    public LiveData<SettingInfoResult> h() {
        return this.f60076e.Q();
    }

    public LiveData<Boolean> i() {
        return this.f60077f;
    }

    public void j() {
        this.f60076e.N().subscribe();
    }

    public boolean k() {
        return this.f60585c.F7(2);
    }

    public boolean l() {
        return this.f60585c.s4();
    }

    public boolean m() {
        return this.f60585c.G7();
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        b bVar = this.f60078g;
        if (bVar != null) {
            bVar.dispose();
            this.f60078g = null;
        }
    }

    public void r(boolean z10, boolean z11, boolean z12) {
        this.f60076e.v0(z10 ? EnumTMPSecurityModuleStatus.ENABLE : EnumTMPSecurityModuleStatus.DISABLE, z11 ? EnumTMPSecurityModuleStatus.ENABLE : EnumTMPSecurityModuleStatus.DISABLE, z12 ? EnumTMPSecurityModuleStatus.ENABLE : EnumTMPSecurityModuleStatus.DISABLE).K0(new l(this));
    }

    public void s() {
        this.f60076e.z0().r0(a.c()).L(new p(this)).J0();
    }
}
