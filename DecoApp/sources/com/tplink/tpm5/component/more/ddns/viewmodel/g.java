package com.tplink.tpm5.component.more.ddns.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.b;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.ddns.repopsitory.bo.DDNSSettingBean;
import com.tplink.tpm5.component.more.ddns.repopsitory.f;
import io.reactivex.android.schedulers.a;
import org.jetbrains.annotations.NotNull;

public class g extends h {

    /* renamed from: i  reason: collision with root package name */
    public static final int f62495i = 10;

    /* renamed from: j  reason: collision with root package name */
    public static final int f62496j = 11;

    /* renamed from: e  reason: collision with root package name */
    private final f f62497e;

    /* renamed from: f  reason: collision with root package name */
    private final f0<Integer> f62498f = new f0<>();

    /* renamed from: g  reason: collision with root package name */
    private final d0<String> f62499g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f62500h;

    public g(@NotNull @NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
        d0<String> d0Var = new d0<>();
        this.f62499g = d0Var;
        this.f62500h = false;
        f fVar = (f) t.a(this.f60585c, f.class);
        this.f62497e = fVar;
        d0Var.r(fVar.k(), new a(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k(k kVar) {
        if (!this.f62500h) {
            DDNSSettingBean dDNSSettingBean = kVar != null ? (DDNSSettingBean) kVar.c() : null;
            String str = "";
            if (!(dDNSSettingBean == null || dDNSSettingBean.getDDNSInfo() == null || dDNSSettingBean.getDDNSInfo().getDomainName() == null)) {
                String domainName = dDNSSettingBean.getDDNSInfo().getDomainName();
                try {
                    str = domainName.substring(0, domainName.lastIndexOf(b.f21610u));
                } catch (IndexOutOfBoundsException unused) {
                }
            }
            this.f62499g.q(str);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l(io.reactivex.disposables.b bVar) throws Exception {
        this.f62500h = true;
        this.f62498f.q(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m() throws Exception {
        this.f62498f.n(1);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n() throws Exception {
        this.f62500h = false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o() throws Exception {
        this.f62498f.q(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p(Throwable th2) throws Exception {
        if (th2 instanceof TMPException) {
            this.f62498f.q(Integer.valueOf(((TMPException) th2).getErrCode()));
        } else {
            this.f62498f.q(1);
        }
    }

    public LiveData<String> i() {
        return this.f62499g;
    }

    public LiveData<Integer> j() {
        return this.f62498f;
    }

    public void q(String str) {
        if (!str.substring(0, str.lastIndexOf(b.f21610u)).matches("^[0-9a-zA-Z][0-9a-zA-Z-]*$")) {
            this.f62498f.q(11);
        } else {
            this.f62497e.s(true, str).r0(a.c()).R(new b(this)).N(new c(this)).L(new d(this)).L0(new e(this), new f(this));
        }
    }
}
