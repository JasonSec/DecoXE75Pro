package com.tplink.tpm5.component.more.location.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.m0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent2;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.cpe.repository.bo.CpeInternetInfoBean;
import com.tplink.tpm5.component.more.cpe.repository.bo.InternetInfoBean;
import com.tplink.tpm5.component.more.cpe.repository.q;
import io.reactivex.disposables.b;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

public class e extends h {

    /* renamed from: i  reason: collision with root package name */
    private static int f63761i = 32;

    /* renamed from: e  reason: collision with root package name */
    private final q f63762e;

    /* renamed from: f  reason: collision with root package name */
    private final SingleLiveEvent2<String> f63763f = new SingleLiveEvent2<>();

    /* renamed from: g  reason: collision with root package name */
    private final d0<List<InternetInfoBean>> f63764g;

    /* renamed from: h  reason: collision with root package name */
    private b f63765h;

    public e(@NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
        d0<List<InternetInfoBean>> d0Var = new d0<>();
        this.f63764g = d0Var;
        this.f63765h = null;
        q qVar = (q) t.a(this.f60585c, q.class);
        this.f63762e = qVar;
        qVar.E0();
        d0Var.r(l(), new d(this));
    }

    private Map<String, List<InternetInfoBean>> g() {
        if (this.f63762e.O().f() == null || this.f63762e.O().f().isEmpty()) {
            return null;
        }
        HashMap hashMap = new HashMap();
        for (InternetInfoBean internetInfoBean : this.f63762e.O().f()) {
            if (internetInfoBean != null) {
                String localPhoneNumber = internetInfoBean.getLocalPhoneNumber();
                if (internetInfoBean.getLocalPhoneNumber() == null) {
                    localPhoneNumber = "--";
                    internetInfoBean.setLocalPhoneNumber(localPhoneNumber);
                }
                List list = (List) hashMap.get(localPhoneNumber);
                if (list == null) {
                    list = new ArrayList();
                }
                list.add(internetInfoBean);
                hashMap.put(localPhoneNumber, list);
            }
        }
        return hashMap;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ int s(String str, String str2) {
        if (Objects.equals(m(), str)) {
            return -1;
        }
        return Objects.equals(m(), str2) ? 1 : 0;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ z u(Long l10, Long l11) throws Exception {
        return this.f63762e.I(l10.longValue());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v(List list) {
        h();
    }

    public void A(String str) {
        this.f63762e.O0(str);
    }

    public List<InternetInfoBean> h() {
        ArrayList arrayList = new ArrayList();
        Map<String, List<InternetInfoBean>> g10 = g();
        if (g10 == null || g10.isEmpty()) {
            this.f63764g.n(arrayList);
            return new ArrayList();
        }
        ArrayList arrayList2 = new ArrayList(g10.keySet());
        Collections.sort(arrayList2, new a(this));
        for (int i10 = 0; i10 < arrayList2.size(); i10++) {
            arrayList.add(new InternetInfoBean((String) arrayList2.get(i10)));
            List list = g10.get(arrayList2.get(i10));
            if (list != null) {
                Collections.sort(list, new b());
                arrayList.addAll(list);
            }
        }
        this.f63764g.n(arrayList);
        return arrayList;
    }

    public LiveData<List<InternetInfoBean>> i() {
        return this.f63764g;
    }

    public void j(Long l10) {
        b bVar = this.f63765h;
        if (bVar != null) {
            bVar.dispose();
            this.f63765h = null;
        }
        this.f63765h = z.timer(500, TimeUnit.MILLISECONDS).flatMap(new c(this, l10)).subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
    }

    public LiveData<k<CpeInternetInfoBean>> k() {
        return this.f63762e.N();
    }

    public LiveData<List<InternetInfoBean>> l() {
        return this.f63762e.O();
    }

    public String m() {
        return this.f63762e.R();
    }

    public LiveData<String> n() {
        return this.f63763f;
    }

    public boolean o() {
        return this.f60585c.g6();
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        b bVar = this.f63765h;
        if (bVar != null) {
            bVar.dispose();
            this.f63765h = null;
        }
    }

    public boolean p() {
        return this.f60585c.R6();
    }

    public boolean q() {
        return this.f60585c.S6();
    }

    public boolean r() {
        return this.f63762e.O().f() != null && this.f63762e.O().f().size() >= f63761i;
    }

    public void w(String str, boolean z10, Long l10, String str2) {
        this.f63762e.F0(str, z10, l10, str2);
    }

    public void x() {
        this.f63762e.I0();
    }

    public void y(long j10, String str) {
        this.f63762e.K0(j10, str);
    }

    public void z(String str) {
        A(str);
        this.f63763f.n(str);
    }
}
