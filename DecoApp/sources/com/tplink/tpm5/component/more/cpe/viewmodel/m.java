package com.tplink.tpm5.component.more.cpe.viewmodel;

import android.app.Application;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.cpe.repository.bo.BandBean;
import com.tplink.tpm5.component.more.cpe.repository.bo.CpeInternetInfoBean;
import com.tplink.tpm5.component.more.cpe.repository.bo.results.BandSearchResult;
import com.tplink.tpm5.component.more.cpe.repository.q;
import io.reactivex.disposables.a;
import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.jetbrains.annotations.NotNull;

public class m extends h {

    /* renamed from: e  reason: collision with root package name */
    private final q f62238e = ((q) t.a(this.f60585c, s()));

    /* renamed from: f  reason: collision with root package name */
    private final f0<BandSearchResult> f62239f = new f0<>();

    /* renamed from: g  reason: collision with root package name */
    private final f0<Pair<Integer, Integer>> f62240g = new f0<>();

    /* renamed from: h  reason: collision with root package name */
    private final a f62241h = new a();

    public m(@NotNull @NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
        n();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A(b bVar) throws Exception {
        this.f62240g.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B(BandBean bandBean) throws Exception {
        this.f62240g.n(new Pair(0, bandBean.getResultErrorCode()));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C(Throwable th2) throws Exception {
        this.f62240g.n(new Pair(1, (Object) null));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D(Throwable th2) throws Exception {
        u();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E(b bVar) throws Exception {
        this.f62239f.n(null);
    }

    private z<Boolean> F() {
        return this.f62238e.C().flatMap(new a(this)).doOnError(new d(this)).repeatWhen(new e()).subscribeOn(io.reactivex.schedulers.b.d());
    }

    private void n() {
        if (this.f62238e.G().f() == null) {
            this.f62238e.H().subscribe();
        }
    }

    /* access modifiers changed from: private */
    public int p(String str, String str2) {
        boolean z10 = false;
        if (str.charAt(0) < str2.charAt(0) || str.length() < str2.length() || (str.length() == str2.length() && str.compareTo(str2) < 0)) {
            z10 = true;
        }
        return z10 ? -1 : 1;
    }

    private void u() {
        this.f62239f.n(new BandSearchResult("failed"));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ int v(BandSearchResult.SearchedBean searchedBean, BandSearchResult.SearchedBean searchedBean2) {
        return p(searchedBean.getBand(), searchedBean2.getBand());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 w(BandSearchResult bandSearchResult) throws Exception {
        if (!"completed".equals(bandSearchResult.getStatus())) {
            return "failed".equals(bandSearchResult.getStatus()) ? z.error((Throwable) new Exception()) : new f();
        }
        this.f62239f.n(bandSearchResult);
        return z.error((Throwable) new Exception("completed"));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x(Throwable th2) throws Exception {
        if (!TMPException.isCancelException(th2) && !"completed".equals(th2.getMessage())) {
            u();
        }
    }

    public void G(BandBean bandBean) {
        this.f62241h.b(this.f62238e.P0(bandBean).doOnSubscribe(new l(this)).subscribe(new b(this), new c(this)));
    }

    public void H() {
        this.f62241h.b(this.f62238e.W0().O(new h(this)).o(F()).doOnSubscribe(new i(this)).subscribe());
    }

    public void I() {
        this.f62241h.e();
        this.f62238e.Y0().J0();
        this.f62239f.n(new BandSearchResult("failed"));
    }

    public List<BandSearchResult.SearchedBean> o(List<BandSearchResult.SearchedBean> list, CpeInternetInfoBean cpeInternetInfoBean) {
        ArrayList arrayList = new ArrayList();
        List<String> bandSupportList = cpeInternetInfoBean.getBandSupportList();
        if (bandSupportList == null || bandSupportList.isEmpty()) {
            arrayList.addAll(list);
        } else {
            Collections.sort(list, new j(this));
            Collections.sort(bandSupportList, new k(this));
            for (int i10 = 0; i10 < list.size(); i10++) {
                if (list.get(i10).isBelongToIsp()) {
                    arrayList.add(list.get(i10));
                    bandSupportList.remove(list.get(i10).getBand());
                }
            }
            for (int i11 = 0; i11 < bandSupportList.size(); i11++) {
                BandSearchResult.SearchedBean searchedBean = new BandSearchResult.SearchedBean();
                searchedBean.setBand(bandSupportList.get(i11));
                searchedBean.setBelongToIsp(false);
                arrayList.add(searchedBean);
            }
        }
        return arrayList;
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        I();
    }

    public LiveData<BandSearchResult> q() {
        return this.f62239f;
    }

    public LiveData<k<CpeInternetInfoBean>> r() {
        return this.f62238e.G();
    }

    /* access modifiers changed from: protected */
    public Class<? extends q> s() {
        return q.class;
    }

    public LiveData<Pair<Integer, Integer>> t() {
        return this.f62240g;
    }
}
