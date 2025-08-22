package com.tplink.tpm5.component.more.ddns.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.cloud.c;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.global.MeshNetworkManager;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.ddns.repopsitory.bo.DDNSInfoBean;
import com.tplink.tpm5.component.more.ddns.repopsitory.bo.DDNSSettingBean;
import com.tplink.tpm5.component.more.ddns.repopsitory.f;
import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;

public class v extends h {

    /* renamed from: e  reason: collision with root package name */
    private final MeshNetworkManager f62516e = ((MeshNetworkManager) c.a(this.f60585c.g(), MeshNetworkManager.class));

    /* renamed from: f  reason: collision with root package name */
    private final f f62517f = ((f) t.a(this.f60585c, f.class));

    /* renamed from: g  reason: collision with root package name */
    private final f0<Boolean> f62518g = new f0<>();

    /* renamed from: h  reason: collision with root package name */
    private final f0<Boolean> f62519h = new f0<>();

    /* renamed from: i  reason: collision with root package name */
    private final f0<Integer> f62520i = new f0<>();

    /* renamed from: j  reason: collision with root package name */
    private b f62521j = null;

    public v(@NotNull @NonNull Application application, m0 m0Var, com.tplink.libtpnetwork.mesh.context.c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C(b bVar) throws Exception {
        if (this.f62517f.k().f() == null || this.f62517f.k().f().c() == null) {
            this.f62518g.q(null);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D() throws Exception {
        this.f62518g.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E(DDNSSettingBean dDNSSettingBean) throws Exception {
        this.f62518g.n(Boolean.TRUE);
        U(dDNSSettingBean);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F(Throwable th2) throws Exception {
        this.f62518g.n(Boolean.valueOf(this.f62516e.isCloudAvailable()));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G(DDNSSettingBean dDNSSettingBean) throws Exception {
        if (!(dDNSSettingBean == null || dDNSSettingBean.getDDNSInfo() == null || !"connecting".equals(dDNSSettingBean.getDDNSInfo().getConnectionStatus()))) {
            S();
        }
        U(dDNSSettingBean);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H(boolean z10) throws Exception {
        this.f62520i.n(0);
        if (z10) {
            S();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I(Throwable th2) throws Exception {
        if (th2 instanceof TMPException) {
            this.f62520i.n(Integer.valueOf(((TMPException) th2).getErrCode()));
        } else {
            this.f62520i.n(1);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J(b bVar) throws Exception {
        this.f62519h.q(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K() throws Exception {
        this.f62519h.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L() throws Exception {
        this.f62519h.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M(Throwable th2) throws Exception {
        this.f62519h.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N(b bVar) throws Exception {
        this.f62520i.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 O(Long l10) throws Exception {
        return this.f62517f.j();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean P() throws Exception {
        DDNSSettingBean t10 = t();
        if (t10 == null || t10.getDDNSInfo() == null) {
            return false;
        }
        return !"connecting".equals(t10.getDDNSInfo().getConnectionStatus());
    }

    private void U(DDNSSettingBean dDNSSettingBean) {
        if (dDNSSettingBean != null) {
            p.t().r2(this.f60585c, dDNSSettingBean.isDdnsEnable());
        }
    }

    private DDNSSettingBean t() {
        return this.f62517f.l();
    }

    public boolean A() {
        return this.f60585c.x2(3);
    }

    public boolean B(boolean z10, boolean z11, String str, String str2, String str3, String str4, String str5, Integer num, boolean z12) {
        DDNSInfoBean dDNSInfoBean;
        DDNSSettingBean t10 = t();
        if (t10 != null) {
            dDNSInfoBean = t10.getDDNSInfo();
            if (z10 != t10.isApChanged()) {
                return true;
            }
        } else {
            dDNSInfoBean = null;
        }
        if (dDNSInfoBean == null || dDNSInfoBean.isDdnsStatus() != z11) {
            return true;
        }
        if (!z11) {
            return false;
        }
        if (!Objects.equals(str, dDNSInfoBean.getMode())) {
            return true;
        }
        if (DDNSInfoBean.DDNSMode.TP_LINK.equals(str) && !Objects.equals(dDNSInfoBean.getDomainName(), str3.toLowerCase())) {
            return true;
        }
        if (!"dynamic".equals(str) || (Objects.equals(dDNSInfoBean.getUsername(), str4) && Objects.equals(dDNSInfoBean.getPassword(), str5) && Objects.equals(dDNSInfoBean.getDomainName(), str2.toLowerCase()) && Objects.equals(dDNSInfoBean.getUpdateInterval(), num))) {
            return DDNSInfoBean.DDNSMode.NO_IP.equals(str) && (!Objects.equals(dDNSInfoBean.getUsername(), str4) || !Objects.equals(dDNSInfoBean.getPassword(), str5) || !Objects.equals(dDNSInfoBean.getDomainName(), str2.toLowerCase()) || !Objects.equals(dDNSInfoBean.getUpdateInterval(), num) || !Objects.equals(dDNSInfoBean.getWanBinding(), Boolean.valueOf(z12)));
        }
        return true;
    }

    public void Q(DDNSInfoBean dDNSInfoBean) {
        this.f62517f.r(dDNSInfoBean).R(new o(this)).L0(new p(this, dDNSInfoBean.isDdnsStatus()), new q(this));
    }

    public void R(boolean z10, String str) {
        this.f62517f.s(z10, str).R(new i(this)).N(new j(this)).L0(new k(this), new l(this));
    }

    public void S() {
        b bVar = this.f62521j;
        if (bVar == null || bVar.isDisposed()) {
            this.f62521j = z.timer(3000, TimeUnit.MILLISECONDS).flatMap(new h(this)).retry(1).repeatUntil(new m(this)).subscribe();
        }
    }

    public void T() {
        b bVar = this.f62521j;
        if (bVar != null) {
            bVar.dispose();
            this.f62521j = null;
        }
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        T();
    }

    public LiveData<Boolean> q() {
        return this.f62518g;
    }

    public LiveData<Integer> r() {
        return this.f62520i;
    }

    public void s() {
        if (y()) {
            this.f62517f.j().doOnSubscribe(new r(this)).doOnDispose(new s(this)).subscribe(new t(this), new u(this));
        }
    }

    public LiveData<k<DDNSSettingBean>> u() {
        return this.f62517f.k();
    }

    public LiveData<Boolean> v() {
        return this.f62519h;
    }

    public void w() {
        DDNSSettingBean t10 = t();
        if (y() && t10 != null && t10.getDDNSInfo() != null && "connecting".equals(t10.getDDNSInfo().getConnectionStatus())) {
            this.f62517f.j().subscribe(new n(this));
        }
    }

    public String x() {
        return this.f60585c.B();
    }

    public boolean y() {
        return this.f60585c.q6();
    }

    public boolean z() {
        return this.f60585c.v2();
    }
}
