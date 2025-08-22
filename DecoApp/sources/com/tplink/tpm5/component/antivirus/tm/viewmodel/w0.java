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
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.antivirus.tm.repository.bo.EnumTMPSecurityModuleStatus;
import com.tplink.tpm5.component.antivirus.tm.repository.bo.WhitelistItemBean;
import com.tplink.tpm5.component.antivirus.tm.repository.bo.result.SettingInfoResult;
import com.tplink.tpm5.component.antivirus.tm.repository.w;
import com.tplink.tpm5.component.core.h;
import io.reactivex.disposables.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;

public class w0 extends h {

    /* renamed from: e  reason: collision with root package name */
    private final w f60089e = ((w) t.a(this.f60585c, w.class));

    /* renamed from: f  reason: collision with root package name */
    private final f0<Integer> f60090f = new f0<>();

    public w0(@NotNull @NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    private List<String> i(String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        return arrayList;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Boolean p(SettingInfoResult settingInfoResult) {
        return Boolean.valueOf(settingInfoResult != null && settingInfoResult.getModulesStatus().isMaliciousSitesBlocking());
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ List q(List list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList.add(((WhitelistItemBean) it2.next()).getWebsite());
            }
        }
        return arrayList;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r(b bVar) throws Exception {
        this.f60090f.q(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s() throws Exception {
        this.f60090f.n(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t(Throwable th2) throws Exception {
        if (th2 instanceof TMPException) {
            this.f60090f.n(Integer.valueOf(((TMPException) th2).getErrCode()));
        } else {
            this.f60090f.n(1);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u() throws Exception {
        p.t().P1((c) this.f60089e.getNetworkContext(), this.f60089e.O() == null ? null : this.f60089e.O().getModulesStatus(), false);
    }

    public LiveData<Boolean> j() {
        return r0.b(this.f60089e.Q(), new q0());
    }

    public LiveData<List<String>> k() {
        return r0.b(this.f60089e.S(), new v0());
    }

    public void l() {
        this.f60089e.N().subscribe();
    }

    public int m() {
        return this.f60089e.T();
    }

    public LiveData<Integer> n() {
        return this.f60090f;
    }

    public boolean o() {
        return this.f60089e.X();
    }

    public void v(String str) {
        this.f60089e.t0(i(str)).R(new r0(this)).L0(new s0(this), new t0(this));
    }

    public void w(boolean z10) {
        EnumTMPSecurityModuleStatus enumTMPSecurityModuleStatus;
        EnumTMPSecurityModuleStatus enumTMPSecurityModuleStatus2 = z10 ? EnumTMPSecurityModuleStatus.ENABLE : EnumTMPSecurityModuleStatus.DISABLE;
        EnumTMPSecurityModuleStatus enumTMPSecurityModuleStatus3 = EnumTMPSecurityModuleStatus.DISABLE;
        if (this.f60089e.O() == null || this.f60089e.P().getModulesStatus() == null) {
            enumTMPSecurityModuleStatus = enumTMPSecurityModuleStatus3;
        } else {
            enumTMPSecurityModuleStatus3 = this.f60089e.P().getModulesStatus().getIntrusionPreventionSystem();
            enumTMPSecurityModuleStatus = this.f60089e.P().getModulesStatus().getInfectedDevicePreventionBlocking();
        }
        this.f60089e.v0(enumTMPSecurityModuleStatus2, enumTMPSecurityModuleStatus3, enumTMPSecurityModuleStatus).K0(new u0(this));
    }
}
