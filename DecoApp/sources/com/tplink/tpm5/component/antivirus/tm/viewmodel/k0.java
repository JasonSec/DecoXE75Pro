package com.tplink.tpm5.component.antivirus.tm.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.s;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.antivirus.tm.repository.bo.EnumTMPSecurityModuleStatus;
import com.tplink.tpm5.component.antivirus.tm.repository.bo.HistoryInfoBean;
import com.tplink.tpm5.component.antivirus.tm.repository.bo.result.CategoryOrRuleListResult;
import com.tplink.tpm5.component.antivirus.tm.repository.bo.result.HistoryListResult;
import com.tplink.tpm5.component.antivirus.tm.repository.bo.result.SettingInfoResult;
import com.tplink.tpm5.component.antivirus.tm.repository.w;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import io.reactivex.disposables.b;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import wf.a;

public class k0 extends h {

    /* renamed from: e  reason: collision with root package name */
    private final w f60059e = ((w) t.a(this.f60585c, w.class));

    /* renamed from: f  reason: collision with root package name */
    private final com.tplink.tpm5.component.network.client.repository.k0 f60060f = ((com.tplink.tpm5.component.network.client.repository.k0) t.a(this.f60585c, com.tplink.tpm5.component.network.client.repository.k0.class));

    /* renamed from: g  reason: collision with root package name */
    private final f0<Boolean> f60061g = new f0<>();

    /* renamed from: h  reason: collision with root package name */
    private final f0<Boolean> f60062h = new f0<>();

    /* renamed from: i  reason: collision with root package name */
    private final f0<Integer> f60063i = new f0<>();

    /* renamed from: j  reason: collision with root package name */
    private b f60064j = null;

    public k0(@NotNull @NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N(b bVar) throws Exception {
        this.f60063i.q(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O(String str) throws Exception {
        this.f60063i.n(0);
        p.t().S(str, K() ? "homecare_advanced" : "tm");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P(Throwable th2) throws Exception {
        if (th2 instanceof TMPException) {
            this.f60063i.n(Integer.valueOf(((TMPException) th2).getErrCode()));
        } else {
            this.f60063i.n(1);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q(b bVar) throws Exception {
        this.f60061g.q(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R() throws Exception {
        this.f60061g.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S(Throwable th2) throws Exception {
        this.f60061g.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ List U(HistoryListResult historyListResult) {
        ArrayList arrayList = new ArrayList();
        if (historyListResult == null) {
            return arrayList;
        }
        for (HistoryInfoBean next : historyListResult.getHistoryList()) {
            a aVar = new a();
            aVar.m(next.getBlockedHost());
            aVar.o(next.getCategoryOrRuleId());
            aVar.n(next.getCategoryOrRule());
            aVar.p(next.getClient());
            if (vd.b.o(next.getClient())) {
                z(aVar, next.getClient());
            } else {
                aVar.t(next.getClient());
            }
            aVar.s(next.getEventId());
            aVar.u(next.getOwner());
            aVar.v(next.getTimestamp());
            aVar.x(next.getType());
            arrayList.add(aVar);
        }
        Collections.sort(arrayList, new a0());
        return arrayList;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V() throws Exception {
        this.f60062h.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W(HistoryListResult historyListResult) throws Exception {
        this.f60061g.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X(Throwable th2) throws Exception {
        this.f60061g.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y(b bVar) throws Exception {
        b bVar2 = this.f60064j;
        if (bVar2 != null && !bVar2.isDisposed()) {
            this.f60064j.dispose();
        }
        this.f60064j = bVar;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z(b bVar) throws Exception {
        this.f60061g.q(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a0() throws Exception {
        this.f60061g.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b0(Throwable th2) throws Exception {
        this.f60061g.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c0(b bVar) throws Exception {
        this.f60063i.q(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d0() throws Exception {
        this.f60063i.n(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e0(Throwable th2) throws Exception {
        if (th2 instanceof TMPException) {
            this.f60063i.n(Integer.valueOf(((TMPException) th2).getErrCode()));
        } else {
            this.f60063i.n(1);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f0() throws Exception {
        p.t().P1((c) this.f60059e.getNetworkContext(), this.f60059e.O().getModulesStatus(), false);
    }

    private List<String> w(String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        return arrayList;
    }

    private void z(a aVar, String str) {
        if (str != null) {
            for (ClientBean next : this.f60060f.d0()) {
                if (next.getMac().equals(str)) {
                    aVar.q(next.getClientType());
                    aVar.t(next.getName());
                }
            }
        }
    }

    public CategoryOrRuleListResult A() {
        return this.f60059e.E();
    }

    public CategoryOrRuleListResult B() {
        return this.f60059e.F();
    }

    public LiveData<List<a>> C() {
        return r0.b(this.f60059e.H(), new w(this));
    }

    public LiveData<Boolean> D() {
        return this.f60061g;
    }

    public void E() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f60059e.x0(getApplication(), this.f60585c.O() || this.f60585c.N()));
        arrayList.add(this.f60059e.B0(getApplication(), true));
        z.mergeDelayError(arrayList, 1).doAfterTerminate(new g0(this)).subscribe();
    }

    public void F() {
        this.f60059e.K().subscribe(new e0(this), new f0(this));
    }

    public void G() {
        this.f60059e.M().doOnSubscribe(new v(this)).subscribe();
    }

    public LiveData<SettingInfoResult> H() {
        return this.f60059e.Q();
    }

    public int I() {
        return this.f60059e.T();
    }

    public LiveData<Integer> J() {
        return this.f60063i;
    }

    public boolean K() {
        return this.f60585c.s4();
    }

    public boolean L(String str) {
        return this.f60059e.C(str);
    }

    public boolean M() {
        return this.f60585c.G7();
    }

    public void g0(int i10) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(i10));
        this.f60059e.s0(arrayList).R(new s(this)).L0(new t(this), new u(this));
    }

    public void h0(String str) {
        this.f60059e.t0(w(str)).R(new x(this)).L0(new y(this), new z(this));
    }

    public void i0(boolean z10, boolean z11, boolean z12) {
        this.f60059e.v0(z10 ? EnumTMPSecurityModuleStatus.ENABLE : EnumTMPSecurityModuleStatus.DISABLE, z11 ? EnumTMPSecurityModuleStatus.ENABLE : EnumTMPSecurityModuleStatus.DISABLE, z12 ? EnumTMPSecurityModuleStatus.ENABLE : EnumTMPSecurityModuleStatus.DISABLE).K0(new d0(this));
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        b bVar = this.f60064j;
        if (bVar != null) {
            bVar.dispose();
            this.f60064j = null;
        }
    }

    public void v(String str) {
        if (L(str)) {
            this.f60063i.q(Integer.valueOf(s.a.J0));
        } else {
            this.f60059e.A(w(str)).R(new h0(this)).L0(new i0(this, str), new j0(this));
        }
    }

    public void x() {
        this.f60059e.B().R(new r(this)).L0(new b0(this), new c0(this));
    }

    public LiveData<Boolean> y() {
        return this.f60062h;
    }
}
