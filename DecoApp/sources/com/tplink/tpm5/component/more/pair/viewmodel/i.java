package com.tplink.tpm5.component.more.pair.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.pair.repository.bo.EnumPairStatus;
import com.tplink.tpm5.component.more.pair.repository.bo.result.PairResult;
import com.tplink.tpm5.component.more.pair.repository.e;
import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;
import ta.a;

public class i extends h {

    /* renamed from: i  reason: collision with root package name */
    private static final int f64135i = 5;

    /* renamed from: e  reason: collision with root package name */
    private final e f64136e;

    /* renamed from: f  reason: collision with root package name */
    private final f0<Boolean> f64137f = new f0<>();

    /* renamed from: g  reason: collision with root package name */
    private b f64138g = null;

    /* renamed from: h  reason: collision with root package name */
    private EnumPairStatus f64139h = null;

    public i(@NotNull @NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
        e eVar = (e) t.a(this.f60585c, e.class);
        this.f64136e = eVar;
        PairResult k10 = eVar.k();
        if (k10 != null) {
            this.f64139h = k10.getPairStatus();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n(b bVar) throws Exception {
        this.f64137f.q(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o() throws Exception {
        this.f64137f.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ PairResult p(k kVar) {
        EnumPairStatus enumPairStatus;
        if (kVar != null && kVar.c() != null && (enumPairStatus = this.f64139h) != EnumPairStatus.HAD_PAIRED && enumPairStatus != EnumPairStatus.FAIL) {
            return (PairResult) kVar.c();
        }
        this.f64139h = null;
        return new PairResult();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 q(Long l10) throws Exception {
        return this.f64136e.i();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r(PairResult pairResult) throws Exception {
        if (pairResult.getPairStatus() == EnumPairStatus.PAIRING && pairResult.getRemainingTime() > 0) {
            v(5);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s(Throwable th2) throws Exception {
        if (!a.f(th2)) {
            v(5);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t() throws Exception {
        v(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u() throws Exception {
        y();
        this.f64136e.i().subscribe();
    }

    private void y() {
        b bVar = this.f64138g;
        if (bVar != null) {
            bVar.dispose();
            this.f64138g = null;
        }
    }

    public void k() {
        this.f64136e.i().doOnSubscribe(new d(this)).doFinally(new e(this)).subscribe();
    }

    public LiveData<PairResult> l() {
        return r0.b(this.f64136e.j(), new f(this));
    }

    public LiveData<Boolean> m() {
        return this.f64137f;
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        y();
    }

    public void v(long j10) {
        y();
        this.f64138g = z.timer(j10, TimeUnit.SECONDS).flatMap(new a(this)).subscribe(new b(this), new c(this));
    }

    public void w() {
        this.f64136e.p(true).K0(new h(this));
    }

    public void x() {
        this.f64136e.p(false).L(new g(this)).J0();
    }
}
