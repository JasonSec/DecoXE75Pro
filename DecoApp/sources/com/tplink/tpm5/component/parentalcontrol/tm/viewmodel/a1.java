package com.tplink.tpm5.component.parentalcontrol.tm.viewmodel;

import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.apps.network.repo.g;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent2;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.client.repository.bo.result.ClientListResult;
import com.tplink.tpm5.component.network.client.repository.k0;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerClientBean;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.result.OwnerListObtainResult;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.u0;
import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Objects;

public class a1 extends h {

    /* renamed from: e  reason: collision with root package name */
    private final u0 f76192e;

    /* renamed from: f  reason: collision with root package name */
    private final k0 f76193f;

    /* renamed from: g  reason: collision with root package name */
    private final f0<HashSet<String>> f76194g;

    /* renamed from: h  reason: collision with root package name */
    private final d0<List<OwnerBean>> f76195h;

    /* renamed from: i  reason: collision with root package name */
    private final f0<Boolean> f76196i = new f0<>();

    /* renamed from: j  reason: collision with root package name */
    private final SingleLiveEvent2<Boolean> f76197j = new SingleLiveEvent2<>();

    /* renamed from: k  reason: collision with root package name */
    private b f76198k = null;

    /* renamed from: l  reason: collision with root package name */
    private boolean f76199l = false;

    /* renamed from: m  reason: collision with root package name */
    private final HashSet<String> f76200m;

    public a1(@NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
        f0<HashSet<String>> f0Var = new f0<>();
        this.f76194g = f0Var;
        d0<List<OwnerBean>> d0Var = new d0<>();
        this.f76195h = d0Var;
        HashSet<String> hashSet = new HashSet<>();
        this.f76200m = hashSet;
        g c10 = t.c(this.f60585c);
        u0 u0Var = (u0) c10.a(this.f60585c, u0.class);
        this.f76192e = u0Var;
        this.f76193f = (k0) c10.a(this.f60585c, k0.class);
        d0Var.r(u0Var.q0(), new z0(this));
        d0Var.r(u0Var.K0(), new q0(this));
        f0Var.q(hashSet);
        u();
    }

    private String A(ClientBean clientBean) {
        List<OwnerBean> f10;
        if (clientBean == null || (f10 = z().f()) == null) {
            return null;
        }
        for (OwnerBean ownerBean : f10) {
            if (clientBean.getOwnerId().equals(ownerBean.getOwnerId())) {
                return ownerBean.getName();
            }
        }
        return null;
    }

    private void G(List<OwnerBean> list) {
        if (list != null && this.f76199l && I(list)) {
            this.f76197j.n(Boolean.TRUE);
            this.f76193f.s2(this.f60585c.z());
            this.f76199l = false;
        }
    }

    private boolean H(List<ClientBean> list, String str) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (ClientBean next : list) {
            arrayList.add(next.getMac());
            arrayList2.add(next.getName());
        }
        Iterator it2 = new ArrayList(this.f76193f.d0()).iterator();
        while (it2.hasNext()) {
            ClientBean clientBean = (ClientBean) it2.next();
            if (!clientBean.isUnknownClient(str) && !arrayList.contains(clientBean.getMac()) && TextUtils.isEmpty(clientBean.getOwnerId()) && arrayList2.contains(clientBean.getName())) {
                return true;
            }
        }
        return false;
    }

    private boolean I(List<OwnerBean> list) {
        String string = getApplication().getApplicationContext().getString(R.string.unknown_client_name);
        for (OwnerBean w10 : list) {
            if (H(w(w10), string)) {
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L(String str) throws Exception {
        this.f76200m.remove(str);
        this.f76194g.n(this.f76200m);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M(String str, b bVar) throws Exception {
        this.f76200m.add(str);
        this.f76194g.n(this.f76200m);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N(Boolean bool) throws Exception {
        this.f76199l = bool.booleanValue();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 O(ClientListResult clientListResult) throws Exception {
        return this.f76192e.J0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P(OwnerListObtainResult ownerListObtainResult) throws Exception {
        ArrayList arrayList = new ArrayList(ownerListObtainResult.getOwnerBeanList());
        Collections.sort(arrayList);
        this.f76195h.n(new ArrayList(arrayList));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q(OwnerBean ownerBean) {
        List<OwnerBean> a02 = a0(ownerBean, this.f76195h.f());
        if (ownerBean != null) {
            ArrayList arrayList = new ArrayList(a02);
            Collections.sort(arrayList);
            this.f76195h.n(arrayList);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R(List list) {
        if (list != null) {
            ArrayList arrayList = new ArrayList(list);
            Collections.sort(arrayList);
            this.f76195h.n(arrayList);
            G(list);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S() throws Exception {
        this.f76196i.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T(Throwable th2) throws Exception {
        this.f76196i.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U(List list) throws Exception {
        this.f76196i.n(Boolean.TRUE);
        b0(A((ClientBean) list.get(0)), (ClientBean) list.get(0), true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V(List list, Throwable th2) throws Exception {
        if (!(th2 instanceof TMPException) || ((TMPException) th2).getErrCode() != -3402) {
            this.f76196i.n(Boolean.FALSE);
            b0(A((ClientBean) list.get(0)), (ClientBean) list.get(0), false);
            return;
        }
        this.f76196i.n(null);
    }

    private List<OwnerBean> a0(OwnerBean ownerBean, List<OwnerBean> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null && ownerBean != null) {
            arrayList.addAll(list);
            ListIterator listIterator = arrayList.listIterator();
            while (true) {
                if (listIterator.hasNext()) {
                    if (ownerBean.getOwnerId().equals(((OwnerBean) listIterator.next()).getOwnerId())) {
                        listIterator.set(ownerBean);
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        return arrayList;
    }

    private void b0(String str, ClientBean clientBean, boolean z10) {
        p.t().o3(clientBean, str, z10);
    }

    private void o() {
        for (OwnerBean h02 : new ArrayList(this.f76192e.F0())) {
            this.f76192e.h0(h02, getApplication().getApplicationContext().getString(R.string.unknown_client_name));
        }
    }

    private void u() {
        this.f76193f.f1(this.f60585c.z()).subscribeOn(io.reactivex.schedulers.b.d()).doOnNext(new w0(this)).subscribe();
    }

    private List<ClientBean> w(OwnerBean ownerBean) {
        ArrayList arrayList = new ArrayList();
        Iterator it2 = new ArrayList(this.f76193f.d0()).iterator();
        while (it2.hasNext()) {
            ClientBean clientBean = (ClientBean) it2.next();
            if (Objects.equals(ownerBean.getOwnerId(), clientBean.getOwnerId())) {
                arrayList.add(clientBean);
            }
        }
        return arrayList;
    }

    public int B(String str) {
        int i10 = 0;
        for (ClientBean ownerId : this.f76193f.u0()) {
            if (ownerId.getOwnerId().equals(str)) {
                i10++;
            }
        }
        return i10;
    }

    public LiveData<HashSet<String>> C() {
        return this.f76194g;
    }

    public int D() {
        return this.f60585c.G7() ? 15 : 16;
    }

    public LiveData<Boolean> E() {
        return this.f76197j;
    }

    public List<String> F() {
        o();
        return this.f76192e.O0();
    }

    public boolean J() {
        return this.f60585c.P();
    }

    public boolean K(OwnerBean ownerBean, String str) {
        if (!(ownerBean == null || ownerBean.getClientBean() == null)) {
            for (OwnerClientBean name : ownerBean.getClientBean()) {
                if (Objects.equals(str, name.getName())) {
                    return true;
                }
            }
        }
        return false;
    }

    public void W() {
        Z();
        y();
    }

    public void X(String str, String str2) {
        this.f76192e.c2(str, Arrays.asList(new String[]{str2})).L0(new u0(this), new v0(this));
    }

    public void Y(List<ClientBean> list) {
        this.f76193f.m2(list).L0(new p0(this, list), new r0(this, list));
    }

    public void Z() {
        b bVar = this.f76198k;
        if (bVar != null) {
            bVar.dispose();
            this.f76198k = null;
        }
    }

    public void n(String str, boolean z10) {
        this.f76192e.c0(str, z10).L(new x0(this, str)).R(new y0(this, str)).J0();
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        Z();
    }

    public String p(String str) {
        return this.f76192e.j0(str);
    }

    public List<ClientBean> q() {
        return this.f76193f.d0();
    }

    public LiveData<Boolean> r() {
        return this.f76196i;
    }

    public String s(String str) {
        return this.f76192e.r0(str);
    }

    public void t() {
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(this.f76192e.s0().d1());
        arrayList.add(this.f76192e.m2(getApplication(), true).d1());
        z.mergeDelayError(arrayList, 1).subscribe();
    }

    public List<OwnerBean> v() {
        return this.f76192e.y0();
    }

    public int x() {
        return 16;
    }

    public void y() {
        this.f76198k = this.f76193f.W().flatMap(new s0(this)).doOnNext(new t0(this)).subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
    }

    public LiveData<List<OwnerBean>> z() {
        return this.f76195h;
    }
}
