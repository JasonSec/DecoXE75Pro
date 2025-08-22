package com.tplink.tpm5.component.more.firewall.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.firewall.repository.bo.FirewallBean;
import com.tplink.tpm5.component.more.firewall.repository.d;

public class b extends h {

    /* renamed from: e  reason: collision with root package name */
    private final d f62765e = ((d) t.a(this.f60585c, d.class));

    /* renamed from: f  reason: collision with root package name */
    private final f0<Boolean> f62766f = new f0<>();

    /* renamed from: g  reason: collision with root package name */
    private io.reactivex.disposables.b f62767g = null;

    public b(@NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h(Throwable th2) throws Exception {
        this.f62766f.n(Boolean.TRUE);
    }

    public LiveData<Boolean> d() {
        return this.f62766f;
    }

    public void e() {
        io.reactivex.disposables.b bVar = this.f62767g;
        if (bVar != null) {
            bVar.dispose();
            this.f62767g = null;
        }
        this.f62767g = this.f62765e.h().subscribe();
    }

    public LiveData<k<FirewallBean>> f() {
        return this.f62765e.i();
    }

    public boolean g() {
        return this.f60585c.I3();
    }

    public void i(FirewallBean firewallBean) {
        this.f62765e.m(firewallBean).O(new a(this)).J0();
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        io.reactivex.disposables.b bVar = this.f62767g;
        if (bVar != null) {
            bVar.dispose();
            this.f62767g = null;
        }
    }
}
