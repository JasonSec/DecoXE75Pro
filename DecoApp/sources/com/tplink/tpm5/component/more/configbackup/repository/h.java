package com.tplink.tpm5.component.more.configbackup.repository;

import androidx.lifecycle.LiveData;
import com.tplink.apps.extensions.livedata.SingleLiveEvent2;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.tpm5.component.more.configbackup.repository.bo.params.ConfigBackupParams;
import com.tplink.tpm5.component.more.configbackup.repository.bo.result.ConfigBackupAutoResult;
import com.tplink.tpm5.component.more.configbackup.repository.bo.result.ConfigBackupFileResult;
import com.tplink.tpm5.component.more.configbackup.repository.bo.result.ConfigBackupSetResult;
import io.reactivex.disposables.b;
import io.reactivex.z;
import xd.a;

public class h extends d {

    /* renamed from: a  reason: collision with root package name */
    private final SingleLiveEvent2<k<ConfigBackupAutoResult>> f61929a = new SingleLiveEvent2<>();

    /* renamed from: b  reason: collision with root package name */
    private ConfigBackupAutoResult f61930b;

    protected h(c cVar) {
        super(cVar);
    }

    private String r(String str, String str2) {
        return a.r(str + "_" + str2);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s(b bVar) throws Exception {
        this.f61929a.n(k.k(null));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t(ConfigBackupAutoResult configBackupAutoResult) throws Exception {
        this.f61930b = configBackupAutoResult;
        this.f61929a.n(k.m(configBackupAutoResult));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u(Throwable th2) throws Exception {
        this.f61929a.n(k.a(null, th2));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ ConfigBackupAutoResult v(Boolean bool) throws Exception {
        ConfigBackupAutoResult configBackupAutoResult = new ConfigBackupAutoResult();
        configBackupAutoResult.setEnable(bool);
        this.f61930b = configBackupAutoResult;
        this.f61929a.n(k.m(configBackupAutoResult));
        return configBackupAutoResult;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w(boolean z10) throws Exception {
        ConfigBackupAutoResult configBackupAutoResult = new ConfigBackupAutoResult(Boolean.valueOf(z10));
        this.f61930b = configBackupAutoResult;
        this.f61929a.n(k.m(configBackupAutoResult));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x(ConfigBackupAutoResult configBackupAutoResult) throws Exception {
        A(((c) this.networkContext).z(), configBackupAutoResult.isEnable());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y(boolean z10) throws Exception {
        ConfigBackupAutoResult configBackupAutoResult = new ConfigBackupAutoResult(Boolean.valueOf(z10));
        this.f61930b = configBackupAutoResult;
        this.f61929a.n(k.m(configBackupAutoResult));
    }

    public void A(String str, boolean z10) {
        this.mNetworkDataStoreDAO.y0(str, z10);
    }

    public io.reactivex.a B(boolean z10) {
        ConfigBackupAutoResult configBackupAutoResult = new ConfigBackupAutoResult(Boolean.valueOf(z10));
        return ((c) this.networkContext).r2() ? postRequestForSet(r.f56286fa, configBackupAutoResult, Boolean.class).Q(new e(this, z10)).t0() : io.reactivex.a.V(new f(this, configBackupAutoResult)).M(new g(this, z10)).N0(io.reactivex.schedulers.b.d());
    }

    public z<ConfigBackupSetResult> C(String str, String str2, String str3) {
        return postRequestForSet(r.f56262da, new ConfigBackupParams(r(str2, str3), str), ConfigBackupSetResult.class).N1();
    }

    public void D(boolean z10) {
        this.mAccountDataStoreDAO.J(z10);
    }

    public z<Boolean> l(String str) {
        return this.mNetworkDataStoreDAO.l(str);
    }

    public z<ConfigBackupAutoResult> m() {
        return ((c) this.networkContext).r2() ? postRequestForGet(r.f56274ea, null, ConfigBackupAutoResult.class).U(new a(this)).V(new b(this)).S(new c(this)).N1() : l(((c) this.networkContext).z()).map(new d(this));
    }

    public ConfigBackupAutoResult n() {
        return this.f61930b;
    }

    public LiveData<k<ConfigBackupAutoResult>> o() {
        return this.f61929a;
    }

    public z<ConfigBackupFileResult> p() {
        return postRequestForGet((short) r.f56250ca, new ConfigBackupParams(r(((c) this.networkContext).g().d().getAccountId(), ((c) this.networkContext).x())), ConfigBackupFileResult.class, 75).N1();
    }

    public z<Boolean> q() {
        return this.mAccountDataStoreDAO.l();
    }

    public void z(String str) {
        this.mNetworkDataStoreDAO.q0(str, true);
    }
}
