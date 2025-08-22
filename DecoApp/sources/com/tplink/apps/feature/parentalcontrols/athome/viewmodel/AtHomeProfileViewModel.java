package com.tplink.apps.feature.parentalcontrols.athome.viewmodel;

import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.apps.data.parentalcontrols.athome.model.a;
import com.tplink.apps.data.parentalcontrols.athome.model.f;
import com.tplink.apps.extensions.livedata.SingleLiveEvent2;
import com.tplink.apps.feature.parentalcontrols.athome.bean.g;
import dagger.hilt.android.lifecycle.HiltViewModel;
import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import q4.d;

@HiltViewModel
public class AtHomeProfileViewModel extends u {

    /* renamed from: v  reason: collision with root package name */
    private static final int f37288v = 60;

    /* renamed from: w  reason: collision with root package name */
    public static final int f37289w = 0;

    /* renamed from: x  reason: collision with root package name */
    public static final int f37290x = 1;

    /* renamed from: y  reason: collision with root package name */
    public static final int f37291y = 2;

    /* renamed from: r  reason: collision with root package name */
    private final SingleLiveEvent2<f> f37292r = new SingleLiveEvent2<>();

    /* renamed from: s  reason: collision with root package name */
    private final f0<g> f37293s = new f0<>();

    /* renamed from: t  reason: collision with root package name */
    private final f0<Integer> f37294t = new f0<>();

    /* renamed from: u  reason: collision with root package name */
    private b f37295u = null;

    @Inject
    public AtHomeProfileViewModel(@NonNull m0 m0Var, com.tplink.apps.data.parentalcontrols.athome.repository.f0 f0Var, d dVar) {
        super(m0Var, f0Var, dVar);
    }

    private List<String> B1() {
        return this.f37438c.w();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G1(Throwable th2) throws Exception {
        this.f37292r.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H1(List list) throws Exception {
        this.f37293s.n(N1(list));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 I1(Throwable th2) throws Exception {
        return this.f37438c.h(th2) ? z.error(th2) : z.just(Boolean.TRUE).delay(60, TimeUnit.SECONDS);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 J1(z zVar) throws Exception {
        return zVar.flatMap(new f2(this));
    }

    private g N1(List<a> list) {
        if (list == null) {
            list = new ArrayList<>();
        }
        List<a> list2 = list;
        Collections.sort(list2);
        HashMap hashMap = new HashMap(list2.size());
        HashMap hashMap2 = new HashMap(list2.size());
        for (a next : list2) {
            hashMap.put(next.g0(), Integer.valueOf(b0(next.P())));
            g.a x12 = x1(next.g0());
            if (x12.a() != null) {
                hashMap2.put(next.g0(), x12);
            }
        }
        return new g(m(), H0(), v0(), list2, hashMap, hashMap2, B1());
    }

    private g.a x1(String str) {
        g.a aVar = new g.a();
        String Q = Q(str);
        if (Q != null) {
            aVar.f(Q);
            if ("custom".equals(Q) || "default".equals(Q)) {
                aVar.h(X(str));
                aVar.g(W(str));
            }
        }
        return aVar;
    }

    public LiveData<g> A1() {
        return this.f37293s;
    }

    public void C1() {
        z<Integer> subscribeOn = this.f37438c.f0().subscribeOn(io.reactivex.schedulers.b.d());
        f0<Integer> f0Var = this.f37294t;
        Objects.requireNonNull(f0Var);
        subscribeOn.subscribe((ol.g<? super Integer>) new b2(f0Var));
    }

    public f0<Integer> D1() {
        return this.f37294t;
    }

    public void E1(List<a> list) {
        io.reactivex.a.V(new e2(this, list)).N0(io.reactivex.schedulers.b.d()).J0();
    }

    public boolean F1() {
        return this.f37438c.J().isEmpty();
    }

    public void L1() {
        M1();
        this.f37295u = this.f37438c.f().retryWhen(new c2(this)).repeatWhen(new d2()).subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
    }

    public void M1() {
        b bVar = this.f37295u;
        if (bVar != null) {
            bVar.dispose();
            this.f37295u = null;
        }
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        M1();
    }

    public void q() {
        L1();
        if (m()) {
            z1();
        }
    }

    public void u1(int i10) {
        this.f37294t.n(Integer.valueOf(i10));
        this.f37438c.U0(i10);
    }

    public LiveData<f> v1() {
        return this.f37292r;
    }

    public LiveData<Boolean> w1() {
        return this.f37438c.A();
    }

    public void y1() {
        this.f37438c.v().subscribe();
    }

    public void z1() {
        z<f> Z0 = ((com.tplink.apps.data.parentalcontrols.athome.repository.f0) this.f37438c).Z0();
        SingleLiveEvent2<f> singleLiveEvent2 = this.f37292r;
        Objects.requireNonNull(singleLiveEvent2);
        Z0.doOnNext(new z1(singleLiveEvent2)).doOnError(new a2(this)).subscribe();
    }
}
