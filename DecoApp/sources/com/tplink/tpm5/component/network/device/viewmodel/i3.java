package com.tplink.tpm5.component.network.device.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.apps.network.cloud.c;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.cloud.bean.account.result.CheckPasswordV2Result;
import com.tplink.cloud.define.CloudException;
import com.tplink.libtpnetwork.cloud.basic.repository.TCAccountRepository;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.repository.s1;
import com.tplink.tpm5.component.core.h;
import io.reactivex.disposables.b;
import org.jetbrains.annotations.NotNull;

public class i3 extends h {

    /* renamed from: e  reason: collision with root package name */
    private final TCAccountRepository f73855e = ((TCAccountRepository) c.a(this.f60585c.g(), TCAccountRepository.class));

    /* renamed from: f  reason: collision with root package name */
    private final s1 f73856f = ((s1) t.a(this.f60585c, s1.class));

    /* renamed from: g  reason: collision with root package name */
    private f0<Integer> f73857g = new f0<>();

    /* renamed from: h  reason: collision with root package name */
    private f0<Integer> f73858h = new f0<>();

    public i3(@NotNull @NonNull Application application, m0 m0Var, com.tplink.libtpnetwork.mesh.context.c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m(b bVar) throws Exception {
        this.f73857g.q(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n(CheckPasswordV2Result checkPasswordV2Result) throws Exception {
        this.f73857g.n(Integer.valueOf(Integer.parseInt(checkPasswordV2Result.getErrorCode())));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o(Throwable th2) throws Exception {
        if (th2 instanceof CloudException) {
            this.f73857g.n(Integer.valueOf(((CloudException) th2).getErrCode()));
        } else {
            this.f73857g.n(-1);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p(b bVar) throws Exception {
        this.f73858h.q(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q(Throwable th2) throws Exception {
        if (th2 instanceof TMPException) {
            this.f73858h.n(Integer.valueOf(((TMPException) th2).getErrCode()));
        } else {
            this.f73858h.n(1);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r() throws Exception {
        this.f73855e.V4(this.f60585c.C());
        this.f73858h.n(0);
    }

    public void i(String str) {
        this.f73855e.b1(this.f60585c.g().d().getCloudUserName(), str).subscribeOn(io.reactivex.schedulers.b.d()).doOnSubscribe(new f3(this)).subscribe(new g3(this), new h3(this));
    }

    public String j() {
        return this.f60585c.g().d().getCloudUserName();
    }

    public LiveData<Integer> k() {
        return this.f73858h;
    }

    public LiveData<Integer> l() {
        return this.f73857g;
    }

    public void s(String str) {
        this.f73856f.o1(str).R(new c3(this)).O(new d3(this)).M(new e3(this)).J0();
    }
}
