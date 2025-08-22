package com.tplink.tpm5.component.network.device.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.repository.bo.device.params.DeviceNickParams;
import com.tplink.libtpnetwork.mesh.repository.c0;
import com.tplink.tpm5.component.core.h;
import io.reactivex.disposables.b;
import org.jetbrains.annotations.NotNull;
import ta.a;

public class b3 extends h {

    /* renamed from: e  reason: collision with root package name */
    private final c0 f73774e = ((c0) t.a(this.f60585c, c0.class));

    /* renamed from: f  reason: collision with root package name */
    private final f0<Integer> f73775f = new f0<>();

    public b3(@NotNull @NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j(b bVar) throws Exception {
        this.f73775f.q(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k() throws Exception {
        this.f73775f.n(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l(Throwable th2) throws Exception {
        f0<Integer> f0Var;
        int i10;
        if (a.f(th2)) {
            f0Var = this.f73775f;
            i10 = 9999;
        } else if (th2 instanceof TMPException) {
            this.f73775f.n(Integer.valueOf(((TMPException) th2).getErrCode()));
            return;
        } else {
            f0Var = this.f73775f;
            i10 = 1;
        }
        f0Var.n(Integer.valueOf(i10));
    }

    public LiveData<GenericNetwork> f() {
        return this.f60585c.w();
    }

    public LiveData<Integer> g() {
        return this.f73775f;
    }

    public boolean h() {
        return this.f60585c.c3();
    }

    public boolean i() {
        return this.f60585c.W5();
    }

    public void m(DeviceNickParams deviceNickParams) {
        this.f73774e.N0(deviceNickParams).R(new y2(this)).L0(new z2(this), new a3(this));
    }
}
