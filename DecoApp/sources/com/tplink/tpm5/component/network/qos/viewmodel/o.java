package com.tplink.tpm5.component.network.qos.viewmodel;

import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.tplink.apps.data.client.model.ClientSampleModel;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent2;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.network.client.di.ClientModule;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBlockBean;
import com.tplink.tpm5.component.network.client.repository.bo.SpeedLimitInfoBean;
import com.tplink.tpm5.component.network.client.repository.k0;
import com.tplink.tpm5.component.network.client.view.q7;
import com.tplink.tpm5.component.network.qos.repository.bo.BandWidthBean;
import com.tplink.tpm5.component.network.qos.repository.e;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import io.reactivex.disposables.b;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import q4.a;

public class o extends h {

    /* renamed from: l  reason: collision with root package name */
    public static final Comparator<ClientSampleModel> f74695l = new k();

    /* renamed from: e  reason: collision with root package name */
    private final e f74696e = ((e) t.a(this.f60585c, e.class));

    /* renamed from: f  reason: collision with root package name */
    private final k0 f74697f = ((k0) t.a(this.f60585c, k0.class));

    /* renamed from: g  reason: collision with root package name */
    private final a f74698g = ClientModule.f72455a.a(this.f60585c);

    /* renamed from: h  reason: collision with root package name */
    private final f0<Boolean> f74699h = new f0<>();

    /* renamed from: i  reason: collision with root package name */
    private final SingleLiveEvent2<Boolean> f74700i = new SingleLiveEvent2<>();

    /* renamed from: j  reason: collision with root package name */
    private final f0<Boolean> f74701j = new f0<>();

    /* renamed from: k  reason: collision with root package name */
    private final ArrayList<ClientBean> f74702k = new ArrayList<>();

    public o(@NotNull @NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ List C(Map map, k kVar) {
        this.f74702k.clear();
        ClientBean clientBean = null;
        if (!(kVar == null || kVar.c() == null || ((List) kVar.c()).isEmpty())) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (ClientBean clientBean2 : (List) kVar.c()) {
                if (clientBean2 != null && clientBean2.isEnablePriority() && map.get(clientBean2.getMac()) == null) {
                    if (!clientBean2.isOnline()) {
                        arrayList2.add(clientBean2);
                    } else if (clientBean != null || !ExtensionsKt.C(getApplication(), clientBean2.getMac(), clientBean2.getIp())) {
                        arrayList.add(clientBean2);
                    } else {
                        clientBean = clientBean2;
                    }
                }
            }
            this.f74702k.addAll(arrayList);
            this.f74702k.addAll(arrayList2);
        }
        q7.w(this.f74702k);
        if (clientBean != null) {
            this.f74702k.add(0, clientBean);
        }
        return this.f74702k;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D(ClientBean clientBean, int i10, int i11) throws Exception {
        this.f74700i.n(Boolean.TRUE);
        clientBean.setRemainTime(i10);
        clientBean.setTimePeriod(Integer.valueOf(i10));
        p.t().q3(this.f60585c, clientBean, i11, true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E(ClientBean clientBean, int i10, Throwable th2) throws Exception {
        this.f74700i.n(Boolean.FALSE);
        p.t().q3(this.f60585c, clientBean, i10, false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F(b bVar) throws Exception {
        this.f74700i.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G() throws Exception {
        this.f74700i.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H(Throwable th2) throws Exception {
        this.f74700i.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I(BandWidthBean bandWidthBean) throws Exception {
        if (bandWidthBean != null) {
            this.f74697f.l0().subscribe();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J(BandWidthBean bandWidthBean) throws Exception {
        sk.c cVar;
        String str;
        this.f74701j.n(Boolean.TRUE);
        if (bandWidthBean.isEnable()) {
            cVar = sk.c.k();
            str = this.f60585c.k4() ? a.c.C3 : a.c.A3;
        } else {
            cVar = sk.c.k();
            str = this.f60585c.k4() ? a.c.D3 : a.c.B3;
        }
        cVar.v(a.b.f59322x, a.C0470a.f59087b1, str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K(Throwable th2) throws Exception {
        this.f74701j.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int L(ClientSampleModel clientSampleModel, ClientSampleModel clientSampleModel2) {
        if (clientSampleModel.X() && Boolean.TRUE.equals(clientSampleModel.H())) {
            return -1;
        }
        if (clientSampleModel2.X() && Boolean.TRUE.equals(clientSampleModel2.H())) {
            return 1;
        }
        if (Objects.equals(clientSampleModel.V(), clientSampleModel2.V())) {
            if (clientSampleModel.X() == clientSampleModel2.X()) {
                return 0;
            }
            return clientSampleModel2.X() ? 1 : -1;
        } else if (TextUtils.isEmpty(clientSampleModel.V())) {
            return 1;
        } else {
            if (TextUtils.isEmpty(clientSampleModel2.V())) {
                return -1;
            }
            return clientSampleModel.V().compareToIgnoreCase(clientSampleModel2.V());
        }
    }

    public boolean A() {
        return this.f60585c.i1();
    }

    public boolean B() {
        return this.f60585c.X7() && this.f60585c.j6();
    }

    public void M(int i10, ClientBean clientBean) {
        int i11 = i10 > 0 ? i10 * 3600 : -1;
        ClientBean clientBean2 = new ClientBean();
        clientBean2.setMac(clientBean.getMac());
        clientBean2.setSpaceId(clientBean.getSpaceId());
        clientBean2.setRemainTime(i11);
        clientBean2.setEnablePriority(true);
        if (this.f60585c.R7()) {
            clientBean2.setSpeedLimit(new SpeedLimitInfoBean(false));
        }
        clientBean2.setTimePeriod(Integer.valueOf(i11));
        clientBean.setUserSetNameType(false);
        ArrayList arrayList = new ArrayList();
        arrayList.add(clientBean2);
        this.f74697f.m2(arrayList).L0(new l(this, clientBean, i11, i10), new m(this, clientBean, i10));
    }

    public void N(List<ClientBean> list, List<ClientBean> list2) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(list);
        arrayList.addAll(list2);
        if (!arrayList.isEmpty()) {
            this.f74697f.m2(arrayList).R(new h(this)).L0(new i(this), new j(this));
        }
    }

    public void O(BandWidthBean bandWidthBean) {
        this.f74696e.r(bandWidthBean).M(new e(this, bandWidthBean)).L0(new f(this, bandWidthBean), new g(this));
    }

    public int m() {
        return this.f74697f.f0();
    }

    public LiveData<k<BandWidthBean>> n() {
        return this.f74696e.m();
    }

    public LiveData<List<ClientBean>> o() {
        HashMap hashMap = new HashMap();
        List<ClientBlockBean> f10 = this.f74697f.g0().f();
        if (f10 != null) {
            for (ClientBlockBean clientBlockBean : f10) {
                hashMap.put(clientBlockBean.getMac(), clientBlockBean);
            }
        }
        return r0.b(this.f74697f.m0(), new n(this, hashMap));
    }

    public int p() {
        int O0 = this.f74697f.O0();
        if (O0 > 0) {
            return O0;
        }
        return 16;
    }

    public List<ClientBean> q() {
        ArrayList arrayList = new ArrayList();
        Iterator<ClientBean> it2 = this.f74702k.iterator();
        while (it2.hasNext()) {
            ClientBean next = it2.next();
            if (next.isOnline()) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    public List<ClientSampleModel> r() {
        ArrayList arrayList = new ArrayList();
        Iterator<ClientBean> it2 = this.f74702k.iterator();
        while (it2.hasNext()) {
            ClientSampleModel m10 = this.f74698g.m(it2.next().getMac());
            if (m10 != null) {
                arrayList.add(m10);
            }
        }
        return arrayList;
    }

    public List<ClientBean> s() {
        return this.f74702k;
    }

    public BandWidthBean t() {
        return this.f74696e.j();
    }

    public void u() {
        this.f74696e.i().subscribe();
    }

    public LiveData<Boolean> v() {
        return this.f74699h;
    }

    public List<ClientBean> w(List<ClientSampleModel> list) {
        ArrayList arrayList = new ArrayList();
        for (ClientSampleModel next : list) {
            ClientBean clientBean = new ClientBean();
            clientBean.setName(next.V());
            clientBean.setMac(next.T());
            clientBean.setClientType(next.c0());
            clientBean.setRemainTime(next.b0());
            clientBean.setTimePeriod(next.Z());
            clientBean.setEnablePriority(true);
            if (this.f60585c.R7()) {
                clientBean.setSpeedLimit(new SpeedLimitInfoBean(false));
            }
            arrayList.add(clientBean);
        }
        return arrayList;
    }

    public LiveData<Boolean> x() {
        return this.f74701j;
    }

    public LiveData<Boolean> y() {
        return this.f74700i;
    }

    public List<ClientBean> z(List<ClientSampleModel> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<ClientBean> it2 = this.f74702k.iterator();
        while (it2.hasNext()) {
            ClientBean next = it2.next();
            Iterator<ClientSampleModel> it3 = list.iterator();
            while (true) {
                if (it3.hasNext()) {
                    if (Objects.equals(it3.next().T(), next.getMac())) {
                        next.setEnablePriority(false);
                        arrayList.add(next);
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        return arrayList;
    }
}
