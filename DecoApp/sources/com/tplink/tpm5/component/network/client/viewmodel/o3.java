package com.tplink.tpm5.component.network.client.viewmodel;

import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.manager.context.NetworkConnectionResult;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType;
import com.tplink.libtpnetwork.mesh.repository.bo.device.result.DeviceRebootResult;
import com.tplink.libtpnetwork.mesh.repository.c0;
import com.tplink.libtpnetwork.mesh.repository.s1;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent2;
import com.tplink.tmp.business.v2.AppBusinessV2LayerException;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.analysis.bean.ClientInfoBean;
import com.tplink.tpm5.component.analysis.bean.ClientRequestAnalysisBean;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.camerasecurity.repository.g;
import com.tplink.tpm5.component.more.pp.repository.e;
import com.tplink.tpm5.component.more.wireless.repository.MeshWirelessRepository;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessInfoBean;
import com.tplink.tpm5.component.network.client.bean.ClientCategoryBean;
import com.tplink.tpm5.component.network.client.bean.ClientFingBean;
import com.tplink.tpm5.component.network.client.bean.ClientFingTypeBean;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBlockBean;
import com.tplink.tpm5.component.network.client.repository.bo.ClientSpeedBean;
import com.tplink.tpm5.component.network.client.repository.bo.LinkedDeviceBean;
import com.tplink.tpm5.component.network.client.repository.bo.result.ClientListResult;
import com.tplink.tpm5.component.network.client.repository.bo.result.ClientSpeedListResult;
import com.tplink.tpm5.component.network.client.repository.k0;
import com.tplink.tpm5.component.network.scaffold.bean.NetworkDeviceBean;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.n0;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.u0;
import com.tplink.tpm5.component.smart.client.repository.r;
import com.tplink.tpm5.component.smart.repository.x;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.h0;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kj.d;

public class o3 extends h {
    private static final int E = 2;
    private static final int F = 60;
    private static final int G = 5;
    private static final long H = 30000;
    private static final Set<String> I = new HashSet();
    public static final int J = -1;
    public static final int K = -2;
    public static final int L = 1;
    protected final List<ClientSpeedBean> A = new ArrayList();
    private b B = null;
    private b C = null;
    private int D = 0;

    /* renamed from: e  reason: collision with root package name */
    private final c0 f73077e = ((c0) t.a(this.f60585c, c0.class));

    /* renamed from: f  reason: collision with root package name */
    private final s1 f73078f = ((s1) t.a(this.f60585c, s1.class));

    /* renamed from: g  reason: collision with root package name */
    protected final k0 f73079g = ((k0) t.a(this.f60585c, k0.class));

    /* renamed from: h  reason: collision with root package name */
    protected final r f73080h = ((r) t.a(this.f60585c, r.class));

    /* renamed from: i  reason: collision with root package name */
    protected final MeshWirelessRepository f73081i = ((MeshWirelessRepository) t.a(this.f60585c, MeshWirelessRepository.class));

    /* renamed from: j  reason: collision with root package name */
    private final com.tplink.tpm5.component.smart.space.repository.h f73082j = ((com.tplink.tpm5.component.smart.space.repository.h) t.a(this.f60585c, com.tplink.tpm5.component.smart.space.repository.h.class));

    /* renamed from: k  reason: collision with root package name */
    private final g f73083k = ((g) t.a(this.f60585c, g.class));

    /* renamed from: l  reason: collision with root package name */
    private final e f73084l = ((e) t.a(this.f60585c, e.class));

    /* renamed from: m  reason: collision with root package name */
    private final u0 f73085m = ((u0) t.a(this.f60585c, u0.class));

    /* renamed from: n  reason: collision with root package name */
    private final com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.u0 f73086n = ((com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.u0) t.a(this.f60585c, com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.u0.class));

    /* renamed from: o  reason: collision with root package name */
    private final n0 f73087o = ((n0) t.a(this.f60585c, n0.class));

    /* renamed from: p  reason: collision with root package name */
    private final d0<kj.e> f73088p = new d0<>();

    /* renamed from: q  reason: collision with root package name */
    private final d0<d> f73089q = new d0<>();

    /* renamed from: r  reason: collision with root package name */
    private final f0<Boolean> f73090r = new f0<>();

    /* renamed from: s  reason: collision with root package name */
    private final f0<Integer> f73091s = new f0<>();

    /* renamed from: t  reason: collision with root package name */
    private final f0<Boolean> f73092t = new f0<>();

    /* renamed from: u  reason: collision with root package name */
    private final SingleLiveEvent2<Void> f73093u = new SingleLiveEvent2<>();

    /* renamed from: v  reason: collision with root package name */
    private final SingleLiveEvent2<Integer> f73094v = new SingleLiveEvent2<>();

    /* renamed from: w  reason: collision with root package name */
    private final SingleLiveEvent2<Boolean> f73095w = new SingleLiveEvent2<>();

    /* renamed from: x  reason: collision with root package name */
    private final SingleLiveEvent2<Integer> f73096x = new SingleLiveEvent2<>();

    /* renamed from: y  reason: collision with root package name */
    protected final List<ClientBean> f73097y = new ArrayList();

    /* renamed from: z  reason: collision with root package name */
    protected final List<IotClientBean> f73098z = new ArrayList();

    class a extends com.tplink.apps.extensions.rx.b {
        a(int i10, int i11, h0 h0Var) {
            super(i10, i11, h0Var);
        }

        /* renamed from: d */
        public boolean test(Throwable th2) {
            return o3.this.d1(th2);
        }
    }

    public o3(@NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
        Q0();
    }

    /* access modifiers changed from: private */
    public void A0(Boolean bool) {
        if (Z0() && bool != null) {
            z<R> map = this.f73084l.l().map(new h3(bool));
            f0<Boolean> f0Var = this.f73092t;
            Objects.requireNonNull(f0Var);
            map.doOnNext(new com.tplink.apps.feature.ecomode.general.viewmodel.d(f0Var)).subscribe();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A1(b bVar) throws Exception {
        this.f73096x.n(Integer.valueOf(this.f73079g.a1() ? 1 : -1));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B1() throws Exception {
        this.f73096x.n(1);
    }

    private io.reactivex.a B2(List<String> list) {
        return this.f73079g.Y1(list);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ int E1(ClientCategoryBean clientCategoryBean, ClientCategoryBean clientCategoryBean2) {
        if (clientCategoryBean.b() != null) {
            return com.tplink.tpm5.util.extensions.b.n(new ClientBean(clientCategoryBean.b().getName(), clientCategoryBean.b().getClientType()), getApplication()).compareToIgnoreCase(com.tplink.tpm5.util.extensions.b.n(new ClientBean(clientCategoryBean2.b().getName(), clientCategoryBean2.b().getClientType()), getApplication()));
        }
        return 0;
    }

    private Map<String, String> F0() {
        return i1() ? this.f73087o.H0() : S0() ? this.f73086n.a1() : this.f73085m.L0();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int F1(ClientCategoryBean clientCategoryBean, ClientCategoryBean clientCategoryBean2) {
        int i10 = 0;
        int a10 = (clientCategoryBean.b() == null || clientCategoryBean.b().getIp() == null) ? 0 : vd.b.a(clientCategoryBean.b().getIp());
        if (!(clientCategoryBean2.b() == null || clientCategoryBean2.b().getIp() == null)) {
            i10 = vd.b.a(clientCategoryBean2.b().getIp());
        }
        return a10 - i10;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int G1(ClientCategoryBean clientCategoryBean, ClientCategoryBean clientCategoryBean2) {
        if (clientCategoryBean.b() == null) {
            return 0;
        }
        if (clientCategoryBean.b().getMac() != null && clientCategoryBean2.b().getMac() != null) {
            return clientCategoryBean.b().getMac().compareToIgnoreCase(clientCategoryBean2.b().getMac());
        }
        if (clientCategoryBean.b().getMac() == null && clientCategoryBean2.b().getMac() == null) {
            return 0;
        }
        return clientCategoryBean.b().getMac() == null ? 1 : -1;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H1(b bVar) throws Exception {
        this.f73096x.n(Integer.valueOf(this.f73079g.a1() ? 1 : -2));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean I1(ClientListResult clientListResult) throws Exception {
        this.D = 0;
        return Boolean.FALSE;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean J1(Throwable th2) throws Exception {
        boolean d12 = d1(th2);
        this.D += d12 ? 1 : 0;
        return Boolean.valueOf(d12);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean K1(Boolean bool, List list) throws Exception {
        this.f73090r.n(Boolean.valueOf(!bool.booleanValue()));
        return Boolean.TRUE;
    }

    private z<ClientListResult> L0() {
        return this.f73079g.l0().doFinally(new e3(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean L1(Boolean bool, Throwable th2) throws Exception {
        this.f73090r.n(Boolean.valueOf(!bool.booleanValue()));
        return Boolean.FALSE;
    }

    private z<ClientSpeedListResult> M0() {
        return this.f73079g.q0().doFinally(new i2(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 M1(Boolean bool) throws Exception {
        if (this.f60585c.m5()) {
            return N0().map(new a3(this, bool)).onErrorReturn(new b3(this, bool));
        }
        this.f73090r.n(Boolean.valueOf(!bool.booleanValue()));
        return z.empty();
    }

    private z<List<IotClientBean>> N0() {
        return this.f73080h.a0().doFinally(new k3(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N1() throws Exception {
        this.f73096x.n(1);
    }

    private void N2(String str) {
        if (NetworkConnectionResult.CONNECTED.equals(this.f60585c.v().f())) {
            p.t().v1(str, this.f60585c);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Boolean O1(Boolean bool, Long l10) throws Exception {
        return Boolean.valueOf(!bool.booleanValue() && System.currentTimeMillis() - l10.longValue() >= 604800000);
    }

    private d O2(kj.e eVar, boolean z10, int i10) {
        if (eVar == null || eVar.g() == null) {
            return null;
        }
        nj.e g10 = eVar.g();
        List arrayList = g10.b() == null ? new ArrayList() : g10.b();
        List arrayList2 = g10.c() == null ? new ArrayList() : g10.c();
        d dVar = new d();
        dVar.e(arrayList);
        dVar.d(arrayList2);
        dVar.f(z10 ? U2(arrayList2, true, i10) : U2(arrayList, false, i10));
        return dVar;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P1() throws Exception {
        N2(a.C0470a.Q5);
    }

    private nj.e P2() {
        boolean c72 = this.f60585c.c7();
        boolean Q0 = this.f60585c.Q0();
        boolean o12 = o1();
        boolean l12 = this.f73079g.l1();
        k0 k0Var = this.f73079g;
        return new nj.e(c72, o12, Q0, this.f73097y, this.f60585c.Q2() ? new ArrayList() : this.A, this.f73098z, F0(), (l12 ? k0Var.X0() : k0Var.g0()).f(), this.f73077e.H(), l12, this.f73079g.g1());
    }

    private void Q0() {
        this.f73088p.r(this.f73084l.n(), new q1(this));
        this.f73088p.r(this.f73079g.m0(), new r1(this));
        this.f73088p.r(this.f73080h.b0(), new s1(this));
        this.f73088p.r(this.f73079g.r0(), new t1(this));
        this.f73088p.r(this.f73079g.g0(), new u1(this));
        this.f73088p.r(this.f73079g.X0(), new v1(this));
        this.f73088p.r(this.f60585c.v(), new w1(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q1() throws Exception {
        if (X0()) {
            N2(a.C0470a.S5);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R1() throws Exception {
        N2(a.C0470a.R5);
    }

    private void R2(List<NetworkDeviceBean> list, List<NetworkDeviceBean> list2, List<NetworkDeviceBean> list3, List<NetworkDeviceBean> list4) {
        for (NetworkDeviceBean next : list) {
            if (h0.f73000b.equals(next.getInterfaceType()) || h0.f73003e.equals(next.getInterfaceType())) {
                list2.add(next);
            } else if ("guest".equals(next.getInterfaceType())) {
                list3.add(next);
            } else if ("iot".equals(next.getInterfaceType())) {
                list4.add(next);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S1(k kVar) {
        if (kVar != null && kVar.c() != null) {
            this.f73097y.clear();
            this.f73097y.addAll((Collection) kVar.c());
            Z2();
        }
    }

    private void S2(List<NetworkDeviceBean> list, List<NetworkDeviceBean> list2, List<NetworkDeviceBean> list3, List<NetworkDeviceBean> list4) {
        for (NetworkDeviceBean next : list) {
            if (next.getInterfaceType() != null) {
                String interfaceType = next.getInterfaceType();
                interfaceType.hashCode();
                char c10 = 65535;
                switch (interfaceType.hashCode()) {
                    case 104462:
                        if (interfaceType.equals("iot")) {
                            c10 = 0;
                            break;
                        }
                        break;
                    case 108208:
                        if (interfaceType.equals(h0.f73003e)) {
                            c10 = 1;
                            break;
                        }
                        break;
                    case 3343801:
                        if (interfaceType.equals(h0.f73000b)) {
                            c10 = 2;
                            break;
                        }
                        break;
                    case 98708952:
                        if (interfaceType.equals("guest")) {
                            c10 = 3;
                            break;
                        }
                        break;
                }
                switch (c10) {
                    case 0:
                        Y2(next, list4);
                        break;
                    case 1:
                    case 2:
                        Y2(next, list2);
                        break;
                    case 3:
                        Y2(next, list3);
                        break;
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T1(List list) {
        if (list != null) {
            this.f73098z.clear();
            this.f73098z.addAll(list);
            Z2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U1(ClientSpeedListResult clientSpeedListResult) {
        if (clientSpeedListResult != null) {
            this.A.clear();
            this.A.addAll(clientSpeedListResult.getClientSpeedList());
            kj.e f10 = this.f73088p.f();
            if (f10 == null || f10.g() == null) {
                Z2();
                return;
            }
            boolean c72 = this.f60585c.c7();
            boolean Q0 = this.f60585c.Q0();
            boolean o12 = o1();
            boolean l12 = this.f73079g.l1();
            k0 k0Var = this.f73079g;
            f10.g().l(c72, o12, Q0, this.f60585c.Q2() ? new ArrayList() : this.A, F0(), (l12 ? k0Var.X0() : k0Var.g0()).f(), l12, this.f73079g.g1());
            a3(f10.g());
        }
    }

    private List<ClientCategoryBean> U2(List<NetworkDeviceBean> list, boolean z10, int i10) {
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? i10 != 5 ? j0(i0(list)) : t0(s0(list)) : r0(q0(list), z10) : a1() ? h0(g0(list)) : l0(k0(list)) : o0(n0(list), z10) : v0(u0(list), z10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V1(List list) {
        if (list != null) {
            Z2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W1(List list) {
        if (list != null) {
            Z2();
        }
    }

    private io.reactivex.a W2(List<String> list) {
        return this.f73079g.x2(list);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X1(NetworkConnectionResult networkConnectionResult) {
        if (!NetworkConnectionResult.RESET.equals(networkConnectionResult)) {
            Z2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y1(b bVar) throws Exception {
        this.f73091s.q(null);
    }

    private void Y2(NetworkDeviceBean networkDeviceBean, List<NetworkDeviceBean> list) {
        if (!j1(networkDeviceBean) || !networkDeviceBean.isOnline()) {
            list.add(networkDeviceBean);
        } else {
            list.add(0, networkDeviceBean);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z1(DeviceRebootResult deviceRebootResult) throws Exception {
        this.f73091s.n(Integer.valueOf(deviceRebootResult.getRebootTime()));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a2(Throwable th2) throws Exception {
        this.f73091s.n(1);
    }

    private void a3(nj.e eVar) {
        io.reactivex.a.V(new j3(this, eVar)).N0(io.reactivex.schedulers.b.d()).J0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 b2(Long l10) throws Exception {
        return this.f73079g.Q0() > 0 ? M0() : z.just(new ClientSpeedListResult());
    }

    private io.reactivex.a c0(List<ClientBlockBean> list) {
        return this.f73079g.O(list);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ e0 c2(long j10, Throwable th2) throws Exception {
        return ta.a.f(th2) ? z.error(th2) : z.just(Boolean.TRUE).delay(2 - j10, TimeUnit.SECONDS, io.reactivex.schedulers.b.i());
    }

    /* access modifiers changed from: private */
    public boolean d1(Throwable th2) {
        return (th2 instanceof AppBusinessV2LayerException) && ((AppBusinessV2LayerException) th2).getErrCode() == -3222;
    }

    private io.reactivex.a f0(List<ClientBlockBean> list) {
        return this.f73079g.U(list);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f2(WirelessInfoBean wirelessInfoBean) throws Exception {
        p.t().H1(this.f60585c, wirelessInfoBean);
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private kj.c g0(java.util.List<com.tplink.tpm5.component.network.scaffold.bean.NetworkDeviceBean> r17) {
        /*
            r16 = this;
            android.app.Application r0 = r16.getApplication()
            java.lang.String r1 = "mesh/client/extend_client_type.json"
            java.lang.Class<com.tplink.tpm5.component.network.client.bean.ClientFingBean> r2 = com.tplink.tpm5.component.network.client.bean.ClientFingBean.class
            java.lang.Object r0 = kk.a.a(r0, r1, r2)
            com.tplink.tpm5.component.network.client.bean.ClientFingBean r0 = (com.tplink.tpm5.component.network.client.bean.ClientFingBean) r0
            r1 = r16
            java.util.Map r0 = r1.p0(r0)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            kj.c r8 = new kj.c
            r8.<init>()
            java.util.Iterator r9 = r17.iterator()
        L_0x003b:
            boolean r10 = r9.hasNext()
            if (r10 == 0) goto L_0x00ec
            java.lang.Object r10 = r9.next()
            com.tplink.tpm5.component.network.scaffold.bean.NetworkDeviceBean r10 = (com.tplink.tpm5.component.network.scaffold.bean.NetworkDeviceBean) r10
            com.tplink.tpm5.component.network.client.bean.ClientCategoryBean r11 = new com.tplink.tpm5.component.network.client.bean.ClientCategoryBean
            r11.<init>()
            r12 = 0
            r11.p(r12)
            boolean r13 = r10.isOnline()
            r14 = 2
            if (r13 == 0) goto L_0x0059
            r13 = r12
            goto L_0x005a
        L_0x0059:
            r13 = r14
        L_0x005a:
            r10.setClientContentType(r13)
            r11.l(r10)
            java.lang.String r10 = r10.getClientType()
            if (r10 != 0) goto L_0x006a
        L_0x0066:
            r7.add(r11)
            goto L_0x003b
        L_0x006a:
            java.lang.Object r13 = r0.get(r10)
            java.lang.String r13 = (java.lang.String) r13
            if (r13 != 0) goto L_0x007d
            java.lang.String r10 = com.tplink.tpm5.util.extensions.b.S(r10)
            java.lang.Object r10 = r0.get(r10)
            r13 = r10
            java.lang.String r13 = (java.lang.String) r13
        L_0x007d:
            if (r13 != 0) goto L_0x0080
            goto L_0x0066
        L_0x0080:
            int r10 = r13.hashCode()
            r12 = 3
            r15 = 1
            switch(r10) {
                case -1984987966: goto L_0x00bc;
                case -898550409: goto L_0x00b2;
                case -786828786: goto L_0x00a8;
                case 2404213: goto L_0x009e;
                case 521637640: goto L_0x0094;
                case 1318609431: goto L_0x008a;
                default: goto L_0x0089;
            }
        L_0x0089:
            goto L_0x00c6
        L_0x008a:
            java.lang.String r10 = "Home & Office"
            boolean r10 = r13.equals(r10)
            if (r10 == 0) goto L_0x00c6
            r10 = r14
            goto L_0x00c7
        L_0x0094:
            java.lang.String r10 = "IoT Device"
            boolean r10 = r13.equals(r10)
            if (r10 == 0) goto L_0x00c6
            r10 = r12
            goto L_0x00c7
        L_0x009e:
            java.lang.String r10 = "More"
            boolean r10 = r13.equals(r10)
            if (r10 == 0) goto L_0x00c6
            r10 = 5
            goto L_0x00c7
        L_0x00a8:
            java.lang.String r10 = "Network"
            boolean r10 = r13.equals(r10)
            if (r10 == 0) goto L_0x00c6
            r10 = 4
            goto L_0x00c7
        L_0x00b2:
            java.lang.String r10 = "Audio & Video"
            boolean r10 = r13.equals(r10)
            if (r10 == 0) goto L_0x00c6
            r10 = r15
            goto L_0x00c7
        L_0x00bc:
            java.lang.String r10 = "Mobile"
            boolean r10 = r13.equals(r10)
            if (r10 == 0) goto L_0x00c6
            r10 = 0
            goto L_0x00c7
        L_0x00c6:
            r10 = -1
        L_0x00c7:
            if (r10 == 0) goto L_0x00e7
            if (r10 == r15) goto L_0x00e2
            if (r10 == r14) goto L_0x00dd
            if (r10 == r12) goto L_0x00d8
            r12 = 4
            if (r10 == r12) goto L_0x00d3
            goto L_0x0066
        L_0x00d3:
            r6.add(r11)
            goto L_0x003b
        L_0x00d8:
            r5.add(r11)
            goto L_0x003b
        L_0x00dd:
            r4.add(r11)
            goto L_0x003b
        L_0x00e2:
            r3.add(r11)
            goto L_0x003b
        L_0x00e7:
            r2.add(r11)
            goto L_0x003b
        L_0x00ec:
            r8.G(r2)
            r8.D(r3)
            r8.E(r4)
            r8.F(r5)
            r8.H(r6)
            r8.M(r7)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.client.viewmodel.o3.g0(java.util.List):kj.c");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g2() throws Exception {
        d f10 = I0().f();
        if (f10 != null && f10.a() != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (NetworkDeviceBean next : f10.a()) {
                if (next != null && !next.isOnline()) {
                    if (!next.isIotDevice() && next.getClientBean() != null) {
                        arrayList.add(next.getClientBean());
                    } else if (next.isIotDevice() && next.getIotClient() != null) {
                        arrayList2.add(next.getIotClient());
                    }
                }
            }
            if (arrayList2.isEmpty()) {
                D2(arrayList);
            } else {
                E2(arrayList, arrayList2);
            }
        }
    }

    private List<ClientCategoryBean> h0(kj.c cVar) {
        ArrayList arrayList = new ArrayList();
        if (cVar.j() != null && !cVar.j().isEmpty()) {
            arrayList.add(m0(cVar.j(), getApplication().getString(R.string.fing_client_type_mobile), 18));
        }
        if (cVar.g() != null && !cVar.g().isEmpty()) {
            arrayList.add(m0(cVar.g(), getApplication().getString(R.string.fing_client_type_audio_video), 19));
        }
        if (cVar.h() != null && !cVar.h().isEmpty()) {
            arrayList.add(m0(cVar.h(), getApplication().getString(R.string.fing_client_type_home_office), 20));
        }
        if (cVar.i() != null && !cVar.i().isEmpty()) {
            arrayList.add(m0(cVar.i(), getApplication().getString(R.string.fing_client_type_iot_device), 21));
        }
        if (cVar.k() != null && !cVar.k().isEmpty()) {
            arrayList.add(m0(cVar.k(), getApplication().getString(R.string.fing_client_type_network), 22));
        }
        if (cVar.p() != null && !cVar.p().isEmpty()) {
            arrayList.add(m0(cVar.p(), getApplication().getString(R.string.client_type_other), 15));
        }
        return arrayList;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i2(NetworkDeviceBean networkDeviceBean, Throwable th2) throws Exception {
        this.f73093u.n(null);
        p.t().j2(networkDeviceBean, false);
    }

    private boolean j1(NetworkDeviceBean networkDeviceBean) {
        if (networkDeviceBean == null || networkDeviceBean.isIotDevice()) {
            return false;
        }
        return ExtensionsKt.C(getApplication(), networkDeviceBean.getMac(), networkDeviceBean.getIp());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j2(Throwable th2) throws Exception {
        this.f73093u.n(null);
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0092, code lost:
        if (r7.equals("laptop") == false) goto L_0x005e;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private kj.c k0(java.util.List<com.tplink.tpm5.component.network.scaffold.bean.NetworkDeviceBean> r14) {
        /*
            r13 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            kj.c r6 = new kj.c
            r6.<init>()
            java.util.Iterator r14 = r14.iterator()
        L_0x0027:
            boolean r7 = r14.hasNext()
            if (r7 == 0) goto L_0x00af
            java.lang.Object r7 = r14.next()
            com.tplink.tpm5.component.network.scaffold.bean.NetworkDeviceBean r7 = (com.tplink.tpm5.component.network.scaffold.bean.NetworkDeviceBean) r7
            com.tplink.tpm5.component.network.client.bean.ClientCategoryBean r8 = new com.tplink.tpm5.component.network.client.bean.ClientCategoryBean
            r8.<init>()
            r9 = 0
            r8.p(r9)
            boolean r10 = r7.isOnline()
            r11 = 2
            if (r10 == 0) goto L_0x0045
            r10 = r9
            goto L_0x0046
        L_0x0045:
            r10 = r11
        L_0x0046:
            r7.setClientContentType(r10)
            r8.l(r7)
            java.lang.String r7 = r7.getClientType()
            if (r7 != 0) goto L_0x0056
        L_0x0052:
            r5.add(r8)
            goto L_0x0027
        L_0x0056:
            int r10 = r7.hashCode()
            r12 = -1
            switch(r10) {
                case -1109985830: goto L_0x008c;
                case -881377690: goto L_0x0081;
                case -542181465: goto L_0x0076;
                case 3571: goto L_0x006b;
                case 106642798: goto L_0x0060;
                default: goto L_0x005e;
            }
        L_0x005e:
            r9 = r12
            goto L_0x0095
        L_0x0060:
            java.lang.String r9 = "phone"
            boolean r7 = r7.equals(r9)
            if (r7 != 0) goto L_0x0069
            goto L_0x005e
        L_0x0069:
            r9 = 4
            goto L_0x0095
        L_0x006b:
            java.lang.String r9 = "pc"
            boolean r7 = r7.equals(r9)
            if (r7 != 0) goto L_0x0074
            goto L_0x005e
        L_0x0074:
            r9 = 3
            goto L_0x0095
        L_0x0076:
            java.lang.String r9 = "iot_device"
            boolean r7 = r7.equals(r9)
            if (r7 != 0) goto L_0x007f
            goto L_0x005e
        L_0x007f:
            r9 = r11
            goto L_0x0095
        L_0x0081:
            java.lang.String r9 = "tablet"
            boolean r7 = r7.equals(r9)
            if (r7 != 0) goto L_0x008a
            goto L_0x005e
        L_0x008a:
            r9 = 1
            goto L_0x0095
        L_0x008c:
            java.lang.String r10 = "laptop"
            boolean r7 = r7.equals(r10)
            if (r7 != 0) goto L_0x0095
            goto L_0x005e
        L_0x0095:
            switch(r9) {
                case 0: goto L_0x00aa;
                case 1: goto L_0x00a5;
                case 2: goto L_0x00a1;
                case 3: goto L_0x009d;
                case 4: goto L_0x0099;
                default: goto L_0x0098;
            }
        L_0x0098:
            goto L_0x0052
        L_0x0099:
            r0.add(r8)
            goto L_0x0027
        L_0x009d:
            r3.add(r8)
            goto L_0x0027
        L_0x00a1:
            r4.add(r8)
            goto L_0x0027
        L_0x00a5:
            r1.add(r8)
            goto L_0x0027
        L_0x00aa:
            r2.add(r8)
            goto L_0x0027
        L_0x00af:
            r6.O(r0)
            r6.P(r1)
            r6.L(r2)
            r6.N(r3)
            r6.K(r4)
            r6.M(r5)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.client.viewmodel.o3.k0(java.util.List):kj.c");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k2(List list, List list2) throws Exception {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            String o10 = ExtensionsKt.o((IotClientBean) it2.next());
            if (!xd.b.i(o10)) {
                ClientBean clientBean = new ClientBean();
                clientBean.setMac(o10);
                list2.add(clientBean);
            }
        }
        D2(list2);
    }

    private List<ClientCategoryBean> l0(kj.c cVar) {
        ArrayList arrayList = new ArrayList();
        if (cVar.r() != null && !cVar.r().isEmpty()) {
            arrayList.add(m0(cVar.r(), getApplication().getString(R.string.voip_call_number_type_mobile), 10));
        }
        if (cVar.s() != null && !cVar.s().isEmpty()) {
            arrayList.add(m0(cVar.s(), getApplication().getString(R.string.client_type_tablet), 11));
        }
        if (cVar.o() != null && !cVar.o().isEmpty()) {
            arrayList.add(m0(cVar.o(), getApplication().getString(R.string.client_type_laptop), 12));
        }
        if (cVar.q() != null && !cVar.q().isEmpty()) {
            arrayList.add(m0(cVar.q(), getApplication().getString(R.string.client_type_pc), 13));
        }
        if (cVar.n() != null && !cVar.n().isEmpty()) {
            arrayList.add(m0(cVar.n(), getApplication().getString(R.string.client_type_iot_device), 14));
        }
        if (cVar.p() != null && !cVar.p().isEmpty()) {
            arrayList.add(m0(cVar.p(), getApplication().getString(R.string.client_type_other), 15));
        }
        return arrayList;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l2(Throwable th2) throws Exception {
        this.f73093u.n(null);
    }

    private ClientCategoryBean m0(List<ClientCategoryBean> list, String str, int i10) {
        ClientCategoryBean clientCategoryBean = new ClientCategoryBean();
        clientCategoryBean.p(true);
        clientCategoryBean.r(i10);
        clientCategoryBean.o(str + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + getApplication().getString(R.string.common_num_with_parenthesis, new Object[]{Integer.valueOf(list.size())}));
        clientCategoryBean.j(T2(list));
        return clientCategoryBean;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m2(IotClientBean iotClientBean) throws Exception {
        String o10 = ExtensionsKt.o(iotClientBean);
        if (!xd.b.i(o10)) {
            ArrayList arrayList = new ArrayList();
            ClientBean clientBean = new ClientBean();
            clientBean.setMac(o10);
            arrayList.add(clientBean);
            D2(arrayList);
        }
    }

    private kj.c n0(List<NetworkDeviceBean> list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        kj.c cVar = new kj.c();
        for (NetworkDeviceBean next : list) {
            ClientCategoryBean clientCategoryBean = new ClientCategoryBean();
            int i10 = 0;
            clientCategoryBean.p(false);
            if (!next.isOnline()) {
                i10 = 2;
            }
            next.setClientContentType(i10);
            clientCategoryBean.l(next);
            if (h0.f73003e.equals(next.getInterfaceType())) {
                arrayList.add(clientCategoryBean);
            } else {
                LinkedDeviceBean linkedDeviceInfo = (!next.isIotDevice() || next.getIotClient() == null) ? next.getClientBean() != null ? next.getClientBean().getLinkedDeviceInfo() : null : x.n(next.getIotClient().getLinked_device_info());
                if (!(linkedDeviceInfo == null || linkedDeviceInfo.getConnectionType() == null)) {
                    List<EnumConnectionType> connectionType = linkedDeviceInfo.getConnectionType();
                    if (connectionType.contains(EnumConnectionType.BAND6) || connectionType.contains(EnumConnectionType.BAND6_2)) {
                        arrayList2.add(clientCategoryBean);
                    } else if (connectionType.contains(EnumConnectionType.BAND5) || connectionType.contains(EnumConnectionType.BAND5_1) || connectionType.contains(EnumConnectionType.BAND5_2)) {
                        arrayList3.add(clientCategoryBean);
                    } else if (connectionType.contains(EnumConnectionType.BAND2_4)) {
                        arrayList4.add(clientCategoryBean);
                    } else if (connectionType.contains(EnumConnectionType.WIRED)) {
                        arrayList5.add(clientCategoryBean);
                    }
                }
                arrayList6.add(clientCategoryBean);
            }
        }
        cVar.A(arrayList);
        cVar.z(arrayList2);
        cVar.y(arrayList3);
        cVar.x(arrayList4);
        cVar.C(arrayList5);
        cVar.B(arrayList6);
        return cVar;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n2(Throwable th2) throws Exception {
        this.f73093u.n(null);
    }

    private List<ClientCategoryBean> o0(kj.c cVar, boolean z10) {
        ArrayList arrayList = new ArrayList();
        if (z10) {
            return new ArrayList();
        }
        if (cVar.d() != null && !cVar.d().isEmpty()) {
            arrayList.add(m0(cVar.d(), getApplication().getString(R.string.client_sort_connection_type_mlo), 4));
        }
        if (cVar.c() != null && !cVar.c().isEmpty()) {
            arrayList.add(m0(cVar.c(), getApplication().getString(R.string.wireless_band_6), 5));
        }
        if (cVar.b() != null && !cVar.b().isEmpty()) {
            arrayList.add(m0(cVar.b(), getApplication().getString(R.string.wireless_band_5), 6));
        }
        if (cVar.a() != null && !cVar.a().isEmpty()) {
            arrayList.add(m0(cVar.a(), getApplication().getString(R.string.wireless_band_2_4), 7));
        }
        if (cVar.f() != null && !cVar.f().isEmpty()) {
            arrayList.add(m0(cVar.f(), getApplication().getString(R.string.sub_page_iot_detail_connect_type_wired), 8));
        }
        if (cVar.e() != null && !cVar.e().isEmpty()) {
            arrayList.add(m0(cVar.e(), getApplication().getString(R.string.client_type_other), 9));
        }
        return arrayList;
    }

    private boolean o1() {
        return this.f60585c.k2() || this.f60585c.u7();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 o2(Long l10) throws Exception {
        return this.f73079g.l0();
    }

    private Map<String, String> p0(ClientFingBean clientFingBean) {
        ArrayList<ClientFingTypeBean> arrayList = new ArrayList<>();
        HashMap hashMap = new HashMap();
        if (!(clientFingBean == null || clientFingBean.getFingTypeMap() == null)) {
            for (Map.Entry next : clientFingBean.getFingTypeMap().entrySet()) {
                if (next.getValue() != null && !((List) next.getValue()).isEmpty()) {
                    arrayList.addAll((Collection) next.getValue());
                }
            }
        }
        for (ClientFingTypeBean clientFingTypeBean : arrayList) {
            hashMap.put(clientFingTypeBean.getTypeName(), clientFingTypeBean.getTypeCategory());
        }
        return hashMap;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ e0 p2(Throwable th2) throws Exception {
        return ta.a.f(th2) ? z.error(th2) : z.just(Boolean.TRUE).delay(60, TimeUnit.SECONDS, io.reactivex.schedulers.b.i());
    }

    private kj.c q0(List<NetworkDeviceBean> list) {
        ArrayList arrayList = new ArrayList();
        kj.c cVar = new kj.c();
        for (NetworkDeviceBean next : list) {
            ClientCategoryBean clientCategoryBean = new ClientCategoryBean();
            clientCategoryBean.p(false);
            next.setClientContentType(next.isOnline() ? 1 : 2);
            clientCategoryBean.l(next);
            arrayList.add(clientCategoryBean);
        }
        cVar.I(arrayList);
        return cVar;
    }

    private List<ClientCategoryBean> r0(kj.c cVar, boolean z10) {
        if (z10 || cVar.l() == null) {
            return new ArrayList();
        }
        Collections.sort(cVar.l(), new g3());
        return T2(cVar.l());
    }

    private kj.c s0(List<NetworkDeviceBean> list) {
        ArrayList arrayList = new ArrayList();
        kj.c cVar = new kj.c();
        for (NetworkDeviceBean next : list) {
            ClientCategoryBean clientCategoryBean = new ClientCategoryBean();
            clientCategoryBean.p(false);
            next.setClientContentType(2);
            clientCategoryBean.l(next);
            arrayList.add(clientCategoryBean);
        }
        cVar.J(arrayList);
        return cVar;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s2(kj.e eVar, boolean z10, int i10) throws Exception {
        this.f73089q.n(O2(eVar, z10, i10));
    }

    private List<ClientCategoryBean> t0(kj.c cVar) {
        if (cVar.m() == null) {
            return new ArrayList();
        }
        Collections.sort(cVar.m(), new f3());
        return T2(cVar.m());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t2() throws Exception {
        this.f73088p.n(Q2(P2()));
    }

    private kj.c u0(List<NetworkDeviceBean> list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        kj.c cVar = new kj.c();
        for (NetworkDeviceBean next : list) {
            ClientCategoryBean clientCategoryBean = new ClientCategoryBean();
            int i10 = 0;
            clientCategoryBean.p(false);
            if (!next.isOnline()) {
                i10 = 2;
            }
            next.setClientContentType(i10);
            clientCategoryBean.l(next);
            if (!h0.f73000b.equals(next.getInterfaceType()) && !h0.f73003e.equals(next.getInterfaceType())) {
                if ("guest".equals(next.getInterfaceType())) {
                    arrayList2.add(clientCategoryBean);
                } else if ("iot".equals(next.getInterfaceType())) {
                    arrayList3.add(clientCategoryBean);
                }
            }
            arrayList.add(clientCategoryBean);
        }
        cVar.T(arrayList);
        cVar.R(arrayList2);
        cVar.S(arrayList3);
        return cVar;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u2(nj.e eVar) throws Exception {
        this.f73088p.n(Q2(eVar));
    }

    private List<ClientCategoryBean> v0(kj.c cVar, boolean z10) {
        if (z10 && !b1()) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        if (cVar.w() == null) {
            cVar.T(new ArrayList());
        }
        arrayList.add(m0(cVar.w(), getApplication().getString(R.string.wireless_main_network), 1));
        if (cVar.u() == null) {
            cVar.R(new ArrayList());
        }
        if (z10 || w1()) {
            arrayList.add(m0(cVar.u(), getApplication().getString(R.string.wireless_guest_network), 2));
        }
        if (cVar.v() == null) {
            cVar.S(new ArrayList());
        }
        if (l1() && (z10 || k1())) {
            arrayList.add(m0(cVar.v(), getApplication().getString(R.string.wireless_iot_network), 3));
        }
        return arrayList;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v2(boolean z10) throws Exception {
        ClientRequestAnalysisBean clientRequestAnalysisBean = new ClientRequestAnalysisBean(z10, new ClientInfoBean(this.f73080h.q0() + this.f73079g.L0(), this.f73080h.R() + this.f73079g.E0(), this.f73080h.V() + this.f73079g.I0(), this.f73080h.r0() + this.f73079g.K0(), this.f73080h.S() + this.f73079g.D0(), this.f73080h.h0() + this.f73079g.H0()));
        clientRequestAnalysisBean.initDeviceInfo(this.f60585c.u().j());
        p.t().m2(this.f60585c.z(), clientRequestAnalysisBean);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y1() throws Exception {
        K2();
        this.f73090r.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z1(Throwable th2) throws Exception {
        this.f73095w.n(Boolean.valueOf(d1(th2)));
    }

    public void A2() {
        io.reactivex.a.V(new i3(this)).N0(io.reactivex.schedulers.b.d()).J0();
    }

    public void B0(boolean z10) {
        int i10 = 0;
        int i11 = ((!z10 || !b1()) && (z10 || !h1() || (!k1() && !w1()))) ? 0 : 1;
        if (!e1()) {
            i10 = i11;
        }
        z<Integer> subscribeOn = this.f73079g.J0(z10, i10).subscribeOn(io.reactivex.schedulers.b.d());
        SingleLiveEvent2<Integer> singleLiveEvent2 = this.f73094v;
        Objects.requireNonNull(singleLiveEvent2);
        subscribeOn.doOnNext(new com.tplink.tpm5.component.account.about.viewmodel.k(singleLiveEvent2)).subscribe();
    }

    public LiveData<Integer> C0() {
        return this.f73094v;
    }

    public void C2(NetworkDeviceBean networkDeviceBean) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(networkDeviceBean.getClientBean());
        this.f73079g.b2(arrayList).L0(new s2(networkDeviceBean), new t2(this, networkDeviceBean));
    }

    public LiveData<Integer> D0() {
        return this.f73096x;
    }

    public void D2(List<ClientBean> list) {
        this.f73079g.b2(list).O(new l2(this)).J0();
    }

    public LiveData<kj.e> E0() {
        return this.f73088p;
    }

    public void E2(List<ClientBean> list, List<IotClientBean> list2) {
        this.f73080h.y1(list2).M(new l3(this, list2, list)).O(new m3(this)).J0();
    }

    public void F2(IotClientBean iotClientBean) {
        this.f73080h.x1(iotClientBean).M(new k2(this, iotClientBean)).O(new m2(this)).J0();
    }

    public LiveData<Void> G0() {
        return this.f73093u;
    }

    public void G2() {
        this.f73079g.k2();
    }

    public LiveData<Boolean> H0() {
        return this.f73092t;
    }

    public void H2() {
        Set<String> set = I;
        set.add(this.f60585c.B() + this.f60585c.B0());
    }

    public LiveData<d> I0() {
        return this.f73089q;
    }

    public void I2(long j10) {
        this.f73084l.v(j10);
    }

    public void J0() {
        if (this.f60585c.r5()) {
            this.f73082j.q().subscribe();
        }
    }

    public void J2(boolean z10, int i10) {
        this.f73079g.t2(z10, i10);
    }

    public boolean K0() {
        k0 k0Var = this.f73079g;
        return k0Var != null && k0Var.isTMPAvailable();
    }

    public void K2() {
        M2();
        this.C = z.timer(60, TimeUnit.SECONDS, io.reactivex.schedulers.b.d()).flatMap(new x1(this)).retryWhen(new y1()).repeatWhen(new z1()).subscribe();
    }

    public void L2() {
        b bVar = this.B;
        if (bVar != null && !bVar.isDisposed()) {
            this.B.dispose();
            this.B = null;
        }
    }

    public void M2() {
        b bVar = this.C;
        if (bVar != null && !bVar.isDisposed()) {
            this.C.dispose();
            this.C = null;
        }
    }

    public LiveData<WirelessInfoBean> O0() {
        return this.f73081i.m0();
    }

    public boolean P0() {
        return k1() ? !this.f73097y.isEmpty() || !this.f73098z.isEmpty() : !this.f73097y.isEmpty();
    }

    public kj.e Q2(nj.e eVar) {
        if (eVar == null) {
            return new kj.e();
        }
        List<NetworkDeviceBean> b10 = eVar.b();
        List<NetworkDeviceBean> c10 = eVar.c();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        if (b10 != null) {
            S2(b10, arrayList, arrayList3, arrayList5);
        }
        if (c10 != null) {
            R2(c10, arrayList2, arrayList4, arrayList6);
        }
        kj.e eVar2 = new kj.e();
        eVar2.n(eVar);
        eVar2.j(arrayList);
        eVar2.m(arrayList2);
        eVar2.k(arrayList4);
        eVar2.h(arrayList3);
        eVar2.i(arrayList5);
        eVar2.l(arrayList6);
        return eVar2;
    }

    public void R0(boolean z10) {
        B0(z10);
        J0();
    }

    public boolean S0() {
        return this.f60585c.q1() || this.f60585c.p1();
    }

    public boolean T0() {
        return this.f60585c.H1();
    }

    public List<ClientCategoryBean> T2(List<ClientCategoryBean> list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        List<String> q10 = this.f73083k.q();
        for (ClientCategoryBean next : list) {
            ClientCategoryBean clientCategoryBean = new ClientCategoryBean();
            clientCategoryBean.o(next.d());
            clientCategoryBean.p(next.i());
            clientCategoryBean.r(next.f());
            if (next.b() != null) {
                NetworkDeviceBean b10 = next.b();
                NetworkDeviceBean networkDeviceBean = new NetworkDeviceBean();
                networkDeviceBean.setClientType(b10.getClientType());
                networkDeviceBean.setCustomClientType(b10.getCustomClientType());
                networkDeviceBean.setOnline(b10.isOnline());
                networkDeviceBean.setInterfaceType(b10.getInterfaceType());
                networkDeviceBean.setDownSpeed(b10.getDownSpeed());
                networkDeviceBean.setUpSpeed(b10.getUpSpeed());
                networkDeviceBean.setEnablePriority(b10.isEnablePriority());
                networkDeviceBean.setName(b10.getName());
                networkDeviceBean.setSignalLevel(b10.getSignalLevel());
                networkDeviceBean.setMac(b10.getMac());
                networkDeviceBean.setIp(b10.getIp());
                networkDeviceBean.setIpv6(b10.getIpv6());
                networkDeviceBean.setClientBean(b10.getClientBean());
                if (b10.getClientBean() != null) {
                    networkDeviceBean.getClientBean().setSpaceId(b10.getSpaceId());
                }
                networkDeviceBean.setSpaceId(b10.getSpaceId());
                networkDeviceBean.setInHnat(b10.getInHnat());
                networkDeviceBean.setBlocked(b10.isBlocked());
                networkDeviceBean.setIotDevice(b10.isIotDevice());
                networkDeviceBean.setIotClient(b10.getIotClient());
                networkDeviceBean.setCameraSecurityBlocked(q10.contains(b10.getMac()));
                networkDeviceBean.setClientContentType(b10.getClientContentType());
                networkDeviceBean.setSpeedLimitEnabled(b10.isSpeedLimitEnabled());
                networkDeviceBean.setLinkedAgentDevice(b10.isLinkedAgentDevice());
                clientCategoryBean.l(networkDeviceBean);
                if (j1(b10) && b10.isOnline()) {
                    arrayList.add(0, clientCategoryBean);
                } else if (b10.isIotDevice()) {
                    arrayList2.add(clientCategoryBean);
                } else {
                    arrayList.add(clientCategoryBean);
                }
            }
        }
        arrayList.addAll(arrayList2);
        return arrayList;
    }

    public boolean U0() {
        return this.f60585c.I1();
    }

    public boolean V0(NetworkDeviceBean networkDeviceBean) {
        if (!U0() || T0()) {
            return false;
        }
        if (!networkDeviceBean.isIotDevice() && ExtensionsKt.C(getApplication(), networkDeviceBean.getMac(), networkDeviceBean.getIp())) {
            return false;
        }
        if (networkDeviceBean.isIotDevice() && TextUtils.isEmpty(networkDeviceBean.getMac())) {
            return false;
        }
        if (!r1()) {
            return true;
        }
        if (!networkDeviceBean.isWiredConnected() || !networkDeviceBean.isOnline()) {
            return !networkDeviceBean.isWirelessGuestConnected() || !g1();
        }
        return false;
    }

    public void V2(NetworkDeviceBean networkDeviceBean) {
        (this.f73079g.l1() ? c0(Collections.singletonList(new ClientBlockBean(networkDeviceBean.getMac(), networkDeviceBean.getName(), networkDeviceBean.getClientType()))) : W2(Collections.singletonList(networkDeviceBean.getMac()))).J0();
    }

    public boolean W0() {
        return this.f60585c.N1();
    }

    public boolean X0() {
        return !this.f60585c.E7() && !this.f60585c.d7() && !this.f60585c.m5();
    }

    public void X2(kj.e eVar, boolean z10, int i10) {
        io.reactivex.a.V(new p1(this, eVar, z10, i10)).N0(io.reactivex.schedulers.b.d()).J0();
    }

    public boolean Y0() {
        return this.f60585c.n2(2);
    }

    public boolean Z0() {
        return this.f60585c.W1();
    }

    public void Z2() {
        io.reactivex.a.V(new c3(this)).N0(io.reactivex.schedulers.b.d()).J0();
    }

    public boolean a1() {
        return this.f60585c.Y1();
    }

    public boolean b1() {
        return this.f60585c.a2() || this.f60585c.h5();
    }

    public void b3(boolean z10) {
        io.reactivex.a.V(new j2(this, z10)).N0(io.reactivex.schedulers.b.d()).J0();
    }

    public boolean c1() {
        return this.f60585c.h2();
    }

    public void d0() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(L0().retryWhen(new a(1, 30000, io.reactivex.schedulers.b.d())).doOnComplete(new e2(this)).doOnError(new f2(this)));
        if (this.f60585c.m5()) {
            arrayList.add(N0());
        }
        z.mergeDelayError(arrayList).doOnSubscribe(new g2(this)).doFinally(new h2(this)).subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
    }

    public void e0(NetworkDeviceBean networkDeviceBean) {
        if (this.f73079g.l1()) {
            B2(Collections.singletonList(networkDeviceBean.getMac())).J0();
        } else {
            f0(Collections.singletonList(new ClientBlockBean(networkDeviceBean.getMac(), networkDeviceBean.getName(), networkDeviceBean.getClientType()))).L0(new u2(networkDeviceBean), new v2(networkDeviceBean));
        }
    }

    public boolean e1() {
        return this.f60585c.t3();
    }

    public boolean f1() {
        Set<String> set = I;
        return set.contains(this.f60585c.B() + this.f60585c.B0());
    }

    public boolean g1() {
        return this.f73079g.g1();
    }

    public boolean h1() {
        c cVar = this.f60585c;
        return cVar != null && cVar.U3();
    }

    /* access modifiers changed from: protected */
    public kj.c i0(List<NetworkDeviceBean> list) {
        ArrayList arrayList = new ArrayList();
        kj.c cVar = new kj.c();
        for (NetworkDeviceBean next : list) {
            ClientCategoryBean clientCategoryBean = new ClientCategoryBean();
            int i10 = 0;
            clientCategoryBean.p(false);
            if (!next.isOnline()) {
                i10 = 2;
            }
            next.setClientContentType(i10);
            clientCategoryBean.l(next);
            arrayList.add(clientCategoryBean);
        }
        cVar.Q(arrayList);
        return cVar;
    }

    public boolean i1() {
        return this.f60585c.e4() || this.f60585c.d4();
    }

    /* access modifiers changed from: protected */
    public List<ClientCategoryBean> j0(kj.c cVar) {
        if (cVar.t() == null) {
            return new ArrayList();
        }
        Collections.sort(cVar.t(), new a2(this));
        return T2(cVar.t());
    }

    public boolean k1() {
        return l1() && this.f73081i.K0();
    }

    public boolean l1() {
        return this.f60585c.q9();
    }

    public boolean m1() {
        return this.D >= 5;
    }

    public boolean n1() {
        return this.f60585c.k2();
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        L2();
        M2();
        super.onCleared();
    }

    public boolean p1() {
        return this.f60585c.k7() && this.f60585c.W2();
    }

    public boolean q1(int i10) {
        return this.f73079g.x0().size() + i10 > this.f73079g.N0();
    }

    public boolean r1() {
        return this.f73079g.l1();
    }

    public boolean s1() {
        return this.f60585c.d9();
    }

    public boolean t1() {
        return this.f73081i.G0() || this.f73081i.C0() || (l1() && this.f73081i.I0());
    }

    public boolean u1() {
        return this.f73081i.H0() || this.f73081i.D0() || (l1() && this.f73081i.J0());
    }

    public boolean v1() {
        return this.f73081i.B0() || this.f73081i.A0();
    }

    public LiveData<Boolean> w0() {
        return this.f73095w;
    }

    public boolean w1() {
        return this.f73081i.E0();
    }

    public void w2() {
        d0();
        z2();
        y2(0);
    }

    public void x0() {
        L0().doOnSubscribe(new n2(this)).map(new o2(this)).onErrorReturn(new p2(this)).flatMap(new q2(this)).doFinally(new r2(this)).subscribe();
    }

    public boolean x1() {
        return this.f60585c.b8() && this.f73081i.M0();
    }

    public void x2() {
        this.f73077e.F0(Collections.singletonList(this.f60585c.B()), true).doOnSubscribe(new b2(this)).subscribe(new c2(this), new d2(this));
    }

    public LiveData<Boolean> y0() {
        return this.f73090r;
    }

    public void y2(long j10) {
        L2();
        if (o1()) {
            this.B = z.timer(j10, TimeUnit.SECONDS, io.reactivex.schedulers.b.d()).flatMap(new x2(this)).retryWhen(new y2(j10)).repeatWhen(new z2(j10)).subscribe();
        }
    }

    public LiveData<Integer> z0() {
        return this.f73091s;
    }

    public void z2() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f73081i.n0().doOnNext(new n3(this)));
        if (this.f60585c.b8()) {
            arrayList.add(this.f73081i.r0());
        }
        if (this.f60585c.d9()) {
            arrayList.add(this.f73079g.i0());
        }
        if (this.f60585c.I1()) {
            arrayList.add(this.f73079g.k0());
        }
        if (this.f60585c.N1()) {
            arrayList.add(this.f73083k.s());
        }
        if (this.f60585c.W1()) {
            arrayList.add(this.f73084l.j());
        }
        if (!arrayList.isEmpty()) {
            z.mergeDelayError(arrayList, 1).subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
        }
    }
}
