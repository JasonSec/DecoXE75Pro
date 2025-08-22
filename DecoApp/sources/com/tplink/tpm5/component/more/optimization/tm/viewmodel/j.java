package com.tplink.tpm5.component.more.optimization.tm.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.more.optimization.base.viewmodel.f;
import com.tplink.tpm5.component.more.optimization.tm.repository.b;
import com.tplink.tpm5.component.more.optimization.tm.repository.bo.NetworkOptimizeInfoResult;
import com.tplink.tpm5.component.more.optimization.tm.repository.bo.NetworkScanResult;
import io.reactivex.disposables.a;
import io.reactivex.e0;
import io.reactivex.g;
import io.reactivex.z;
import java.util.concurrent.TimeUnit;

public class j extends f {

    /* renamed from: s  reason: collision with root package name */
    private final b f64107s = ((b) t.a(this.f60585c, b.class));

    /* renamed from: t  reason: collision with root package name */
    private final a f64108t = new a();

    /* renamed from: u  reason: collision with root package name */
    private final f0<NetworkOptimizeInfoResult> f64109u = new f0<>();

    /* renamed from: v  reason: collision with root package name */
    private final f0<Integer> f64110v = new f0<>();

    public j(@NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public z<NetworkOptimizeInfoResult> S(Long l10) {
        return z.timer(l10.longValue(), TimeUnit.SECONDS).flatMap(new b(this));
    }

    private NetworkOptimizeInfoResult V(NetworkScanResult networkScanResult) {
        NetworkOptimizeInfoResult networkOptimizeInfoResult = new NetworkOptimizeInfoResult();
        networkOptimizeInfoResult.setNeedOptimize(networkScanResult.isNeedOptimize());
        networkOptimizeInfoResult.setOptimizeTime(networkScanResult.getOptimizeTime());
        if (networkScanResult.getOptimizeItem() != null) {
            NetworkOptimizeInfoResult.OptimizeItem optimizeItem = new NetworkOptimizeInfoResult.OptimizeItem();
            optimizeItem.setChannel(new NetworkOptimizeInfoResult.OptimizeItemInfo(networkScanResult.getOptimizeItem().isChannel(), networkScanResult.getOptimizeTime()));
            networkOptimizeInfoResult.setOptimizeItem(optimizeItem);
        }
        return networkOptimizeInfoResult;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 W(NetworkOptimizeInfoResult networkOptimizeInfoResult) throws Exception {
        return "idle".equals(networkOptimizeInfoResult.getStatus()) ? z.just(networkOptimizeInfoResult) : S(Long.valueOf((long) networkOptimizeInfoResult.getScanTime()));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 X(Long l10) throws Exception {
        return this.f64107s.f().flatMap(new a(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y(io.reactivex.disposables.b bVar) throws Exception {
        this.f64110v.n(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ g Z(Throwable th2) throws Exception {
        p.t().d3();
        return A();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a0(Long l10) throws Exception {
        this.f64110v.n(Integer.valueOf(l10.intValue()));
        if (this.f60585c.u6()) {
            this.f64107s.f().subscribe();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 b0(NetworkScanResult networkScanResult) throws Exception {
        return this.f60585c.u6() ? z.timer((long) networkScanResult.getScanTime(), TimeUnit.SECONDS).flatMap(new c(this)) : z.just(V(networkScanResult));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c0(long j10, NetworkOptimizeInfoResult networkOptimizeInfoResult) throws Exception {
        this.f64109u.n(networkOptimizeInfoResult);
        g0(true, j10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d0(long j10, Throwable th2) throws Exception {
        this.f64109u.n(null);
        g0(false, j10);
    }

    private void g0(boolean z10, long j10) {
        p.t().e3(z10, j10, this.f64109u.f() != null ? Boolean.valueOf(this.f64109u.f().isNeedOptimize()) : null);
    }

    public void R() {
        this.f64108t.e();
    }

    public LiveData<NetworkOptimizeInfoResult> T() {
        return this.f64109u;
    }

    public LiveData<Integer> U() {
        return this.f64110v;
    }

    public void e0(int i10) {
        this.f64108t.b(this.f64107s.h().R(new d(this)).u0(new e(this)).o(z.intervalRange(0, ((long) i10) + 1, 0, 1, TimeUnit.SECONDS).doOnNext(new f(this))).subscribe());
    }

    public void f0() {
        long currentTimeMillis = System.currentTimeMillis();
        this.f64108t.b(this.f64107s.i().flatMap(new g(this)).subscribe(new h(this, currentTimeMillis), new i(this, currentTimeMillis)));
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        this.f64108t.dispose();
        super.onCleared();
    }

    public boolean s() {
        return this.f60585c.s6();
    }
}
