package com.tplink.tpm5.component.network.client.viewmodel;

import android.app.Application;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.alibaba.android.arouter.utils.f;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.feature.ecomode.general.viewmodel.d;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.trafficusage.repository.bo.ClientTrafficUsageBean;
import com.tplink.tpm5.component.more.trafficusage.repository.r;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBlockBean;
import com.tplink.tpm5.component.network.client.repository.bo.ClientSpeedBean;
import com.tplink.tpm5.component.network.client.repository.k0;
import com.tplink.tpm5.component.network.dpiqos.di.DpiQosModule;
import com.tplink.tpm5.component.network.qos.repository.bo.BandWidthBean;
import com.tplink.tpm5.component.network.qos.repository.e;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.n0;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.u0;
import com.tplink.tpm5.component.smart.space.repository.bo.SpaceBean;
import com.tplink.tpm5.component.smart.space.repository.bo.result.ObtainSpaceResult;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.g;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import ld.c;
import ta.a;

public class i1 extends h {

    /* renamed from: s  reason: collision with root package name */
    private static final int f73013s = 2;

    /* renamed from: e  reason: collision with root package name */
    private final k0 f73014e = ((k0) t.a(this.f60585c, k0.class));

    /* renamed from: f  reason: collision with root package name */
    private final com.tplink.tpm5.component.smart.space.repository.h f73015f = ((com.tplink.tpm5.component.smart.space.repository.h) t.a(this.f60585c, com.tplink.tpm5.component.smart.space.repository.h.class));

    /* renamed from: g  reason: collision with root package name */
    private final u0 f73016g = ((u0) t.a(this.f60585c, u0.class));

    /* renamed from: h  reason: collision with root package name */
    private final com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.u0 f73017h = ((com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.u0) t.a(this.f60585c, com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.u0.class));

    /* renamed from: i  reason: collision with root package name */
    private final n0 f73018i = ((n0) t.a(this.f60585c, n0.class));

    /* renamed from: j  reason: collision with root package name */
    private final e f73019j = ((e) t.a(this.f60585c, e.class));

    /* renamed from: k  reason: collision with root package name */
    private final r f73020k = ((r) t.a(this.f60585c, r.class));

    /* renamed from: l  reason: collision with root package name */
    private final f0<Integer> f73021l = new f0<>();

    /* renamed from: m  reason: collision with root package name */
    private final f0<c<BandWidthBean>> f73022m = new f0<>();

    /* renamed from: n  reason: collision with root package name */
    private final f0<Integer> f73023n = new f0<>();

    /* renamed from: o  reason: collision with root package name */
    private final f0<Boolean> f73024o = new f0<>();

    /* renamed from: p  reason: collision with root package name */
    private final f0<Boolean> f73025p = new f0<>();

    /* renamed from: q  reason: collision with root package name */
    private final f0<ClientTrafficUsageBean> f73026q = new f0<>();

    /* renamed from: r  reason: collision with root package name */
    private b f73027r = null;

    public i1(@NonNull Application application, m0 m0Var, com.tplink.libtpnetwork.mesh.context.c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ g I0(List list, Boolean bool) throws Exception {
        if (!bool.booleanValue() || !H0()) {
            return this.f73014e.U(list);
        }
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList.add(((ClientBlockBean) it2.next()).getMac());
        }
        return this.f73014e.Y1(arrayList);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J0(b bVar) throws Exception {
        this.f73023n.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K0(ClientBean clientBean) throws Exception {
        this.f73023n.n(0);
        p.t().N1(clientBean, true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L0(ClientBean clientBean, Throwable th2) throws Exception {
        if (th2 instanceof TMPException) {
            this.f73023n.n(Integer.valueOf(((TMPException) th2).getErrCode()));
            return;
        }
        this.f73023n.n(1);
        p.t().N1(clientBean, false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean M0(String str, Boolean bool) throws Exception {
        return Boolean.valueOf(bool.booleanValue() && A0(str));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N0(BandWidthBean bandWidthBean) throws Exception {
        this.f73022m.n(new c(0, bandWidthBean));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O0(Throwable th2) throws Exception {
        if (!TMPException.isCancelException(th2)) {
            if (th2 instanceof TMPException) {
                this.f73022m.n(new c(((TMPException) th2).getErrCode(), null));
            } else {
                this.f73022m.n(new c(1, null));
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P0(Throwable th2) throws Exception {
        this.f73026q.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q0(ClientTrafficUsageBean clientTrafficUsageBean) throws Exception {
        this.f73026q.n(clientTrafficUsageBean);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ List R0(k kVar) {
        return (kVar == null || kVar.c() == null) ? Collections.emptyList() : ((ObtainSpaceResult) kVar.c()).getSpaceBeanList();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Void S0(List list) {
        return null;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Void T0(List list) {
        return null;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Void U0(List list) {
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 V0(String str, Long l10) throws Exception {
        return this.f73014e.o0(str);
    }

    private String W(String str, List<OwnerBean> list) {
        if (str == null || list == null || list.size() <= 0) {
            return "";
        }
        for (int i10 = 0; i10 < list.size(); i10++) {
            OwnerBean ownerBean = list.get(i10);
            if (ownerBean != null && ownerBean.getOwnerId() != null && ownerBean.getOwnerId().equals(str)) {
                return ownerBean.getName();
            }
        }
        return "";
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ e0 W0(Throwable th2) throws Exception {
        return a.f(th2) ? z.error(th2) : z.just(Boolean.TRUE).delay(2, TimeUnit.SECONDS, io.reactivex.schedulers.b.i());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z0(b bVar) throws Exception {
        this.f73024o.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a1(List list) throws Exception {
        p1((ClientBean) list.get(0), true);
        this.f73024o.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b1(List list, Throwable th2) throws Exception {
        p1((ClientBean) list.get(0), false);
        this.f73024o.n(Boolean.FALSE);
    }

    private String c0(String str) {
        return String.format("%8s", new Object[]{Integer.toBinaryString(Integer.parseInt(str, 16))}).replace(' ', '0');
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c1(boolean z10, List list, String str) throws Exception {
        this.f73021l.n(0);
        if (z10) {
            p.t().L3((ClientBean) list.get(0), str, true);
            return;
        }
        p.t().L2(this.f60585c, (ClientBean) list.get(0), str, true, X(getApplication()).isEnable());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d1(boolean z10, List list, String str, Throwable th2) throws Exception {
        if (th2 instanceof TMPException) {
            this.f73021l.n(Integer.valueOf(((TMPException) th2).getErrCode()));
            return;
        }
        this.f73021l.n(1);
        if (z10) {
            p.t().L3((ClientBean) list.get(0), str, false);
            return;
        }
        p.t().L2(this.f60585c, (ClientBean) list.get(0), str, false, X(getApplication()).isEnable());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ g e1(List list, String str, String str2, Boolean bool) throws Exception {
        return (!bool.booleanValue() || !H0()) ? this.f73014e.x2(list) : this.f73014e.O(Collections.singletonList(new ClientBlockBean((String) list.get(0), str, str2)));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f1(b bVar) throws Exception {
        this.f73023n.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g1() throws Exception {
        this.f73023n.n(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h1(Throwable th2) throws Exception {
        if (th2 instanceof TMPException) {
            this.f73023n.n(Integer.valueOf(((TMPException) th2).getErrCode()));
        } else {
            this.f73023n.n(1);
        }
    }

    public boolean A0(String str) {
        if (f.d(str)) {
            return false;
        }
        if (!str.matches("([A-Fa-f0-9]{2}-){5}[A-Fa-f0-9]{2}") && !str.matches("([A-Fa-f0-9]{2}:){5}[A-Fa-f0-9]{2}")) {
            return false;
        }
        String upperCase = str.replace(":", "").replace("-", "").toUpperCase();
        StringBuilder sb2 = new StringBuilder();
        int i10 = 0;
        while (i10 < upperCase.length()) {
            int i11 = i10 + 2;
            sb2.append(c0(upperCase.substring(i10, i11)));
            i10 = i11;
        }
        return sb2.length() >= 7 && sb2.charAt(6) == '1';
    }

    public boolean B0() {
        return this.f73016g.V0();
    }

    public void C(List<ClientBlockBean> list, ClientBean clientBean) {
        z.just(Boolean.valueOf(this.f60585c.d9())).flatMapCompletable(new v0(this, list)).R(new w0(this)).L0(new x0(this, clientBean), new y0(this, clientBean));
    }

    public boolean C0() {
        return this.f60585c.N6();
    }

    public void D(String str) {
        z<R> map = this.f73014e.R0(str).subscribeOn(io.reactivex.schedulers.b.d()).map(new g1(this, str));
        f0<Boolean> f0Var = this.f73025p;
        Objects.requireNonNull(f0Var);
        map.subscribe((ol.g<? super R>) new d(f0Var));
    }

    public boolean D0() {
        return this.f60585c.R7();
    }

    public int E() {
        List<ClientBean> d02 = this.f73014e.d0();
        int i10 = 0;
        if (d02 != null && d02.size() > 0) {
            for (ClientBean next : d02) {
                if (next != null && next.isEnablePriority()) {
                    i10++;
                }
            }
        }
        return i10;
    }

    public boolean E0() {
        return this.f60585c.X7();
    }

    public void F() {
        this.f73019j.i().doOnNext(new h1(this)).doOnError(new j0(this)).subscribe();
    }

    public boolean F0() {
        return this.f60585c.t8();
    }

    public LiveData<c<BandWidthBean>> G() {
        return this.f73022m;
    }

    public boolean G0(int i10) {
        return H0() ? this.f73014e.y0().size() + i10 > this.f73014e.M0() : this.f73014e.x0().size() + i10 > this.f73014e.N0();
    }

    public LiveData<Integer> H() {
        return this.f73023n;
    }

    public boolean H0() {
        return this.f73014e.l1();
    }

    public ClientBean I(String str) {
        for (ClientBean next : this.f73014e.d0()) {
            if (Objects.equals(next.getMac(), str)) {
                return next;
            }
        }
        return null;
    }

    public void J() {
        this.f73014e.l0().subscribe();
    }

    public LiveData<ClientSpeedBean> K() {
        return this.f73014e.p0();
    }

    public ClientSpeedBean L(String str) {
        if (this.f60585c.Q2()) {
            return null;
        }
        for (ClientSpeedBean next : this.f73014e.s0()) {
            if (Objects.equals(str, next.getMac())) {
                return next;
            }
        }
        return null;
    }

    public void M(long j10, String str) {
        this.f73020k.A("day", Long.valueOf(j10), (Long) null, str).doOnError(new s0(this)).subscribeOn(io.reactivex.schedulers.b.d()).subscribe(new u0(this));
    }

    public LiveData<ClientTrafficUsageBean> N() {
        return this.f73026q;
    }

    public LiveData<List<SpaceBean>> O() {
        return r0.b(this.f73015f.o(), new z0());
    }

    public void P() {
        ArrayList arrayList = new ArrayList();
        if (x0()) {
            arrayList.add(this.f73018i.G0());
        }
        if (e0()) {
            arrayList.add(this.f73017h.Z0());
        }
        if (i0()) {
            arrayList.add(this.f73014e.k0());
        }
        z.mergeDelayError(arrayList).subscribe();
    }

    public LiveData<Boolean> Q() {
        return this.f73024o;
    }

    public String R(String str) {
        return com.tplink.tpm5.component.smart.space.bean.a.d(getApplication(), str, this.f73015f.s());
    }

    public int S() {
        int O0 = this.f73014e.O0();
        if (O0 > 0) {
            return O0;
        }
        return 16;
    }

    public List<GenericDevice> T() {
        return this.f60585c.i();
    }

    public LiveData<Void> U() {
        LiveData K0;
        m.a aVar;
        if (x0()) {
            K0 = this.f73018i.F0();
            new t0
            /*  JADX ERROR: Method code generation error
                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x000e: CONSTRUCTOR  (r1v3 ? I:com.tplink.tpm5.component.network.client.viewmodel.t0) =  call: com.tplink.tpm5.component.network.client.viewmodel.t0.<init>():void type: CONSTRUCTOR in method: com.tplink.tpm5.component.network.client.viewmodel.i1.U():androidx.lifecycle.LiveData<java.lang.Void>, dex: classes6.dex
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:256)
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:221)
                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:109)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:55)
                	at jadx.core.codegen.RegionGen.makeSimpleRegion(RegionGen.java:92)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:58)
                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:98)
                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:142)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:62)
                	at jadx.core.codegen.RegionGen.makeSimpleRegion(RegionGen.java:92)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:58)
                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:211)
                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:204)
                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:318)
                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:271)
                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:240)
                	at java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                	at java.util.ArrayList.forEach(ArrayList.java:1259)
                	at java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                	at java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                	at java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:483)
                	at java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:472)
                	at java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:150)
                	at java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:173)
                	at java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:234)
                	at java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:485)
                	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:236)
                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:227)
                	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:112)
                	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:78)
                	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:44)
                	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:33)
                	at jadx.core.codegen.CodeGen.generate(CodeGen.java:21)
                	at jadx.core.ProcessClass.generateCode(ProcessClass.java:61)
                	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:273)
                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r1v3 ?
                	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:189)
                	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:620)
                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:364)
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:250)
                	... 34 more
                */
            /*
                this = this;
                boolean r0 = r2.x0()
                if (r0 == 0) goto L_0x0016
                com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.n0 r0 = r2.f73018i
                androidx.lifecycle.LiveData r0 = r0.F0()
                com.tplink.tpm5.component.network.client.viewmodel.t0 r1 = new com.tplink.tpm5.component.network.client.viewmodel.t0
                r1.<init>()
            L_0x0011:
                androidx.lifecycle.LiveData r0 = androidx.lifecycle.r0.b(r0, r1)
                return r0
            L_0x0016:
                boolean r0 = r2.e0()
                if (r0 == 0) goto L_0x0028
                com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.u0 r0 = r2.f73017h
                androidx.lifecycle.LiveData r0 = r0.Y0()
                com.tplink.tpm5.component.network.client.viewmodel.a1 r1 = new com.tplink.tpm5.component.network.client.viewmodel.a1
                r1.<init>()
                goto L_0x0011
            L_0x0028:
                com.tplink.tpm5.component.parentalcontrol.tm.repository.u0 r0 = r2.f73016g
                androidx.lifecycle.LiveData r0 = r0.K0()
                com.tplink.tpm5.component.network.client.viewmodel.b1 r1 = new com.tplink.tpm5.component.network.client.viewmodel.b1
                r1.<init>()
                goto L_0x0011
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.client.viewmodel.i1.U():androidx.lifecycle.LiveData");
        }

        public String V(ClientBean clientBean) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("");
            sb2.append(this.f60585c.q1() || this.f60585c.p1());
            td.a.g("initView", sb2.toString());
            return x0() ? this.f73018i.r0(clientBean.getOwnerId()) : e0() ? this.f73017h.u0(clientBean.getOwnerId()) : W(clientBean.getOwnerId(), this.f73016g.F0());
        }

        public BandWidthBean X(Context context) {
            if (!this.f60585c.g3()) {
                return this.f73019j.j();
            }
            com.tplink.apps.data.qos.dpi.model.b g10 = DpiQosModule.f74027a.a(context, this.f60585c).g();
            if (!this.f60585c.j1() || this.f73019j.j() == null) {
                return this.f73019j.k(g10, new BandWidthBean());
            }
            e eVar = this.f73019j;
            return eVar.k(g10, eVar.j());
        }

        public LiveData<Boolean> Y() {
            return this.f73025p;
        }

        public LiveData<Integer> Z() {
            return this.f73021l;
        }

        public LiveData<List<ClientBlockBean>> a0() {
            return this.f73014e.g0();
        }

        public boolean b0() {
            k0 k0Var = this.f73014e;
            return k0Var != null && k0Var.isTMPAvailable();
        }

        public boolean d0() {
            return this.f60585c.j1();
        }

        public boolean e0() {
            return this.f60585c.q1() || this.f60585c.p1();
        }

        public boolean f0() {
            return !this.f60585c.d7() && !this.f60585c.B1() && this.f60585c.j1();
        }

        public boolean g0() {
            return this.f60585c.B1() || this.f60585c.j1();
        }

        public boolean h0() {
            return this.f60585c.H1();
        }

        public boolean i0() {
            return this.f60585c.I1();
        }

        public void i1(String str) {
            n1();
            this.f73027r = z.timer(0, TimeUnit.SECONDS, io.reactivex.schedulers.b.d()).flatMap(new n0(this, str)).retryWhen(new o0()).repeatWhen(new p0()).subscribe();
        }

        public boolean j0(ClientBean clientBean) {
            if (clientBean == null || !i0() || (this.f60585c.P() && h0())) {
                return false;
            }
            if (clientBean.getMac() != null && ExtensionsKt.C(getApplication(), clientBean.getMac(), clientBean.getIp())) {
                return false;
            }
            if (!H0()) {
                return true;
            }
            if (clientBean.getLinkedDeviceInfo() == null || !clientBean.getLinkedDeviceInfo().isWiredConnected() || !clientBean.isOnline()) {
                return !"guest".equals(clientBean.getInterfaceType()) || !w0();
            }
            return false;
        }

        public void j1(List<ClientBean> list) {
            this.f73014e.b2(list).R(new k0(this)).L0(new l0(this, list), new m0(this, list));
        }

        public boolean k0() {
            return this.f60585c.N1();
        }

        public void k1(ClientBean clientBean) {
            this.f73014e.j2(clientBean);
        }

        public boolean l0() {
            return this.f60585c.V1() || this.f73014e.b1();
        }

        public void l1(List<ClientBean> list, String str, boolean z10) {
            this.f73014e.m2(list).L0(new q0(this, z10, list, str), new r0(this, z10, list, str));
        }

        public boolean m0() {
            return this.f60585c.Y1();
        }

        public void m1(String str, boolean z10) {
            this.f73014e.w2(str, z10);
        }

        public boolean n0() {
            return this.f60585c.c2();
        }

        public void n1() {
            b bVar = this.f73027r;
            if (bVar != null && !bVar.isDisposed()) {
                this.f73027r.dispose();
                this.f73027r = null;
            }
        }

        public boolean o0() {
            return this.f60585c.e2();
        }

        public void o1(List<String> list, String str, String str2) {
            z.just(Boolean.valueOf(this.f60585c.d9())).flatMapCompletable(new c1(this, list, str, str2)).R(new d1(this)).L0(new e1(this), new f1(this));
        }

        public boolean p0() {
            return this.f60585c.f2();
        }

        public void p1(ClientBean clientBean, boolean z10) {
            p.t().u2(clientBean, z10);
        }

        public boolean q0() {
            return this.f60585c.g2();
        }

        public void q1(ClientBean clientBean) {
            p.t().l2((com.tplink.libtpnetwork.mesh.context.c) this.f73014e.getNetworkContext(), clientBean.isEnablePriority());
        }

        public boolean r0() {
            return this.f73014e.O0() > 0 || (this.f60585c.B1() && !this.f60585c.d7());
        }

        public boolean s0() {
            return this.f60585c.c7();
        }

        public boolean t0() {
            return this.f60585c.h2();
        }

        public boolean u0() {
            return this.f60585c.k2() || this.f60585c.u7();
        }

        public boolean v0() {
            return this.f60585c.t3();
        }

        public boolean w0() {
            return this.f73014e.g1();
        }

        public boolean x0() {
            return this.f60585c.e4() || this.f60585c.d4();
        }

        public boolean y0() {
            return this.f60585c.k4();
        }

        public boolean z0() {
            return this.f60585c.r5();
        }
    }
