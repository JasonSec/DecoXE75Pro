package com.tplink.tpm5.component.parentalcontrol.tm.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.apps.network.repo.g;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent2;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.client.repository.k0;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.result.OwnerObtainInsightHistoryResult;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.result.OwnerObtainInsightResult;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.u0;
import io.reactivex.schedulers.b;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;

public class o extends h {

    /* renamed from: e  reason: collision with root package name */
    private final SingleLiveEvent2<OwnerObtainInsightResult> f76264e = new SingleLiveEvent2<>();

    /* renamed from: f  reason: collision with root package name */
    private final SingleLiveEvent2<Boolean> f76265f = new SingleLiveEvent2<>();

    /* renamed from: g  reason: collision with root package name */
    private final SingleLiveEvent2<Boolean> f76266g = new SingleLiveEvent2<>();

    /* renamed from: h  reason: collision with root package name */
    private final f0<Integer> f76267h = new f0<>();

    /* renamed from: i  reason: collision with root package name */
    private final f0<Boolean> f76268i = new f0<>();

    /* renamed from: j  reason: collision with root package name */
    private final u0 f76269j;

    /* renamed from: k  reason: collision with root package name */
    private final k0 f76270k;

    public o(@NotNull @NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
        g c10 = t.c(this.f60585c);
        this.f76269j = (u0) c10.a(this.f60585c, u0.class);
        this.f76270k = (k0) c10.a(this.f60585c, k0.class);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A() throws Exception {
        this.f76265f.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B(Throwable th2) throws Exception {
        this.f76265f.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Object C(Object[] objArr) throws Exception {
        return objArr;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D(Object obj) throws Exception {
        this.f76266g.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E(Throwable th2) throws Exception {
        this.f76266g.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F() throws Exception {
        this.f76267h.n(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G(Throwable th2) throws Exception {
        if (th2 instanceof TMPException) {
            this.f76267h.n(Integer.valueOf(((TMPException) th2).getErrCode()));
        } else {
            this.f76267h.n(1);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H() throws Exception {
        this.f76268i.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I(Throwable th2) throws Exception {
        this.f76268i.n(Boolean.FALSE);
    }

    public void J(String str) {
        this.f76269j.G0(str).subscribe();
    }

    public void K(String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f76269j.I0(str));
        arrayList.add(this.f76269j.H0(str));
        arrayList.add(this.f76269j.G0(str));
        this.f76269j.Y1(str).o(z.zip(arrayList, new g())).doOnNext(new h(this)).doOnError(new i(this)).subscribe();
    }

    public void L(String str, String str2) {
        this.f76269j.d0(str, str2).M(new j(this)).O(new k(this)).N0(b.d()).J0();
    }

    public void M(String str, String str2) {
        this.f76269j.j2(str, str2).M(new l(this)).O(new m(this)).N0(b.d()).J0();
    }

    public void l(String str, boolean z10) {
        this.f76269j.c0(str, z10).M(new e(this)).O(new f(this)).J0();
    }

    public LiveData<Boolean> m() {
        return this.f76269j.x0();
    }

    public void n(String str) {
        z<OwnerObtainInsightResult> H0 = this.f76269j.H0(str);
        SingleLiveEvent2<OwnerObtainInsightResult> singleLiveEvent2 = this.f76264e;
        Objects.requireNonNull(singleLiveEvent2);
        H0.doOnNext(new n(singleLiveEvent2)).subscribe();
    }

    public LiveData<Integer> o() {
        return this.f76267h;
    }

    public void p(String str) {
        this.f76269j.I0(str).subscribe();
    }

    public LiveData<OwnerObtainInsightHistoryResult> q() {
        return this.f76269j.p0();
    }

    public LiveData<OwnerObtainInsightResult> r() {
        return this.f76264e;
    }

    public LiveData<Boolean> s() {
        return this.f76266g;
    }

    public LiveData<Boolean> t() {
        return this.f76268i;
    }

    public int u(String str) {
        int i10 = 0;
        if (str == null) {
            return 0;
        }
        for (ClientBean next : this.f76270k.u0()) {
            if (next.getOwnerId().equals(str) && next.isOnline()) {
                i10++;
            }
        }
        return i10;
    }

    public LiveData<Boolean> v() {
        return this.f76265f;
    }

    public int w() {
        return this.f76269j.n0();
    }

    public boolean x(OwnerBean ownerBean, String str) {
        List<String> websiteList;
        if (ownerBean == null || ownerBean.getFilterLevelDetailBean() == null || (websiteList = ownerBean.getFilterLevelDetailBean().getWebsiteList()) == null || websiteList.isEmpty()) {
            return false;
        }
        return websiteList.contains(str);
    }

    public boolean y() {
        return this.f60585c.O6(6);
    }

    public boolean z() {
        return this.f60585c.O6(4);
    }
}
