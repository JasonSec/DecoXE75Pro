package com.tplink.apps.feature.parentalcontrols.scaffold.viewmodel;

import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.m0;
import com.tplink.apps.data.client.model.ClientSampleModel;
import com.tplink.apps.data.parentalcontrols.athome.repository.g0;
import com.tplink.apps.data.parentalcontrols.onthego.repository.v0;
import com.tplink.apps.extensions.livedata.SingleLiveEvent;
import com.tplink.apps.extensions.livedata.SingleLiveEvent2;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.u;
import com.tplink.nbu.bean.kidshield.ServiceVersionInfo;
import dagger.hilt.android.lifecycle.HiltViewModel;
import i6.a;
import io.reactivex.schedulers.b;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import javax.inject.Inject;
import q4.d;

@HiltViewModel
public class ParentControlAviraScaffoldViewModel extends u {

    /* renamed from: r  reason: collision with root package name */
    private final a f38235r;

    /* renamed from: s  reason: collision with root package name */
    private final v0 f38236s;

    /* renamed from: t  reason: collision with root package name */
    private final SingleLiveEvent2<Integer> f38237t = new SingleLiveEvent2<>();

    /* renamed from: u  reason: collision with root package name */
    private final d0<Boolean> f38238u;

    /* renamed from: v  reason: collision with root package name */
    private final d0<Boolean> f38239v;

    /* renamed from: w  reason: collision with root package name */
    private final SingleLiveEvent<Boolean> f38240w;

    /* renamed from: x  reason: collision with root package name */
    private boolean f38241x;

    @Inject
    public ParentControlAviraScaffoldViewModel(@NonNull m0 m0Var, a aVar, g0 g0Var, v0 v0Var, d dVar) {
        super(m0Var, g0Var, dVar);
        d0<Boolean> d0Var = new d0<>();
        this.f38238u = d0Var;
        d0<Boolean> d0Var2 = new d0<>();
        this.f38239v = d0Var2;
        this.f38240w = new SingleLiveEvent<>();
        this.f38241x = false;
        this.f38235r = aVar;
        this.f38236s = v0Var;
        d0Var.r(g0Var.k(), new a(this));
        d0Var.r(v0Var.K(), new b(this));
        d0Var2.r(v0Var.J(), new c(this));
        d0Var2.r(v0Var.o(), new d(this));
        w1();
    }

    private boolean H1() {
        return this.f38235r.d();
    }

    private boolean I1() {
        return Boolean.TRUE.equals(this.f38236s.p());
    }

    private boolean N1(String str) {
        List<ClientSampleModel> h10 = this.f37439d.h();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (ClientSampleModel next : h10) {
            arrayList.add(next.T());
            arrayList2.add(next.V());
        }
        Iterator it2 = new ArrayList(this.f37439d.b()).iterator();
        while (it2.hasNext()) {
            ClientSampleModel clientSampleModel = (ClientSampleModel) it2.next();
            if (!clientSampleModel.W() && !str.equalsIgnoreCase(clientSampleModel.V()) && !arrayList.contains(clientSampleModel.T()) && arrayList2.contains(clientSampleModel.V())) {
                return true;
            }
        }
        return false;
    }

    private boolean O1() {
        return this.f38235r.a();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P1(Boolean bool) throws Exception {
        this.f38241x = bool.booleanValue();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q1(Throwable th2) throws Exception {
        this.f38237t.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R1(List list) {
        this.f38238u.n(Boolean.valueOf((list != null && !list.isEmpty()) || v1() > 0));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S1(List list) {
        this.f38238u.n(Boolean.valueOf((list != null && !list.isEmpty()) || !B1().isEmpty()));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T1(Boolean bool) {
        A1();
        this.f38239v.n(bool);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U1(com.tplink.apps.data.parentalcontrols.onthego.model.a aVar) {
        if (!H1() && O1()) {
            this.f38236s.h(aVar);
        }
    }

    private void w1() {
        this.f38235r.g().subscribeOn(b.d()).doOnNext(new e(this)).subscribe();
    }

    public void A1() {
        if (M1()) {
            z<Integer> f10 = this.f38235r.f();
            SingleLiveEvent2<Integer> singleLiveEvent2 = this.f38237t;
            Objects.requireNonNull(singleLiveEvent2);
            f10.doOnNext(new f(singleLiveEvent2)).doOnError(new g(this)).subscribe();
        }
    }

    public List<com.tplink.apps.data.parentalcontrols.athome.model.a> B1() {
        return this.f37438c.J();
    }

    public LiveData<Boolean> C1() {
        return this.f38240w;
    }

    public LiveData<Boolean> D1() {
        return this.f38238u;
    }

    public LiveData<ServiceVersionInfo> E1() {
        return this.f38236s.d();
    }

    public LiveData<Integer> F1() {
        return this.f38237t;
    }

    public void G1(String str) {
        if (this.f38241x && N1(str)) {
            this.f38240w.n(Boolean.TRUE);
        }
    }

    public boolean J1() {
        return this.f38235r.c();
    }

    public boolean K1() {
        return this.f38236s.f();
    }

    public boolean L1() {
        return this.f37438c.g();
    }

    public boolean M1() {
        return !H1() && I1() && O1();
    }

    public String T() {
        return this.f37438c.b() ? "pkgmgr" : "pkgmgr/familyCare";
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x000a, code lost:
        if (v1() <= 0) goto L_0x0020;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x001d, code lost:
        if (B1().isEmpty() != false) goto L_0x0021;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void V1(boolean r4) {
        /*
            r3 = this;
            r0 = 1
            r1 = 0
            if (r4 == 0) goto L_0x000d
            i6.a r4 = r3.f38235r
            int r2 = r3.v1()
            if (r2 > 0) goto L_0x0021
            goto L_0x0020
        L_0x000d:
            i6.a r4 = r3.f38235r
            int r2 = r3.v1()
            if (r2 <= 0) goto L_0x0020
            java.util.List r2 = r3.B1()
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L_0x0020
            goto L_0x0021
        L_0x0020:
            r0 = r1
        L_0x0021:
            r4.e(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.parentalcontrols.scaffold.viewmodel.ParentControlAviraScaffoldViewModel.V1(boolean):void");
    }

    public void W1() {
        this.f38235r.b();
        this.f38241x = false;
    }

    public void X1(String str, String str2) {
        d(str, str2);
    }

    public void q() {
    }

    public int v1() {
        return this.f38236s.D();
    }

    public int x1() {
        return this.f37438c.O();
    }

    public LiveData<Boolean> y1() {
        return this.f38239v;
    }

    public int z1() {
        return 16;
    }
}
