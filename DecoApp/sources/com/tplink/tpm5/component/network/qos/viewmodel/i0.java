package com.tplink.tpm5.component.network.qos.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.apps.data.client.model.ClientSampleModel;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.network.client.bean.SelectClientBean;
import com.tplink.tpm5.component.network.client.di.ClientModule;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBlockBean;
import com.tplink.tpm5.component.network.client.repository.bo.SpeedLimitInfoBean;
import com.tplink.tpm5.component.network.client.repository.bo.result.ClientListResult;
import com.tplink.tpm5.component.network.client.repository.k0;
import com.tplink.tpm5.component.network.client.view.q7;
import com.tplink.tpm5.component.network.qos.repository.bo.BandWidthBean;
import com.tplink.tpm5.component.network.qos.repository.e;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import io.reactivex.disposables.b;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import q4.a;

public class i0 extends h {

    /* renamed from: e  reason: collision with root package name */
    private final k0 f74667e = ((k0) t.a(this.f60585c, k0.class));

    /* renamed from: f  reason: collision with root package name */
    private final e f74668f = ((e) t.a(this.f60585c, e.class));

    /* renamed from: g  reason: collision with root package name */
    private final a f74669g = ClientModule.f72455a.a(this.f60585c);

    /* renamed from: h  reason: collision with root package name */
    private List<ClientBean> f74670h = new ArrayList();

    /* renamed from: i  reason: collision with root package name */
    private List<SelectClientBean> f74671i = new ArrayList();

    /* renamed from: j  reason: collision with root package name */
    private final List<String> f74672j = new ArrayList();

    /* renamed from: k  reason: collision with root package name */
    private final List<String> f74673k = new ArrayList();

    /* renamed from: l  reason: collision with root package name */
    private final f0<Integer> f74674l = new f0<>();

    /* renamed from: m  reason: collision with root package name */
    private final f0<Boolean> f74675m = new d0();

    /* renamed from: n  reason: collision with root package name */
    private final SingleLiveEvent<Void> f74676n = new SingleLiveEvent<>();

    /* renamed from: o  reason: collision with root package name */
    private final f0<Boolean> f74677o = new f0<>();

    public i0(@NotNull @NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B(b bVar) throws Exception {
        this.f74676n.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C(ClientListResult clientListResult) throws Exception {
        this.f74677o.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D(Throwable th2) throws Exception {
        this.f74677o.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E(List list, Map map) throws Exception {
        this.f74674l.n(0);
        p.t().r3(this.f60585c, list, map, true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F(List list, Map map, Throwable th2) throws Exception {
        if (th2 instanceof TMPException) {
            this.f74674l.n(Integer.valueOf(((TMPException) th2).getErrCode()));
        } else {
            this.f74674l.n(1);
        }
        p.t().r3(this.f60585c, list, map, false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G() throws Exception {
        this.f74674l.n(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H(Throwable th2) throws Exception {
        this.f74674l.n(1);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I() throws Exception {
        this.f74675m.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J(Throwable th2) throws Exception {
        this.f74675m.n(Boolean.FALSE);
    }

    private void l() {
        List<SelectClientBean> list = this.f74671i;
        if (list == null) {
            this.f74671i = new ArrayList();
        } else {
            list.clear();
        }
        this.f74673k.clear();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        HashMap hashMap = new HashMap();
        List<ClientBlockBean> f10 = this.f74667e.g0().f();
        if (f10 != null) {
            for (ClientBlockBean clientBlockBean : f10) {
                hashMap.put(clientBlockBean.getMac(), clientBlockBean);
            }
        }
        if (!this.f74670h.isEmpty()) {
            SelectClientBean selectClientBean = null;
            for (ClientBean next : this.f74670h) {
                if (next != null && !next.isEnablePriority() && hashMap.get(next.getMac()) == null) {
                    ClientSampleModel m10 = this.f74669g.m(next.getMac());
                    if (m10 != null) {
                        m10.e0(-1);
                        m10.g0(-1);
                    }
                    SelectClientBean selectClientBean2 = new SelectClientBean(next, m10);
                    if (!next.isOnline()) {
                        arrayList2.add(selectClientBean2);
                    } else if (selectClientBean != null || !ExtensionsKt.C(getApplication(), next.getMac(), next.getIp())) {
                        arrayList.add(selectClientBean2);
                    } else {
                        selectClientBean = selectClientBean2;
                    }
                    if (this.f60585c.R7() && next.isSpeedLimitEnabled()) {
                        this.f74673k.add(next.getMac());
                    }
                }
            }
            arrayList3.addAll(arrayList);
            arrayList3.addAll(arrayList2);
            q7.z(arrayList3);
            if (selectClientBean != null) {
                arrayList3.add(0, selectClientBean);
            }
            this.f74671i.addAll(arrayList3);
        }
    }

    private Map<String, String> u() {
        HashMap hashMap = new HashMap();
        for (SelectClientBean next : this.f74671i) {
            if (!(next.getClientBean() == null || next.getClientBean().getMac() == null)) {
                hashMap.put(next.getClientBean().getMac(), next.getClientBean().getInterfaceType());
            }
        }
        return hashMap;
    }

    public boolean A(String str) {
        return this.f60585c.R7() && this.f74673k.contains(str);
    }

    public void K() {
        List<ClientBean> list = this.f74670h;
        if (list == null) {
            this.f74670h = new ArrayList();
        } else {
            list.clear();
        }
        this.f74670h.addAll(this.f74667e.e0(y()));
        l();
    }

    public void L() {
        ArrayList<ClientBean> v10 = v();
        Map<String, String> u10 = u();
        if (!v10.isEmpty()) {
            this.f74667e.m2(v10).L0(new e0(this, v10, u10), new f0(this, v10, u10));
        }
    }

    public void M(BandWidthBean bandWidthBean) {
        z.concat(this.f74668f.r(bandWidthBean).d1(), this.f74667e.m2(v()).d1()).doOnComplete(new z(this)).doOnError(new a0(this)).subscribe();
    }

    public void N(BandWidthBean bandWidthBean) {
        this.f74668f.r(bandWidthBean).L0(new g0(this), new h0(this));
    }

    public int m() {
        return this.f74667e.f0();
    }

    public LiveData<Void> n() {
        return this.f74676n;
    }

    public void o() {
        this.f74667e.l0().doOnSubscribe(new b0(this)).subscribe(new c0(this), new d0(this));
    }

    public List<SelectClientBean> p() {
        return this.f74671i;
    }

    public List<String> q() {
        return this.f74672j;
    }

    public int r() {
        int O0 = this.f74667e.O0();
        if (O0 > 0) {
            return O0;
        }
        return 16;
    }

    public LiveData<Boolean> s() {
        return this.f74677o;
    }

    public LiveData<Integer> t() {
        return this.f74674l;
    }

    public ArrayList<ClientBean> v() {
        if (this.f74672j.isEmpty() || this.f74671i.isEmpty()) {
            return new ArrayList<>();
        }
        ArrayList<ClientBean> arrayList = new ArrayList<>();
        for (String next : this.f74672j) {
            for (SelectClientBean next2 : this.f74671i) {
                if (next.equalsIgnoreCase(next2.getClientBean().getMac())) {
                    ClientBean clientBean = new ClientBean();
                    clientBean.setName(next2.getClientBean().getName());
                    clientBean.setMac(next2.getClientBean().getMac());
                    clientBean.setClientType(next2.getClientBean().getClientType());
                    clientBean.setRemainTime(-1);
                    clientBean.setTimePeriod(-1);
                    clientBean.setEnablePriority(true);
                    if (this.f60585c.R7()) {
                        clientBean.setSpeedLimit(new SpeedLimitInfoBean(false));
                    }
                    arrayList.add(clientBean);
                }
            }
        }
        return arrayList;
    }

    public LiveData<Boolean> w() {
        return this.f74675m;
    }

    public boolean x() {
        k0 k0Var = this.f74667e;
        return k0Var != null && k0Var.isTMPAvailable();
    }

    public boolean y() {
        return this.f74667e.h1();
    }

    public boolean z() {
        return this.f60585c.d7();
    }
}
