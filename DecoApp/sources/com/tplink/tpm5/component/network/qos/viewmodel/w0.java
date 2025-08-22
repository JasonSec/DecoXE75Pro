package com.tplink.tpm5.component.network.qos.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.speedtest.repository.o;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBlockBean;
import com.tplink.tpm5.component.network.client.repository.k0;
import com.tplink.tpm5.component.network.client.view.q7;
import com.tplink.tpm5.component.network.qos.repository.bo.BandWidthBean;
import com.tplink.tpm5.component.network.qos.repository.bo.EnumQosMode;
import com.tplink.tpm5.component.network.qos.repository.bo.QosBean;
import com.tplink.tpm5.component.network.qos.repository.e;
import com.tplink.tpm5.component.network.qos.repository.m;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import io.reactivex.z;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import org.jetbrains.annotations.NotNull;

public class w0 extends h {

    /* renamed from: e  reason: collision with root package name */
    private final m f74722e = ((m) t.a(this.f60585c, m.class));

    /* renamed from: f  reason: collision with root package name */
    private final e f74723f = ((e) t.a(this.f60585c, e.class));

    /* renamed from: g  reason: collision with root package name */
    private final o f74724g = ((o) t.a(this.f60585c, o.class));

    /* renamed from: h  reason: collision with root package name */
    private final k0 f74725h = ((k0) t.a(this.f60585c, k0.class));

    /* renamed from: i  reason: collision with root package name */
    private final f0<Integer> f74726i = new f0<>();

    /* renamed from: j  reason: collision with root package name */
    private final f0<Boolean> f74727j = new d0();

    /* renamed from: k  reason: collision with root package name */
    private final f0<Boolean> f74728k = new f0<>();

    /* renamed from: l  reason: collision with root package name */
    private final List<ClientBean> f74729l = new ArrayList();

    public w0(@NotNull @NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    private long E() {
        if (A() != null) {
            return (long) A().getDownstreamBandwidth();
        }
        return -1;
    }

    private long F() {
        if (A() != null) {
            return (long) A().getUpstreamBandwidth();
        }
        return -1;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ List R(k kVar) {
        this.f74729l.clear();
        if (!(kVar == null || kVar.c() == null || ((List) kVar.c()).isEmpty())) {
            p((List) kVar.c());
        }
        return this.f74729l;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S(ClientBean clientBean, Throwable th2) throws Exception {
        this.f74728k.n(Boolean.FALSE);
        p.t().u3(this.f60585c, clientBean, false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T(ClientBean clientBean) throws Exception {
        this.f74728k.n(Boolean.TRUE);
        p.t().u3(this.f60585c, clientBean, true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U() throws Exception {
        this.f74728k.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V(Throwable th2) throws Exception {
        this.f74728k.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W() throws Exception {
        this.f74726i.n(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X(Throwable th2) throws Exception {
        if (th2 instanceof TMPException) {
            this.f74726i.n(Integer.valueOf(((TMPException) th2).getErrCode()));
        } else {
            this.f74726i.n(1);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y(BandWidthBean bandWidthBean) throws Exception {
        if (bandWidthBean != null) {
            this.f74725h.l0().subscribe();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z(BandWidthBean bandWidthBean) throws Exception {
        sk.c cVar;
        String str;
        this.f74727j.n(Boolean.TRUE);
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
    public /* synthetic */ void a0(Throwable th2) throws Exception {
        this.f74727j.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b0(ClientBean clientBean) throws Exception {
        this.f74726i.n(0);
        p.t().q3(this.f60585c, clientBean, clientBean.getRemainTime(), true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c0(ClientBean clientBean, Throwable th2) throws Exception {
        if (th2 instanceof TMPException) {
            this.f74726i.n(Integer.valueOf(((TMPException) th2).getErrCode()));
        } else {
            this.f74726i.n(1);
        }
        p.t().q3(this.f60585c, clientBean, clientBean.getRemainTime(), false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d0(QosBean qosBean) throws Exception {
        p.t().I3(this.f60585c, qosBean);
    }

    private void f0(ArrayList<ClientBean> arrayList) {
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            ClientBean clientBean = arrayList.get(i10);
            clientBean.setEnablePriority(false);
            clientBean.setUserSetNameType(false);
        }
        this.f74725h.m2(arrayList).L0(new l0(this), new m0(this));
    }

    private void p(List<ClientBean> list) {
        HashMap hashMap = new HashMap();
        List<ClientBlockBean> f10 = this.f74725h.g0().f();
        if (f10 != null) {
            for (ClientBlockBean clientBlockBean : f10) {
                hashMap.put(clientBlockBean.getMac(), clientBlockBean);
            }
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ClientBean clientBean = null;
        for (ClientBean next : list) {
            if (next != null && next.isEnablePriority() && hashMap.get(next.getMac()) == null) {
                if (!next.isOnline()) {
                    arrayList2.add(next);
                } else if (clientBean != null || !ExtensionsKt.C(getApplication(), next.getMac(), next.getIp())) {
                    arrayList.add(next);
                } else {
                    clientBean = next;
                }
            }
        }
        arrayList3.addAll(arrayList);
        arrayList3.addAll(arrayList2);
        q7.w(arrayList3);
        if (clientBean != null) {
            arrayList3.add(0, clientBean);
        }
        this.f74729l.addAll(arrayList3);
    }

    public BandWidthBean A() {
        return this.f74723f.j();
    }

    public void B() {
        ArrayList arrayList = new ArrayList();
        if (this.f60585c.d7()) {
            arrayList.add(this.f74722e.o());
        }
        if (this.f60585c.B1()) {
            arrayList.add(this.f74723f.i());
            if (this.f60585c.X7()) {
                arrayList.add(this.f74724g.z());
            }
        }
        z.mergeDelayError(arrayList).subscribe();
    }

    public LiveData<k<BandWidthBean>> C() {
        return this.f74723f.m();
    }

    public LiveData<QosBean> D() {
        return this.f74722e.n();
    }

    public LiveData<Boolean> G() {
        return this.f74728k;
    }

    public LiveData<Boolean> H() {
        return this.f74727j;
    }

    public LiveData<Integer> I() {
        return this.f74726i;
    }

    public boolean J() {
        if (!this.f60585c.B1()) {
            return true;
        }
        if (A() == null) {
            return false;
        }
        return A().isHasSetBandwidth();
    }

    public boolean K() {
        return this.f60585c.B1();
    }

    public boolean L() {
        return A() == null || (A() != null && !A().isHasSetBandwidth());
    }

    public boolean M() {
        return this.f60585c.j4();
    }

    public boolean N() {
        return this.f60585c.k4();
    }

    public boolean O() {
        return this.f60585c.d7();
    }

    public boolean P() {
        return this.f60585c.E1(2);
    }

    public boolean Q() {
        return this.f74722e.p();
    }

    public void e0(ClientBean clientBean) {
        ArrayList arrayList = new ArrayList();
        ClientBean clientBean2 = new ClientBean();
        clientBean2.setMac(clientBean.getMac());
        clientBean2.setEnablePriority(false);
        clientBean2.setUserSetNameType(false);
        arrayList.add(clientBean2);
        this.f74725h.m2(arrayList).L0(new p0(this, clientBean), new q0(this, clientBean));
    }

    public void g0(BandWidthBean bandWidthBean, List<ClientBean> list) {
        z.concat(this.f74723f.r(bandWidthBean).d1(), this.f74725h.m2(list).d1()).doOnComplete(new v0(this)).doOnError(new k0(this)).subscribe();
    }

    public void h0(BandWidthBean bandWidthBean) {
        this.f74723f.r(bandWidthBean).M(new j0(this, bandWidthBean)).L0(new n0(this, bandWidthBean), new o0(this));
    }

    public void i0(ClientBean clientBean) {
        ClientBean clientBean2 = new ClientBean();
        clientBean2.setUserSetNameType(false);
        clientBean2.setEnablePriority(clientBean.isEnablePriority());
        clientBean2.setRemainTime(clientBean.getRemainTime());
        clientBean2.setMac(clientBean.getMac());
        clientBean2.setSpaceId(clientBean.getSpaceId());
        if (N()) {
            clientBean2.setTimePeriod(Integer.valueOf(clientBean.getRemainTime()));
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(clientBean2);
        this.f74725h.m2(arrayList).L0(new r0(this, clientBean), new s0(this, clientBean));
    }

    public void j0(QosBean qosBean) {
        this.f74722e.x(qosBean).M(new u0(this, qosBean)).J0();
    }

    public void k0(BandWidthBean bandWidthBean, List<ClientBean> list) {
        if (list == null || list.isEmpty()) {
            h0(bandWidthBean);
        } else if (bandWidthBean != null) {
            g0(bandWidthBean, list);
        }
    }

    public boolean q(QosBean qosBean) {
        return !this.f74722e.m().equals(qosBean);
    }

    public List<ClientBean> r() {
        return this.f74725h.d0();
    }

    public int s() {
        return this.f74725h.f0();
    }

    public LiveData<List<ClientBean>> t() {
        return r0.b(this.f74725h.m0(), new t0(this));
    }

    public QosBean u() {
        return this.f74722e.m();
    }

    public EnumQosMode v() {
        return this.f74722e.m().getQosMode();
    }

    public int w() {
        int O0 = this.f74725h.O0();
        if (O0 > 0) {
            return O0;
        }
        return 16;
    }

    public List<ClientBean> x() {
        return this.f74729l;
    }

    public String y() {
        if (E() <= 0) {
            return "--";
        }
        DecimalFormat decimalFormat = new DecimalFormat("0.##", new DecimalFormatSymbols(Locale.US));
        decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
        return decimalFormat.format((double) (((float) E()) / 1024.0f));
    }

    public String z() {
        if (F() <= 0) {
            return "--";
        }
        DecimalFormat decimalFormat = new DecimalFormat("0.##", new DecimalFormatSymbols(Locale.US));
        decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
        return decimalFormat.format((double) (((float) F()) / 1024.0f));
    }
}
