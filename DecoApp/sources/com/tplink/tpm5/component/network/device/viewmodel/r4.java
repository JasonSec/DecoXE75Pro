package com.tplink.tpm5.component.network.device.viewmodel;

import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.manager.context.NetworkConnectionResult;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSpeedBean;
import com.tplink.libtpnetwork.mesh.repository.c0;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.cpe.repository.bo.CpeInternetBriefInfoBean;
import com.tplink.tpm5.component.more.cpe.repository.bo.results.RadioFrequencyResult;
import com.tplink.tpm5.component.more.cpe.repository.q;
import com.tplink.tpm5.component.more.datasetting.repository.bo.DataSettingBean;
import com.tplink.tpm5.component.more.hybridmesh.repository.a;
import com.tplink.tpm5.component.more.hybridmesh.repository.i;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.client.repository.k0;
import com.tplink.tpm5.component.network.device.bean.DeviceInfoItem;
import com.tplink.tpm5.component.smart.client.repository.r;
import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

public class r4 extends h {

    /* renamed from: s  reason: collision with root package name */
    public static final String f73934s = "network_fetch_loading";

    /* renamed from: t  reason: collision with root package name */
    public static final String f73935t = "network_fetch_unreachable";

    /* renamed from: u  reason: collision with root package name */
    public static final String f73936u = "network_fetch_gateway_disconnect";

    /* renamed from: v  reason: collision with root package name */
    public static final String f73937v = "network_fetch_done";

    /* renamed from: w  reason: collision with root package name */
    private static final int f73938w = 2;

    /* renamed from: e  reason: collision with root package name */
    private final d0<k<DeviceSpeedBean>> f73939e;

    /* renamed from: f  reason: collision with root package name */
    private final d0<GenericNetwork> f73940f;

    /* renamed from: g  reason: collision with root package name */
    private final d0<String> f73941g;

    /* renamed from: h  reason: collision with root package name */
    private String f73942h = null;

    /* renamed from: i  reason: collision with root package name */
    private b f73943i = null;

    /* renamed from: j  reason: collision with root package name */
    private final c0 f73944j;

    /* renamed from: k  reason: collision with root package name */
    private final k0 f73945k;

    /* renamed from: l  reason: collision with root package name */
    private final r f73946l;

    /* renamed from: m  reason: collision with root package name */
    private final com.tplink.tpm5.component.more.datasetting.repository.b f73947m;

    /* renamed from: n  reason: collision with root package name */
    private final a f73948n;

    /* renamed from: o  reason: collision with root package name */
    private final q f73949o;

    /* renamed from: p  reason: collision with root package name */
    private final com.tplink.tpm5.component.more.hybridmesh.repository.b f73950p;

    /* renamed from: q  reason: collision with root package name */
    private final com.tplink.tpm5.component.more.cpe.repository.r f73951q;

    /* renamed from: r  reason: collision with root package name */
    private final i f73952r;

    public r4(@NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
        d0<k<DeviceSpeedBean>> d0Var = new d0<>();
        this.f73939e = d0Var;
        d0<GenericNetwork> d0Var2 = new d0<>();
        this.f73940f = d0Var2;
        d0<String> d0Var3 = new d0<>();
        this.f73941g = d0Var3;
        c0 c0Var = (c0) t.a(this.f60585c, c0.class);
        this.f73944j = c0Var;
        this.f73947m = (com.tplink.tpm5.component.more.datasetting.repository.b) t.a(this.f60585c, com.tplink.tpm5.component.more.datasetting.repository.b.class);
        this.f73948n = (a) t.a(this.f60585c, a.class);
        this.f73949o = (q) t.a(this.f60585c, q.class);
        this.f73950p = (com.tplink.tpm5.component.more.hybridmesh.repository.b) t.a(this.f60585c, com.tplink.tpm5.component.more.hybridmesh.repository.b.class);
        k0 k0Var = (k0) t.a(this.f60585c, k0.class);
        this.f73945k = k0Var;
        r rVar = (r) t.a(this.f60585c, r.class);
        this.f73946l = rVar;
        this.f73951q = (com.tplink.tpm5.component.more.cpe.repository.r) t.a(this.f60585c, com.tplink.tpm5.component.more.cpe.repository.r.class);
        this.f73952r = (i) t.a(this.f60585c, i.class);
        d0Var.r(c0Var.R(), new m4(this));
        d0Var2.r(k0Var.m0(), new n4(this));
        d0Var2.r(rVar.b0(), new o4(this));
        d0Var2.r(this.f60585c.w(), new p4(this));
        c0Var.V();
        d0Var3.r(this.f60585c.v(), new q4(this));
        d0Var3.r(c0Var.M(), new z3(this));
    }

    private void M(DeviceInfoItem deviceInfoItem, Map<String, DeviceInfoItem> map) {
        if (deviceInfoItem != null && map != null && !map.isEmpty()) {
            while (deviceInfoItem != null && !deviceInfoItem.isGatewayDevice()) {
                deviceInfoItem.setBackupConnectionLine(true);
                deviceInfoItem = map.get(deviceInfoItem.getParentDeviceId());
            }
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ CpeInternetBriefInfoBean c0(k kVar) {
        if (kVar == null) {
            return null;
        }
        return (CpeInternetBriefInfoBean) kVar.c();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ k d0(k kVar) {
        if (kVar == null || kVar.c() == null) {
            return kVar;
        }
        boolean equals = f73934s.equals(this.f73941g.f());
        DataSettingBean dataSettingBean = (DataSettingBean) kVar.c();
        return equals ? k.k(dataSettingBean) : k.m(dataSettingBean);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ CpeInternetBriefInfoBean e0(k kVar) {
        if (kVar == null) {
            return null;
        }
        return (CpeInternetBriefInfoBean) kVar.c();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ k f0(k kVar) {
        if (kVar == null || kVar.c() == null) {
            return kVar;
        }
        boolean equals = f73934s.equals(this.f73941g.f());
        DataSettingBean dataSettingBean = (DataSettingBean) kVar.c();
        return equals ? k.k(dataSettingBean) : k.m(dataSettingBean);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ RadioFrequencyResult g0(k kVar) {
        if (kVar == null) {
            return null;
        }
        return (RadioFrequencyResult) kVar.c();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ RadioFrequencyResult h0(k kVar) {
        if (kVar == null) {
            return null;
        }
        return (RadioFrequencyResult) kVar.c();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i0(Map map) {
        k kVar;
        d0<k<DeviceSpeedBean>> d0Var;
        if (map != null) {
            DeviceSpeedBean deviceSpeedBean = (DeviceSpeedBean) map.get(this.f60585c.B());
            if (f73934s.equals(this.f73941g.f())) {
                d0Var = this.f73939e;
                kVar = k.k(deviceSpeedBean);
            } else {
                d0Var = this.f73939e;
                kVar = k.m(deviceSpeedBean);
            }
            d0Var.n(kVar);
            return;
        }
        this.f73939e.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j0(k kVar) {
        this.f73940f.n(this.f60585c.u());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k0(List list) {
        this.f73940f.n(this.f60585c.u());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l0(GenericNetwork genericNetwork) {
        this.f73940f.n(genericNetwork);
        p.t().C1(this.f60585c, this.f73944j.a0());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m0(NetworkConnectionResult networkConnectionResult) {
        d0<String> d0Var;
        String str;
        if (NetworkConnectionResult.RESET.equals(networkConnectionResult)) {
            this.f73942h = this.f73941g.f();
            this.f73941g.n(f73934s);
        } else if (NetworkConnectionResult.CONNECTED.equals(networkConnectionResult)) {
            this.f73940f.n(this.f60585c.u());
            this.f73941g.n(f73937v);
        }
        boolean K = this.f60585c.K();
        if (NetworkConnectionResult.UNREACHABLE.equals(networkConnectionResult) || NetworkConnectionResult.INTERNET_UNAVAILABLE.equals(networkConnectionResult)) {
            d0Var = this.f73941g;
            str = f73935t;
        } else if (K) {
            d0Var = this.f73941g;
            str = f73936u;
        } else if (NetworkConnectionResult.FORCED_OFFLINE.equals(networkConnectionResult)) {
            this.f73941g.n(f73937v);
            return;
        } else {
            return;
        }
        d0Var.n(str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n0(k kVar) {
        d0<String> d0Var;
        String str;
        if (kVar != null) {
            if (kVar.h() && f73934s.equals(this.f73941g.f())) {
                this.f73941g.n(f73934s);
            }
            if (kVar.j() || kVar.g()) {
                x0(a.C0470a.O5);
                boolean K = this.f60585c.K();
                NetworkConnectionResult f10 = this.f60585c.v().f();
                if (NetworkConnectionResult.UNREACHABLE.equals(f10) || NetworkConnectionResult.INTERNET_UNAVAILABLE.equals(f10)) {
                    d0Var = this.f73941g;
                    str = f73935t;
                } else if (K) {
                    d0Var = this.f73941g;
                    str = f73936u;
                } else {
                    d0Var = this.f73941g;
                    str = f73937v;
                }
                d0Var.n(str);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean o0(boolean z10, Long l10) throws Exception {
        return (z10 && this.f60585c.U2()) || O();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p0() throws Exception {
        x0(a.C0470a.P5);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ z q0(Long l10) throws Exception {
        return N() ? this.f73947m.f() : W() ? this.f73948n.f() : this.f73944j.Q(Collections.singletonList(this.f60585c.B())).doFinally(new g4(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 r0(Throwable th2) throws Exception {
        if (!ta.a.f(th2)) {
            return z.just(Boolean.TRUE).delay(2, TimeUnit.SECONDS, io.reactivex.schedulers.b.i());
        }
        this.f73943i = null;
        return z.error(th2);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 s0(z zVar) throws Exception {
        return zVar.flatMap(new e4(this));
    }

    private void x0(String str) {
        if (NetworkConnectionResult.CONNECTED.equals(this.f60585c.v().f())) {
            p.t().v1(str, this.f60585c);
        }
    }

    private void y0(DeviceInfoItem deviceInfoItem, boolean z10) {
        if (deviceInfoItem.isInetAvailable() && !z10) {
            deviceInfoItem.setInetAvailable(false);
        }
    }

    /* access modifiers changed from: private */
    public void z0() {
        p.t().C1(this.f60585c, this.f73944j.a0());
    }

    public String A() {
        return this.f60585c.z0();
    }

    public void B() {
        ArrayList arrayList = new ArrayList(2);
        if (N()) {
            arrayList.add(this.f73949o.F());
        }
        if (W()) {
            this.f73950p.F();
        }
        z.mergeDelayError(arrayList, 1).doFinally(new y3(this)).subscribe();
    }

    public List<DeviceInfoItem> C(List<GenericDevice> list) {
        Map<String, Integer> z10 = z();
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = new HashMap();
        DeviceInfoItem deviceInfoItem = null;
        DeviceInfoItem deviceInfoItem2 = null;
        boolean z11 = false;
        for (GenericDevice next : list) {
            String deviceId = next.getDeviceId();
            DeviceInfoItem deviceInfoItem3 = new DeviceInfoItem(next);
            c cVar = this.f60585c;
            if (cVar != null) {
                deviceInfoItem3.setMasterDeviceOperationMode(cVar.F0());
                deviceInfoItem3.setMasterDeviceId(this.f60585c.r0());
            }
            if (z10 == null || z10.isEmpty() || !z10.containsKey(deviceId) || z10.get(deviceId) == null) {
                deviceInfoItem3.setClientNum(0);
            } else {
                deviceInfoItem3.setClientNum(z10.get(deviceId).intValue());
            }
            if (deviceInfoItem3.isReBackup()) {
                deviceInfoItem = deviceInfoItem3;
            }
            if (next.isMasterDevice()) {
                z11 = ld.b.s0(next);
            }
            if (next.isAgentDevice() && !ld.b.d0(next)) {
                deviceInfoItem2 = deviceInfoItem3;
            }
            arrayList.add(deviceInfoItem3);
            hashMap.put(deviceInfoItem3.getDeviceId(), deviceInfoItem3);
        }
        M(deviceInfoItem, hashMap);
        if (deviceInfoItem2 != null) {
            y0(deviceInfoItem2, z11);
        }
        return arrayList;
    }

    public LiveData<k<DeviceSpeedBean>> D() {
        return this.f73939e;
    }

    public LiveData<CpeInternetBriefInfoBean> E() {
        return r0.b(this.f73950p.E(), new c4());
    }

    public LiveData<k<DataSettingBean>> F() {
        return r0.b(this.f73948n.g(), new b4(this));
    }

    public LiveData<RadioFrequencyResult> G() {
        return r0.b(this.f73952r.f(), new h4());
    }

    public String H() {
        String str = this.f73942h;
        return str == null ? f73937v : str;
    }

    public GenericNetwork I() {
        return this.f60585c.u();
    }

    public String J() {
        c cVar = this.f60585c;
        if (cVar != null) {
            return cVar.r();
        }
        return null;
    }

    public LiveData<String> K() {
        return this.f73941g;
    }

    public LiveData<RadioFrequencyResult> L() {
        return r0.b(this.f73951q.f(), new a4());
    }

    public boolean N() {
        return (this.f60585c.S1() && this.f60585c.j6() && this.f60585c.u2()) || this.f60585c.b5();
    }

    public boolean O() {
        return N() || W();
    }

    public boolean P() {
        return this.f60585c.V1() || this.f73945k.b1() || this.f73946l.M0();
    }

    public boolean Q() {
        if (this.f60585c.u2()) {
            return S();
        }
        return true;
    }

    public boolean R() {
        return this.f60585c.Q2();
    }

    public boolean S() {
        return this.f60585c.U2() && this.f60585c.j() != null && ld.b.C0(this.f60585c.j());
    }

    public boolean T() {
        return this.f60585c.t3();
    }

    public boolean U() {
        return this.f60585c.v4();
    }

    public boolean V() {
        return this.f60585c.F4();
    }

    public boolean W() {
        return this.f60585c.y4() && this.f60585c.I4();
    }

    public boolean X() {
        return this.f60585c.b5();
    }

    public boolean Y() {
        return this.f60585c.h6();
    }

    public boolean Z() {
        return this.f60585c.h7();
    }

    public boolean a0() {
        return this.f60585c.U8();
    }

    public boolean b0() {
        return this.f60585c.j9();
    }

    public void u0(boolean z10) {
        w0();
        this.f73943i = z.timer(0, TimeUnit.SECONDS, io.reactivex.schedulers.b.d()).filter(new i4(this, z10)).flatMap(new j4(this)).retryWhen(new k4(this)).repeatWhen(new l4()).subscribe();
    }

    public void v() {
        ArrayList arrayList = new ArrayList(2);
        if (N()) {
            arrayList.add(this.f73949o.F());
        }
        if (W()) {
            arrayList.add(this.f73950p.F());
        }
        if (Z()) {
            arrayList.add(this.f73951q.g());
        }
        if (V()) {
            arrayList.add(this.f73952r.g());
        }
        z.mergeDelayError(arrayList, 1).subscribe();
    }

    public void v0(boolean z10) {
        c cVar = this.f60585c;
        if (cVar == null || ((!z10 || !cVar.U2()) && !O())) {
            w0();
            return;
        }
        b bVar = this.f73943i;
        if (bVar == null || bVar.isDisposed()) {
            u0(true);
        }
    }

    public LiveData<CpeInternetBriefInfoBean> w() {
        return r0.b(this.f73949o.E(), new f4());
    }

    public void w0() {
        b bVar = this.f73943i;
        if (bVar != null && !bVar.isDisposed()) {
            this.f73943i.dispose();
            this.f73943i = null;
        }
    }

    public LiveData<GenericNetwork> x() {
        return this.f73940f;
    }

    public LiveData<k<DataSettingBean>> y() {
        return r0.b(this.f73947m.g(), new d4(this));
    }

    public Map<String, Integer> z() {
        HashMap hashMap = new HashMap();
        for (ClientBean next : this.f73945k.d0()) {
            if (next.isOnline()) {
                String B = (next.getLinkedDeviceInfo() == null || TextUtils.isEmpty(next.getLinkedDeviceInfo().getDeviceId())) ? this.f60585c.B() : next.getLinkedDeviceInfo().getDeviceId();
                Integer num = (Integer) hashMap.get(B);
                hashMap.put(B, num == null ? 1 : Integer.valueOf(num.intValue() + 1));
            }
        }
        for (IotClientBean next2 : this.f73946l.K()) {
            if (next2.isOnline()) {
                String B2 = next2.getLinked_device_info() == null ? this.f60585c.B() : next2.getLinked_device_info().getDeviceId();
                Integer num2 = (Integer) hashMap.get(B2);
                hashMap.put(B2, num2 == null ? 1 : Integer.valueOf(num2.intValue() + 1));
            }
        }
        return hashMap;
    }
}
