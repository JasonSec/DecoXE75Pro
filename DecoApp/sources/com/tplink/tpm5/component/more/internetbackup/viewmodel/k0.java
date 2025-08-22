package com.tplink.tpm5.component.more.internetbackup.viewmodel;

import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.MeshNetworkManager;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent2;
import com.tplink.libtpwifi.l;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.analysis.bean.InternetBackupAnalysisBean;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.fixedwanport.repository.bo.FixedWanPortBean;
import com.tplink.tpm5.component.more.fixedwanport.repository.bo.WanPortType;
import com.tplink.tpm5.component.more.fixedwanport.repository.d;
import com.tplink.tpm5.component.more.hybridmesh.repository.g;
import com.tplink.tpm5.component.more.internetbackup.repository.bo.HotspotBean;
import com.tplink.tpm5.component.more.internetbackup.repository.bo.HotspotScanBean;
import com.tplink.tpm5.component.more.internetbackup.repository.bo.HotspotScanInfoBean;
import com.tplink.tpm5.component.more.internetbackup.repository.bo.InternetBackupBean;
import com.tplink.tpm5.component.more.internetbackup.repository.bo.params.HotspotRemoveParam;
import com.tplink.tpm5.component.more.internetbackup.repository.bo.results.HotspotInternetTestResult;
import com.tplink.tpm5.component.more.internetbackup.repository.bo.results.HotspotInternetTestStartResult;
import com.tplink.tpm5.component.more.internetbackup.repository.k;
import com.tplink.tpm5.component.more.wireless.repository.MeshWirelessRepository;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessHostBean;
import com.tplink.tpm5.component.more.workingmode.repository.j;
import com.tplink.tpm5.component.network.client.di.ClientModule;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingAttachmentBean;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsWirelessBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.result.QsMasterResult;
import com.tplink.tpm5.component.smart.client.repository.r;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.TimeUnit;
import q4.a;

public class k0 extends h {
    public static final int D = -1;
    public static final int E = 1;
    public static final int F = 2;
    public static final int G = 3;
    public static final int H = 4;
    private static final int I = 3;
    private static final int J = 1;
    private static final int K = 120;
    private HotspotBean A;
    private int B;
    private boolean C;

    /* renamed from: e  reason: collision with root package name */
    private final k f63359e = ((k) t.a(this.f60585c, k.class));

    /* renamed from: f  reason: collision with root package name */
    private final j f63360f = ((j) t.a(this.f60585c, j.class));

    /* renamed from: g  reason: collision with root package name */
    private final d f63361g = ((d) t.a(this.f60585c, d.class));

    /* renamed from: h  reason: collision with root package name */
    private final r f63362h = ((r) t.a(this.f60585c, r.class));

    /* renamed from: i  reason: collision with root package name */
    private final com.tplink.tpm5.component.network.client.repository.k0 f63363i = ((com.tplink.tpm5.component.network.client.repository.k0) t.a(this.f60585c, com.tplink.tpm5.component.network.client.repository.k0.class));

    /* renamed from: j  reason: collision with root package name */
    private final a f63364j = ClientModule.f72455a.a(this.f60585c);

    /* renamed from: k  reason: collision with root package name */
    private final MeshWirelessRepository f63365k = ((MeshWirelessRepository) t.a(this.f60585c, MeshWirelessRepository.class));

    /* renamed from: l  reason: collision with root package name */
    private final SingleLiveEvent2<Boolean> f63366l = new SingleLiveEvent2<>();

    /* renamed from: m  reason: collision with root package name */
    private final io.reactivex.disposables.a f63367m = new io.reactivex.disposables.a();

    /* renamed from: n  reason: collision with root package name */
    private final f0<List<HotspotScanInfoBean>> f63368n = new f0<>();

    /* renamed from: o  reason: collision with root package name */
    private final f0<Boolean> f63369o = new f0<>();

    /* renamed from: p  reason: collision with root package name */
    private final SingleLiveEvent2<Integer> f63370p = new SingleLiveEvent2<>();

    /* renamed from: q  reason: collision with root package name */
    private final SingleLiveEvent2<Integer> f63371q = new SingleLiveEvent2<>();

    /* renamed from: r  reason: collision with root package name */
    private final SingleLiveEvent2<Integer> f63372r = new SingleLiveEvent2<>();

    /* renamed from: s  reason: collision with root package name */
    private final SingleLiveEvent2<Boolean> f63373s = new SingleLiveEvent2<>();

    /* renamed from: t  reason: collision with root package name */
    private final SingleLiveEvent2<Boolean> f63374t = new SingleLiveEvent2<>();

    /* renamed from: u  reason: collision with root package name */
    private final f0<List<ih.a>> f63375u = new f0<>();

    /* renamed from: v  reason: collision with root package name */
    private final f0<List<ih.a>> f63376v = new f0<>();

    /* renamed from: w  reason: collision with root package name */
    private final List<ih.a> f63377w = new ArrayList();

    /* renamed from: x  reason: collision with root package name */
    private final List<ih.a> f63378x = new ArrayList();

    /* renamed from: y  reason: collision with root package name */
    private boolean f63379y;

    /* renamed from: z  reason: collision with root package name */
    private long f63380z = 0;

    public k0(@NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A0(Throwable th2) throws Exception {
        if (!"HotspotInternetTest Finish".equals(th2.getMessage())) {
            if ("HotspotInternetTest Timeout".equals(th2.getMessage())) {
                this.f63371q.n(1);
            } else {
                X0();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 B0(Long l10) throws Exception {
        return this.f63359e.q();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int C0(HotspotScanInfoBean hotspotScanInfoBean, HotspotScanInfoBean hotspotScanInfoBean2) {
        return hotspotScanInfoBean.getSignalLevel() == hotspotScanInfoBean2.getSignalLevel() ? hotspotScanInfoBean.getSsid().compareToIgnoreCase(hotspotScanInfoBean2.getSsid()) : hotspotScanInfoBean.getSignalLevel() > hotspotScanInfoBean2.getSignalLevel() ? -1 : 1;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 D0(HotspotScanBean hotspotScanBean) throws Exception {
        Exception exc;
        if (hotspotScanBean == null) {
            return z.empty();
        }
        if (hotspotScanBean.getHotspotList() != null && !hotspotScanBean.getHotspotList().isEmpty()) {
            Collections.sort(hotspotScanBean.getHotspotList(), new f());
            this.f63368n.n(hotspotScanBean.getHotspotList());
            exc = new Exception();
        } else if ((System.currentTimeMillis() - this.f63380z) / 1000 <= ((long) hotspotScanBean.getMaxDiscoverTime())) {
            return z.just(hotspotScanBean);
        } else {
            exc = new Exception();
        }
        return z.error((Throwable) exc);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G0(Throwable th2) throws Exception {
        this.f63369o.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ List H0(List list) throws Exception {
        return list;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ List I0(List list, List list2) throws Exception {
        List<ih.a> list3;
        ih.a aVar;
        List<ih.a> list4;
        ih.a aVar2;
        this.f63377w.clear();
        this.f63378x.clear();
        HashSet hashSet = new HashSet(list);
        HashSet hashSet2 = new HashSet();
        for (ClientBean next : this.f63363i.d0()) {
            if (hashSet.contains(next.getMac())) {
                list4 = this.f63377w;
                aVar2 = new ih.a(next.getName(), next.getMac(), next.getClientType(), false, next.isOnline(), next.getIp(), this.f63364j.m(next.getMac()));
            } else if (!TextUtils.isEmpty(next.getMac()) && hashSet2.add(next.getMac())) {
                list4 = this.f63378x;
                aVar2 = new ih.a(next.getName(), next.getMac(), next.getClientType(), false, next.isOnline(), next.getIp(), this.f63364j.m(next.getMac()));
            }
            list4.add(aVar2);
        }
        for (IotClientBean next2 : this.f63362h.K()) {
            String o10 = ExtensionsKt.o(next2);
            if (hashSet.contains(o10)) {
                list3 = this.f63377w;
                aVar = new ih.a(next2.getName(), o10, next2.getCategory().getName(), true, next2.isOnline(), ExtensionsKt.n(next2), this.f63364j.m(o10));
            } else if (!TextUtils.isEmpty(o10) && hashSet2.add(o10)) {
                list3 = this.f63378x;
                aVar = new ih.a(next2.getName(), o10, next2.getCategory().getName(), true, next2.isOnline(), ExtensionsKt.n(next2), this.f63364j.m(o10));
            }
            list3.add(aVar);
        }
        Collections.sort(this.f63377w);
        this.f63375u.n(this.f63377w);
        Collections.sort(this.f63378x);
        this.f63376v.n(this.f63378x);
        return list2;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J0(b bVar) throws Exception {
        this.f63373s.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K0(HotspotBean hotspotBean) throws Exception {
        this.f63373s.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L0(Throwable th2) throws Exception {
        this.f63373s.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M0(b bVar) throws Exception {
        this.f63374t.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N0(HotspotBean hotspotBean, HotspotBean hotspotBean2) throws Exception {
        this.A.setPassword(hotspotBean.getPassword());
        this.f63374t.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O0(Throwable th2) throws Exception {
        this.f63374t.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P0() throws Exception {
        U(120);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ih.a Q0(ih.a aVar) throws Exception {
        return aVar;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ ih.a R0(ih.a aVar, ih.a aVar2) throws Exception {
        this.f63377w.remove(aVar);
        this.f63378x.add(aVar);
        Collections.sort(this.f63378x);
        this.f63376v.n(this.f63378x);
        return aVar2;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S0(b bVar) throws Exception {
        this.f60585c.F(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T0(HotspotInternetTestStartResult hotspotInternetTestStartResult) throws Exception {
        this.f63370p.n(Integer.valueOf(hotspotInternetTestStartResult.getConnectTime()));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U0(Throwable th2) throws Exception {
        SingleLiveEvent2<Integer> singleLiveEvent2;
        int i10;
        if (o0()) {
            singleLiveEvent2 = this.f63370p;
            i10 = null;
        } else {
            singleLiveEvent2 = this.f63371q;
            i10 = -1;
        }
        singleLiveEvent2.n(i10);
    }

    private void X0() {
        SingleLiveEvent2<Integer> singleLiveEvent2;
        int i10 = 1;
        if (this.B >= 1) {
            if (o0()) {
                singleLiveEvent2 = this.f63371q;
            } else {
                singleLiveEvent2 = this.f63371q;
                i10 = -1;
            }
            singleLiveEvent2.n(Integer.valueOf(i10));
            return;
        }
        td.a.c("MeshInternetBackupViewModel reconnectCurrentNetwork");
        this.B++;
        ((MeshNetworkManager) com.tplink.apps.network.cloud.c.a(this.f60392b, MeshNetworkManager.class)).P2(this.f60585c).L(new i0(this)).N0(io.reactivex.schedulers.b.d()).J0();
    }

    private void h1() {
        com.tplink.apps.extensions.resource.k f10;
        boolean z10 = false;
        if (k0() && !j0() && (f10 = this.f63359e.r().f()) != null && f10.c() != null && ((InternetBackupBean) f10.c()).getHotspotList() != null && ((InternetBackupBean) f10.c()).getHotspotList().size() == 1) {
            z10 = true;
        }
        this.f63379y = z10;
    }

    private boolean o0() {
        String t10 = l.s().t();
        String str = "";
        if (t10 != null) {
            str = t10.replace("\"", str);
        }
        return str.equals(this.f60585c.u().L());
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ List p0(List list) throws Exception {
        return list;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ List q0(List list, List list2) throws Exception {
        this.f63377w.addAll(list);
        Collections.sort(this.f63377w);
        this.f63375u.n(this.f63377w);
        this.f63378x.removeAll(list);
        this.f63376v.n(this.f63378x);
        return list2;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r0(String str, String str2, HotspotBean hotspotBean) throws Exception {
        h1();
        this.A = new HotspotBean(hotspotBean.getId(), str, str2);
        this.f63372r.n(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s0(Throwable th2) throws Exception {
        if (th2 instanceof TMPException) {
            this.f63372r.n(Integer.valueOf(((TMPException) th2).getErrCode()));
        } else {
            this.f63372r.n(1);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t0(b bVar) throws Exception {
        this.f63372r.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u0(b bVar) throws Exception {
        this.f63366l.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v0() throws Exception {
        this.f63366l.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w0(Throwable th2) throws Exception {
        this.f63366l.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 x0(Integer num, HotspotInternetTestResult hotspotInternetTestResult) throws Exception {
        Exception exc;
        if (hotspotInternetTestResult == null) {
            return z.empty();
        }
        if ("idle".equals(hotspotInternetTestResult.getStatus())) {
            this.f63371q.n(Integer.valueOf(hotspotInternetTestResult.getResultErrorCode()));
            exc = new Exception("HotspotInternetTest Finish");
        } else if ((System.currentTimeMillis() - this.f63380z) / 1000 <= ((long) num.intValue())) {
            return z.just(hotspotInternetTestResult);
        } else {
            exc = new Exception("HotspotInternetTest Timeout");
        }
        return z.error((Throwable) exc);
    }

    public void I(List<ih.a> list) {
        if (list != null && !list.isEmpty()) {
            z.fromCallable(new l(list)).map(new m(this, list)).subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
        }
    }

    public void J(String str, String str2) {
        this.f63359e.o(new HotspotBean(str, str2)).doOnSubscribe(new q(this)).subscribeOn(io.reactivex.schedulers.b.d()).subscribe(new r(this, str, str2), new s(this));
    }

    public void K() {
        this.f63367m.e();
    }

    public void L() {
        this.f63359e.J(new InternetBackupBean(Boolean.TRUE)).R(new f0(this)).N0(io.reactivex.schedulers.b.d()).L0(new g0(this), new h0(this));
    }

    public LiveData<List<ih.a>> M() {
        return this.f63375u;
    }

    public LiveData<List<ih.a>> N() {
        return this.f63376v;
    }

    public MeshOnboardingAttachmentBean O() {
        String str;
        String str2;
        QsMasterResult qsMasterResult = new QsMasterResult();
        WirelessHostBean k02 = this.f63365k.k0();
        if (k02 == null) {
            str2 = this.f60585c.u().L();
            str = "";
        } else {
            String ssid = k02.getSsid();
            str = k02.getPassword();
            str2 = ssid;
        }
        qsMasterResult.setWireless(new QsWirelessBean(str2, str));
        qsMasterResult.setMasterDeviceId(this.f60585c.B());
        qsMasterResult.setDeviceColor(this.f60585c.z0());
        return new MeshOnboardingAttachmentBean(OnboardingDeviceModel.fromCloudModelOrDefault(this.f60585c.r()), qsMasterResult);
    }

    public HotspotBean P() {
        return this.A;
    }

    public LiveData<Boolean> Q() {
        return this.f63366l;
    }

    public void R() {
        this.f63361g.h().N0(io.reactivex.schedulers.b.d()).J0();
    }

    public LiveData<FixedWanPortBean> S() {
        return this.f63361g.i();
    }

    public LiveData<Integer> T() {
        return this.f63372r;
    }

    public void U(Integer num) {
        K();
        this.f63380z = System.currentTimeMillis();
        this.f63367m.b(this.f63359e.p().flatMap(new z(this, num)).repeatWhen(new b0()).doOnError(new c0(this)).subscribeOn(io.reactivex.schedulers.b.d()).subscribe());
    }

    public LiveData<List<HotspotScanInfoBean>> V() {
        return this.f63368n;
    }

    public void V0(HotspotBean hotspotBean) {
        this.f63359e.G(hotspotBean).doOnSubscribe(new t(this)).subscribeOn(io.reactivex.schedulers.b.d()).subscribe(new u(this), new v(this));
    }

    public LiveData<Boolean> W() {
        return this.f63369o;
    }

    public void W0(HotspotBean hotspotBean) {
        this.f63359e.G(hotspotBean).doOnSubscribe(new w(this)).subscribeOn(io.reactivex.schedulers.b.d()).subscribe(new x(this, hotspotBean), new y(this));
    }

    public void X() {
        K();
        this.f63380z = System.currentTimeMillis() + 3000;
        this.f63367m.b(z.timer(3, TimeUnit.SECONDS).flatMap(new g(this)).flatMap(new h(this)).repeatWhen(new i()).doOnError(new j(this)).subscribeOn(io.reactivex.schedulers.b.d()).subscribe());
    }

    public LiveData<com.tplink.apps.extensions.resource.k<InternetBackupBean>> Y() {
        return this.f63359e.r();
    }

    public void Y0() {
        this.f60585c.F(Boolean.FALSE);
    }

    public void Z() {
        this.f63359e.s().subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
    }

    public void Z0(ih.a aVar) {
        if (aVar != null) {
            z.fromCallable(new n(aVar)).map(new o(this, aVar)).subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
        }
    }

    public LiveData<Integer> a0() {
        return this.f63370p;
    }

    public void a1(List<String> list) {
        this.f63359e.H(new HotspotRemoveParam(list)).N0(io.reactivex.schedulers.b.d()).J0();
    }

    public LiveData<Integer> b0() {
        return this.f63371q;
    }

    public void b1() {
        if (k0()) {
            R();
        }
        Z();
    }

    public int c0() {
        return this.f63359e.t();
    }

    public void c1() {
        this.f63368n.q(null);
        this.f63369o.q(null);
    }

    public LiveData<Boolean> d0() {
        return this.f63373s;
    }

    public void d1(boolean z10) {
        this.C = z10;
    }

    public LiveData<Boolean> e0() {
        return this.f63374t;
    }

    public void e1(HotspotBean hotspotBean) {
        this.A = hotspotBean;
    }

    public LiveData<Boolean> f0() {
        return this.f63359e.u();
    }

    public void f1(InternetBackupBean internetBackupBean) {
        this.f63359e.J(internetBackupBean).N0(io.reactivex.schedulers.b.d()).J0();
    }

    public void g0(List<String> list) {
        z.fromCallable(new e(list)).map(new p(this, list)).subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
    }

    public boolean g1() {
        return this.f63379y;
    }

    public boolean h0() {
        boolean z10 = false;
        if (!this.f63360f.z()) {
            return false;
        }
        if (this.f63360f.y()) {
            z10 = this.f63360f.x();
        }
        return (z10 || !this.f60585c.M4()) ? z10 : ((g) t.a(this.f60585c, g.class)).b0();
    }

    public boolean i0(List<String> list, List<String> list2) {
        if (list == null) {
            return !list2.isEmpty();
        }
        if (list.size() != list2.size()) {
            return true;
        }
        for (String contains : list2) {
            if (!list.contains(contains)) {
                return true;
            }
        }
        return false;
    }

    public void i1(String str) {
        this.B = 0;
        this.f63359e.L(new HotspotBean(str)).doOnSubscribe(new a0(this)).subscribeOn(io.reactivex.schedulers.b.d()).subscribe(new d0(this), new e0(this));
    }

    public boolean j0() {
        FixedWanPortBean f10 = this.f63361g.i().f();
        return f10 != null && WanPortType.FIXED.equals(f10.getWanPortType());
    }

    public void j1(boolean z10) {
        sk.c.k().v(a.b.f59270c1, a.C0470a.E4, new InternetBackupAnalysisBean(this.C, Boolean.valueOf(z10)).toString());
    }

    public boolean k0() {
        return this.f60585c.M3();
    }

    public boolean l0() {
        c cVar = this.f60585c;
        if (cVar == null || cVar.j() == null) {
            return false;
        }
        return this.f60585c.v4();
    }

    public boolean m0() {
        return this.f60585c.c5();
    }

    public boolean n0() {
        return this.f63360f.z();
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        K();
        super.onCleared();
    }
}
