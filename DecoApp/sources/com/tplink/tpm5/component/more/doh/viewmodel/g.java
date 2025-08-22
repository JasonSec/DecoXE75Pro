package com.tplink.tpm5.component.more.doh.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.doh.repository.bo.DnsType;
import com.tplink.tpm5.component.more.doh.repository.bo.DohSettingBean;
import io.reactivex.disposables.a;
import io.reactivex.disposables.b;
import java.util.Arrays;
import java.util.List;

public class g extends h {

    /* renamed from: l  reason: collision with root package name */
    private static final int f62610l = 3;

    /* renamed from: e  reason: collision with root package name */
    private final com.tplink.tpm5.component.more.doh.repository.h f62611e = ((com.tplink.tpm5.component.more.doh.repository.h) t.a(this.f60585c, com.tplink.tpm5.component.more.doh.repository.h.class));

    /* renamed from: f  reason: collision with root package name */
    private final List<String> f62612f = Arrays.asList(new String[]{"dns.google", "doh.pub", "dns.alidns.com", "doh.opendns.com"});

    /* renamed from: g  reason: collision with root package name */
    private final List<String> f62613g = Arrays.asList(new String[]{"8.8.8.8", "1.1.1.1", "dot.sb", "dns.adguard.com"});

    /* renamed from: h  reason: collision with root package name */
    private final a f62614h = new a();

    /* renamed from: i  reason: collision with root package name */
    private final SingleLiveEvent<Boolean> f62615i = new SingleLiveEvent<>();

    /* renamed from: j  reason: collision with root package name */
    private final SingleLiveEvent<Boolean> f62616j = new SingleLiveEvent<>();

    /* renamed from: k  reason: collision with root package name */
    private final f0<List<String>> f62617k = new f0<>();

    public g(@NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    private boolean r(List<String> list, List<String> list2) {
        if (list == null) {
            return !list2.isEmpty();
        }
        if (list.size() != list2.size()) {
            return true;
        }
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (!list.get(i10).equals(list2.get(i10))) {
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u(DohSettingBean dohSettingBean) throws Exception {
        this.f62617k.n(dohSettingBean.getUnavailableServer());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v(DohSettingBean dohSettingBean, boolean z10, DohSettingBean dohSettingBean2) throws Exception {
        if (dohSettingBean != null) {
            this.f62617k.n(dohSettingBean2.getUnavailableServer());
        }
        this.f62615i.n(Boolean.valueOf(z10));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w(Throwable th2) throws Exception {
        this.f62615i.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x(b bVar) throws Exception {
        this.f62616j.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y() throws Exception {
        this.f62616j.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z(Throwable th2) throws Exception {
        this.f62616j.n(Boolean.FALSE);
    }

    public void A(DohSettingBean dohSettingBean) {
        this.f62611e.u(dohSettingBean).R(new c(this)).N0(io.reactivex.schedulers.b.d()).L0(new d(this), new e(this));
        sk.c.k().v(a.b.X0, a.C0470a.A2, rd.b.a().z(dohSettingBean));
    }

    public void i() {
        this.f62614h.e();
        this.f62614h.b(this.f62611e.l((DohSettingBean) null, true).subscribeOn(io.reactivex.schedulers.b.d()).subscribe(new f(this)));
    }

    public void j(DohSettingBean dohSettingBean, boolean z10) {
        this.f62614h.e();
        this.f62614h.b(this.f62611e.l(dohSettingBean, false).subscribeOn(io.reactivex.schedulers.b.d()).subscribe(new a(this, dohSettingBean, z10), new b(this)));
    }

    public void k() {
        this.f62611e.m().subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
    }

    public LiveData<k<DohSettingBean>> l() {
        return this.f62611e.n();
    }

    public int m() {
        return 3;
    }

    public LiveData<Boolean> n() {
        return this.f62616j;
    }

    public List<String> o(String str) {
        return DnsType.DOT.equals(str) ? this.f62613g : this.f62612f;
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        this.f62614h.e();
        super.onCleared();
    }

    public LiveData<Boolean> p() {
        return this.f62615i;
    }

    public LiveData<List<String>> q() {
        return this.f62617k;
    }

    public boolean s() {
        return this.f60585c.d3();
    }

    public boolean t(boolean z10, String str, String str2, List<String> list) {
        if (this.f62611e.n().f() == null || this.f62611e.n().f().c() == null) {
            return z10;
        }
        DohSettingBean dohSettingBean = (DohSettingBean) this.f62611e.n().f().c();
        return z10 ? !dohSettingBean.isEnable() || dohSettingBean.getConfig() == null || !str.equals(dohSettingBean.getConfig().getDnsType()) || !str2.equals(dohSettingBean.getConfig().getDnsMode()) || r(dohSettingBean.getConfig().getDnsServer(), list) : dohSettingBean.isEnable();
    }
}
