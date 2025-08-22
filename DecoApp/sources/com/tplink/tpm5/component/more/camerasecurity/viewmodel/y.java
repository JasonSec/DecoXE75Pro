package com.tplink.tpm5.component.more.camerasecurity.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.core.util.n;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.apps.data.client.model.ClientSampleModel;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.feature.parentalcontrols.onthego.viewmodel.g0;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent2;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.camerasecurity.repository.bo.AutoBlockBean;
import com.tplink.tpm5.component.more.camerasecurity.repository.bo.CameraClientBean;
import com.tplink.tpm5.component.more.camerasecurity.repository.bo.CameraSecurityBean;
import com.tplink.tpm5.component.more.camerasecurity.repository.bo.HomeModeBean;
import com.tplink.tpm5.component.more.camerasecurity.repository.bo.TimeBlockBean;
import com.tplink.tpm5.component.more.camerasecurity.repository.bo.TimeBlockModeBean;
import com.tplink.tpm5.component.more.camerasecurity.repository.g;
import com.tplink.tpm5.component.network.client.di.ClientModule;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.client.repository.bo.ClientSpeedBean;
import com.tplink.tpm5.component.network.client.repository.k0;
import com.tplink.tpm5.component.network.client.view.q7;
import com.tplink.tpm5.component.smart.client.repository.bo.EnumIotInetStatus;
import com.tplink.tpm5.component.smart.client.repository.r;
import com.tplink.tpm5.component.smart.repository.x;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import q4.a;

public class y extends h {

    /* renamed from: t  reason: collision with root package name */
    private static final int f61845t = 1;

    /* renamed from: u  reason: collision with root package name */
    public static final int f61846u = 32;

    /* renamed from: e  reason: collision with root package name */
    private final g f61847e = ((g) t.a(this.f60585c, g.class));

    /* renamed from: f  reason: collision with root package name */
    private final k0 f61848f = ((k0) t.a(this.f60585c, k0.class));

    /* renamed from: g  reason: collision with root package name */
    private final r f61849g = ((r) t.a(this.f60585c, r.class));

    /* renamed from: h  reason: collision with root package name */
    private final a f61850h = ClientModule.f72455a.a(this.f60585c);

    /* renamed from: i  reason: collision with root package name */
    private final SingleLiveEvent2<Integer> f61851i = new SingleLiveEvent2<>();

    /* renamed from: j  reason: collision with root package name */
    private final f0<Boolean> f61852j = new f0<>();

    /* renamed from: k  reason: collision with root package name */
    private final f0<Boolean> f61853k = new f0<>();

    /* renamed from: l  reason: collision with root package name */
    private final f0<n<List<ig.a>, List<ig.a>>> f61854l = new f0<>();

    /* renamed from: m  reason: collision with root package name */
    private final f0<List<ig.a>> f61855m = new f0<>();

    /* renamed from: n  reason: collision with root package name */
    private b f61856n = null;

    /* renamed from: o  reason: collision with root package name */
    private b f61857o = null;

    /* renamed from: p  reason: collision with root package name */
    private TimeBlockBean f61858p;

    /* renamed from: q  reason: collision with root package name */
    private TimeBlockBean f61859q = new TimeBlockBean();

    /* renamed from: r  reason: collision with root package name */
    private List<String> f61860r;

    /* renamed from: s  reason: collision with root package name */
    private List<String> f61861s = new ArrayList();

    public y(@NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
        W();
    }

    /* access modifiers changed from: private */
    /* renamed from: C */
    public n<List<ig.a>, List<ig.a>> f0(List<String> list, boolean z10) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        List P = z10 ? P() : new ArrayList(this.f61847e.v());
        ig.a aVar = null;
        for (ClientBean next : z()) {
            if (!list.contains(next.getMac()) && !P.contains(next.getMac()) && !e0(next)) {
                ig.a aVar2 = new ig.a(next.getMac(), next.getName(), next.getClientType(), next.isOnline(), next.getIp());
                aVar2.j(this.f61850h.m(next.getMac()));
                if (a0(next.isOnline(), next.getMac(), next.getIp())) {
                    aVar = aVar2;
                } else if ("phone".equals(next.getClientType()) || "Mobile".equals(next.getClientType())) {
                    arrayList.add(aVar2);
                } else {
                    arrayList2.add(aVar2);
                }
            }
        }
        T0(arrayList);
        T0(arrayList2);
        if (aVar != null) {
            if ("phone".equals(aVar.c()) || "Mobile".equals(aVar.c())) {
                arrayList.add(0, aVar);
            } else {
                arrayList2.add(0, aVar);
            }
        }
        return n.a(arrayList, arrayList2);
    }

    private void C0() {
        W();
    }

    private List<CameraClientBean> G(List<String> list) {
        List<ig.a> N = N(list);
        ArrayList arrayList = new ArrayList();
        for (ig.a next : N) {
            arrayList.add(new CameraClientBean(next.e(), next.f(), next.c()));
        }
        return arrayList;
    }

    private io.reactivex.a K0(CameraSecurityBean cameraSecurityBean) {
        return this.f61847e.J(cameraSecurityBean).M(new h());
    }

    private void T0(List<ig.a> list) {
        Collections.sort(list, new t());
    }

    private void W() {
        TimeBlockBean p10 = this.f61847e.p();
        this.f61858p = p10;
        this.f61859q.merge(p10);
        if (this.f61847e.r().f() != null && this.f61847e.r().f().c() != null && ((CameraSecurityBean) this.f61847e.r().f().c()).getHomeMode() != null) {
            HomeModeBean homeMode = ((CameraSecurityBean) this.f61847e.r().f().c()).getHomeMode();
            if (homeMode.getAutoBlock() == null || homeMode.getAutoBlock().getTriggerClientList() == null) {
                this.f61861s.clear();
                return;
            }
            this.f61861s.clear();
            for (CameraClientBean mac : homeMode.getAutoBlock().getTriggerClientList()) {
                this.f61861s.add(mac.getMac());
            }
        }
    }

    private boolean a0(boolean z10, String str, String str2) {
        return z10 && ExtensionsKt.C(getApplication(), str, str2);
    }

    private boolean d0(TimeBlockBean timeBlockBean) {
        if (!Objects.equals(timeBlockBean.getEnable(), this.f61858p.getEnable())) {
            return true;
        }
        if (timeBlockBean.getEnable() != null && !timeBlockBean.getEnable().booleanValue() && this.f61858p.getEnable() != null && !this.f61858p.getEnable().booleanValue()) {
            return false;
        }
        if (!Objects.equals(timeBlockBean.getMode(), this.f61858p.getMode())) {
            return true;
        }
        if ("daily".equals(this.f61858p.getMode())) {
            return timeBlockBean.getDaily() == null || !Objects.equals(timeBlockBean.getDaily().getTimeBegin(), this.f61858p.getDaily().getTimeBegin()) || !Objects.equals(timeBlockBean.getDaily().getTimeEnd(), this.f61858p.getDaily().getTimeEnd());
        }
        if (!Objects.equals(timeBlockBean.getCustomWorkday(), this.f61858p.getCustomWorkday())) {
            return true;
        }
        if (this.f61858p.getWorkday() == null || (Objects.equals(timeBlockBean.getWorkday().getEnable(), this.f61858p.getWorkday().getEnable()) && Objects.equals(timeBlockBean.getWorkday().getTimeBegin(), this.f61858p.getWorkday().getTimeBegin()) && Objects.equals(timeBlockBean.getWorkday().getTimeEnd(), this.f61858p.getWorkday().getTimeEnd()))) {
            return this.f61858p.getWeekend() != null && (!Objects.equals(timeBlockBean.getWeekend().getEnable(), this.f61858p.getWeekend().getEnable()) || !Objects.equals(timeBlockBean.getWeekend().getTimeBegin(), this.f61858p.getWeekend().getTimeBegin()) || !Objects.equals(timeBlockBean.getWeekend().getTimeEnd(), this.f61858p.getWeekend().getTimeEnd()));
        }
        return true;
    }

    private boolean e0(ClientBean clientBean) {
        return clientBean.isOnline() && clientBean.getLinkedDeviceInfo() != null && clientBean.getLinkedDeviceInfo().getConnectionType() != null && clientBean.getLinkedDeviceInfo().getConnectionType().contains(EnumConnectionType.WIRED);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g0(boolean z10, List list) throws Exception {
        this.f61851i.n(0);
        w();
        p.t().Z1(true, z10, list, true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h0(boolean z10, List list, Throwable th2) throws Exception {
        if (th2 instanceof TMPException) {
            this.f61851i.n(Integer.valueOf(((TMPException) th2).getErrCode()));
        } else {
            this.f61851i.n(1);
        }
        p.t().Z1(true, z10, list, false);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ e0 i0(Throwable th2) throws Exception {
        return ta.a.f(th2) ? z.error(th2) : z.just(Boolean.TRUE).delay(1, TimeUnit.SECONDS);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m0(AutoBlockBean autoBlockBean, Throwable th2) throws Exception {
        if (th2 instanceof TMPException) {
            this.f61851i.n(Integer.valueOf(((TMPException) th2).getErrCode()));
        } else {
            this.f61851i.n(1);
        }
        if (autoBlockBean != null && autoBlockBean.getTriggerClientList() != null) {
            p.t().V1(autoBlockBean.getTriggerClientList(), false);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n0(AutoBlockBean autoBlockBean) throws Exception {
        this.f61851i.n(0);
        w();
        if (autoBlockBean != null && autoBlockBean.getTriggerClientList() != null) {
            p.t().V1(autoBlockBean.getTriggerClientList(), true);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o0(boolean z10) throws Exception {
        this.f61851i.n(0);
        w();
        p.t().W1(z10, true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p0(boolean z10, Throwable th2) throws Exception {
        if (th2 instanceof TMPException) {
            this.f61851i.n(Integer.valueOf(((TMPException) th2).getErrCode()));
        } else {
            this.f61851i.n(1);
        }
        p.t().W1(z10, false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r0(HomeModeBean homeModeBean) throws Exception {
        this.f61851i.n(0);
        w();
        p.t().X1(homeModeBean, true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s0(HomeModeBean homeModeBean, Throwable th2) throws Exception {
        if (th2 instanceof TMPException) {
            this.f61851i.n(Integer.valueOf(((TMPException) th2).getErrCode()));
        } else {
            this.f61851i.n(1);
        }
        p.t().X1(homeModeBean, false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t0(TimeBlockBean timeBlockBean) throws Exception {
        this.f61851i.n(0);
        w();
        p.t().c2(timeBlockBean, true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u0(TimeBlockBean timeBlockBean, Throwable th2) throws Exception {
        if (th2 instanceof TMPException) {
            this.f61851i.n(Integer.valueOf(((TMPException) th2).getErrCode()));
        } else {
            this.f61851i.n(1);
        }
        p.t().c2(timeBlockBean, false);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int v0(ig.a aVar, ig.a aVar2) {
        String c10 = aVar.c();
        String c11 = aVar2.c();
        String f10 = aVar.f();
        String f11 = aVar2.f();
        boolean h10 = aVar.h();
        boolean h11 = aVar2.h();
        String e10 = aVar.e();
        String e11 = aVar2.e();
        if (Objects.equals(c10, c11)) {
            return q7.h(f10, h10, e10, f11, h11, e11);
        }
        if ("IP Camera".equals(c11)) {
            return 1;
        }
        if ("IP Camera".equals(c10)) {
            return -1;
        }
        return q7.h(f10, h10, e10, f11, h11, e11);
    }

    private void w() {
        b bVar = this.f61857o;
        if (bVar != null) {
            bVar.dispose();
            this.f61857o = null;
        }
        this.f61857o = this.f61847e.k(10).J0();
    }

    /* access modifiers changed from: private */
    public List<ig.a> x() {
        List<String> v10 = this.f61847e.v();
        v10.addAll(this.f61847e.x());
        ArrayList arrayList = new ArrayList();
        if (this.f60585c.l2()) {
            for (ClientBean next : z()) {
                if (!v10.contains(next.getMac()) && !a0(next.isOnline(), next.getMac(), next.getIp())) {
                    ClientSampleModel m10 = this.f61850h.m(next.getMac());
                    ig.a aVar = new ig.a(next.getMac(), next.getName(), next.getClientType(), next.isOnline(), next.getIp());
                    aVar.j(m10);
                    arrayList.add(aVar);
                }
            }
        }
        if (this.f60585c.m5()) {
            for (IotClientBean next2 : this.f61849g.w0()) {
                String o10 = ExtensionsKt.o(next2);
                if (o10 != null && !o10.isEmpty() && !v10.contains(o10)) {
                    ClientSampleModel m11 = this.f61850h.m(o10);
                    ig.a aVar2 = new ig.a(o10, next2.getName(), "iot_device", next2.getInet_status() == x.C(EnumIotInetStatus.ONLINE), x.g(next2.getCategory()), next2.getSubcategory());
                    aVar2.j(m11);
                    arrayList.add(aVar2);
                }
            }
        }
        T0(arrayList);
        return arrayList;
    }

    public List<String> A() {
        return this.f61861s;
    }

    public void A0(String str) {
        U0();
        this.f61856n = this.f61848f.o0(str).retryWhen(new k()).repeatWhen(new l()).subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
    }

    public void B(List<String> list, boolean z10) {
        z subscribeOn = z.fromCallable(new f(this, list, z10)).subscribeOn(io.reactivex.schedulers.b.d());
        f0<n<List<ig.a>, List<ig.a>>> f0Var = this.f61854l;
        Objects.requireNonNull(f0Var);
        subscribeOn.subscribe(new p(f0Var));
    }

    public void B0(String str) {
        if (this.f61847e.u() != null) {
            ArrayList arrayList = new ArrayList(this.f61847e.u());
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (Objects.equals(((CameraClientBean) arrayList.get(size)).getMac(), str)) {
                    arrayList.remove(size);
                }
            }
            w0(arrayList, false);
        }
    }

    public int D() {
        return this.f61847e.m();
    }

    public void D0() {
        this.f61858p.merge(this.f61859q);
    }

    public LiveData<n<List<ig.a>, List<ig.a>>> E() {
        return this.f61854l;
    }

    public void E0() {
        this.f61859q.merge(this.f61858p);
    }

    public TimeBlockBean F() {
        return this.f61859q;
    }

    public void F0(AutoBlockBean autoBlockBean) {
        CameraSecurityBean cameraSecurityBean = new CameraSecurityBean();
        HomeModeBean homeModeBean = new HomeModeBean();
        homeModeBean.setAutoBlock(autoBlockBean);
        cameraSecurityBean.setHomeMode(homeModeBean);
        K0(cameraSecurityBean).L0(new v(this, autoBlockBean), new w(this, autoBlockBean));
    }

    public void G0(List<String> list) {
        this.f61861s.clear();
        this.f61861s.addAll(list);
    }

    public LiveData<k<CameraSecurityBean>> H() {
        return this.f61847e.r();
    }

    public void H0(List<String> list) {
        AutoBlockBean autoBlockBean = new AutoBlockBean();
        ArrayList arrayList = new ArrayList();
        for (String J : list) {
            ig.a J2 = J(J);
            if (J2 != null) {
                arrayList.add(new CameraClientBean(J2.e(), J2.f(), J2.c()));
            }
        }
        autoBlockBean.setEnable(Boolean.valueOf(!arrayList.isEmpty()));
        autoBlockBean.setTriggerClientList(arrayList);
        F0(autoBlockBean);
    }

    public LiveData<Integer> I() {
        return this.f61851i;
    }

    public void I0(boolean z10) {
        CameraSecurityBean cameraSecurityBean = new CameraSecurityBean();
        HomeModeBean homeModeBean = new HomeModeBean();
        homeModeBean.setInternetBlocked(Boolean.valueOf(z10));
        cameraSecurityBean.setHomeMode(homeModeBean);
        K0(cameraSecurityBean).L0(new i(this, z10), new j(this, z10));
    }

    public ig.a J(String str) {
        ArrayList<ClientBean> arrayList = new ArrayList<>(z());
        ArrayList<IotClientBean> arrayList2 = new ArrayList<>(this.f61849g.w0());
        for (ClientBean clientBean : arrayList) {
            if (Objects.equals(str, clientBean.getMac())) {
                return new ig.a(clientBean.getMac(), clientBean.getName(), clientBean.getClientType(), clientBean.isOnline(), clientBean.getIp());
            }
        }
        for (IotClientBean iotClientBean : arrayList2) {
            if (Objects.equals(str, ExtensionsKt.o(iotClientBean))) {
                return new ig.a(str, iotClientBean.getName(), "iot_device", iotClientBean.getInet_status() == x.C(EnumIotInetStatus.ONLINE), x.g(iotClientBean.getCategory()), iotClientBean.getSubcategory());
            }
        }
        return null;
    }

    public void J0(Boolean bool, String str) {
        this.f61858p.setEnable(bool);
        this.f61858p.setMode(str);
    }

    public List<String> K(List<CameraClientBean> list) {
        ArrayList arrayList = new ArrayList();
        for (CameraClientBean mac : list) {
            arrayList.add(mac.getMac());
        }
        return arrayList;
    }

    public LiveData<ClientSpeedBean> L() {
        return this.f61848f.p0();
    }

    public void L0(Byte b10) {
        this.f61858p.setCustomWorkday(b10);
    }

    public List<ig.a> M(List<CameraClientBean> list) {
        if (list == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (CameraClientBean mac : list) {
            arrayList.add(mac.getMac());
        }
        return N(arrayList);
    }

    public void M0(HomeModeBean homeModeBean) {
        CameraSecurityBean cameraSecurityBean = new CameraSecurityBean();
        cameraSecurityBean.setHomeMode(homeModeBean);
        K0(cameraSecurityBean).L0(new x(this, homeModeBean), new g(this, homeModeBean));
    }

    public List<ig.a> N(List<String> list) {
        ArrayList arrayList = new ArrayList();
        for (ClientBean next : z()) {
            if (list.contains(next.getMac())) {
                arrayList.add(new ig.a(next.getMac(), next.getName(), next.getClientType(), next.isOnline(), next.getIp()));
            }
        }
        for (IotClientBean next2 : this.f61849g.w0()) {
            String o10 = ExtensionsKt.o(next2);
            if (o10 != null && !o10.isEmpty() && list.contains(o10)) {
                arrayList.add(new ig.a(o10, next2.getName(), "iot_device", next2.getInet_status() == x.C(EnumIotInetStatus.ONLINE), x.g(next2.getCategory()), next2.getSubcategory()));
            }
        }
        T0(arrayList);
        return arrayList;
    }

    public void N0(List<String> list) {
        if (this.f61860r == null) {
            this.f61860r = new ArrayList();
        }
        if (list != null) {
            this.f61860r.clear();
            this.f61860r.addAll(list);
        }
    }

    public CameraClientBean O(String str) {
        return this.f61847e.t(str);
    }

    public void O0(int i10, int i11, int i12, int i13, int i14, int i15) {
        P0(i10, i11, i12, i13, i14, i15, (Boolean) null, (Boolean) null);
    }

    public List<String> P() {
        return this.f61860r;
    }

    public void P0(int i10, int i11, int i12, int i13, int i14, int i15, Boolean bool, Boolean bool2) {
        if (this.f61858p.getDaily() == null) {
            this.f61858p.setDaily(new TimeBlockModeBean(1200, 450));
        }
        if (i10 >= 0) {
            this.f61858p.getDaily().setTimeBegin(Integer.valueOf(i10));
        }
        if (i11 >= 0) {
            this.f61858p.getDaily().setTimeEnd(Integer.valueOf(i11));
        }
        if (this.f61858p.getWorkday() == null) {
            this.f61858p.setWorkday(new TimeBlockModeBean(1200, 450));
        }
        if (i12 >= 0) {
            this.f61858p.getWorkday().setTimeBegin(Integer.valueOf(i12));
        }
        if (i13 >= 0) {
            this.f61858p.getWorkday().setTimeEnd(Integer.valueOf(i13));
        }
        if (bool != null) {
            this.f61858p.getWorkday().setEnable(bool);
        }
        if (this.f61858p.getWeekend() == null) {
            this.f61858p.setWeekend(new TimeBlockModeBean(1200, 450));
        }
        if (i14 >= 0) {
            this.f61858p.getWeekend().setTimeBegin(Integer.valueOf(i14));
        }
        if (i15 >= 0) {
            this.f61858p.getWeekend().setTimeEnd(Integer.valueOf(i15));
        }
        if (bool2 != null) {
            this.f61858p.getWeekend().setEnable(bool2);
        }
    }

    public GenericDevice Q() {
        return this.f60585c.j();
    }

    public void Q0(TimeBlockBean timeBlockBean) {
        this.f61858p = timeBlockBean;
    }

    public TimeBlockBean R() {
        return this.f61847e.p();
    }

    public void R0() {
        C0();
        this.f61853k.n(Boolean.TRUE);
    }

    public LiveData<Boolean> S() {
        return this.f61852j;
    }

    public void S0(TimeBlockBean timeBlockBean) {
        CameraSecurityBean cameraSecurityBean = new CameraSecurityBean();
        HomeModeBean homeModeBean = new HomeModeBean();
        homeModeBean.setTimingBlock(timeBlockBean);
        cameraSecurityBean.setHomeMode(homeModeBean);
        K0(cameraSecurityBean).L0(new r(this, timeBlockBean), new s(this, timeBlockBean));
    }

    public TimeBlockBean T() {
        return this.f61858p;
    }

    public LiveData<Boolean> U() {
        return this.f61853k;
    }

    public void U0() {
        b bVar = this.f61856n;
        if (bVar != null) {
            bVar.dispose();
            this.f61856n = null;
        }
    }

    public LiveData<List<ig.a>> V() {
        return this.f61855m;
    }

    public boolean X(List<String> list) {
        return this.f61847e.z(list);
    }

    public boolean Y() {
        return this.f61847e.A();
    }

    public boolean Z(List<String> list) {
        if (list.size() != this.f61861s.size()) {
            return true;
        }
        for (String contains : list) {
            if (!this.f61861s.contains(contains)) {
                return true;
            }
        }
        return false;
    }

    public boolean b0() {
        return (this.f61847e.r() == null || this.f61847e.r().f() == null || this.f61847e.r().f().c() == null || ((CameraSecurityBean) this.f61847e.r().f().c()).getHomeMode() == null || ((CameraSecurityBean) this.f61847e.r().f().c()).getHomeMode().getTimingBlock() == null) ? Boolean.TRUE.equals(this.f61858p.getEnable()) : d0(((CameraSecurityBean) this.f61847e.r().f().c()).getHomeMode().getTimingBlock());
    }

    public boolean c0() {
        return d0(this.f61859q);
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        b bVar = this.f61857o;
        if (bVar != null) {
            bVar.dispose();
            this.f61857o = null;
        }
        b bVar2 = this.f61856n;
        if (bVar2 != null) {
            bVar2.dispose();
            this.f61856n = null;
        }
    }

    public void u(List<String> list) {
        ArrayList arrayList = new ArrayList();
        for (ClientBean next : z()) {
            if (list.contains(next.getMac())) {
                arrayList.add(new CameraClientBean(next.getMac(), next.getName(), next.getClientType()));
            }
        }
        for (IotClientBean next2 : this.f61849g.w0()) {
            String o10 = ExtensionsKt.o(next2);
            if (o10 != null && !o10.isEmpty() && list.contains(o10)) {
                arrayList.add(new CameraClientBean(o10, next2.getName(), "iot_device"));
            }
        }
        if (this.f61847e.u() != null) {
            arrayList.addAll(this.f61847e.u());
        }
        w0(arrayList, true);
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0039  */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x0026  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void v(boolean r4) {
        /*
            r3 = this;
            com.tplink.tpm5.component.more.camerasecurity.repository.bo.HomeModeBean r0 = new com.tplink.tpm5.component.more.camerasecurity.repository.bo.HomeModeBean
            r0.<init>()
            java.util.List<java.lang.String> r1 = r3.f61860r
            r2 = 0
            if (r1 == 0) goto L_0x0012
            java.util.List r1 = r3.G(r1)
        L_0x000e:
            r0.setCameraList(r1)
            goto L_0x0024
        L_0x0012:
            com.tplink.tpm5.component.more.camerasecurity.repository.g r1 = r3.f61847e
            java.util.List r1 = r1.u()
            if (r1 == 0) goto L_0x0021
            com.tplink.tpm5.component.more.camerasecurity.repository.g r1 = r3.f61847e
            java.util.List r1 = r1.u()
            goto L_0x000e
        L_0x0021:
            r0.setCameraList(r2)
        L_0x0024:
            if (r4 == 0) goto L_0x0039
            com.tplink.tpm5.component.more.camerasecurity.repository.bo.TimeBlockBean r4 = r3.f61859q
            r0.setTimingBlock(r4)
            com.tplink.tpm5.component.more.camerasecurity.repository.bo.AutoBlockBean r4 = new com.tplink.tpm5.component.more.camerasecurity.repository.bo.AutoBlockBean
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            java.util.List<java.lang.String> r2 = r3.f61861s
            java.util.List r2 = r3.G(r2)
            r4.<init>(r1, r2)
            goto L_0x0060
        L_0x0039:
            com.tplink.tpm5.component.more.camerasecurity.repository.bo.TimeBlockBean r4 = r3.f61859q
            r4.setDaily(r2)
            com.tplink.tpm5.component.more.camerasecurity.repository.bo.TimeBlockBean r4 = r3.f61859q
            r4.setWeekend(r2)
            com.tplink.tpm5.component.more.camerasecurity.repository.bo.TimeBlockBean r4 = r3.f61859q
            r4.setWorkday(r2)
            com.tplink.tpm5.component.more.camerasecurity.repository.bo.TimeBlockBean r4 = r3.f61859q
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r4.setEnable(r1)
            com.tplink.tpm5.component.more.camerasecurity.repository.bo.TimeBlockBean r4 = r3.f61859q
            r0.setTimingBlock(r4)
            com.tplink.tpm5.component.more.camerasecurity.repository.bo.AutoBlockBean r4 = new com.tplink.tpm5.component.more.camerasecurity.repository.bo.AutoBlockBean
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r4.<init>(r1, r2)
        L_0x0060:
            r0.setAutoBlock(r4)
            r3.M0(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.camerasecurity.viewmodel.y.v(boolean):void");
    }

    public void w0(List<CameraClientBean> list, boolean z10) {
        CameraSecurityBean cameraSecurityBean = new CameraSecurityBean();
        HomeModeBean homeModeBean = new HomeModeBean();
        homeModeBean.setCameraList(list);
        cameraSecurityBean.setHomeMode(homeModeBean);
        K0(cameraSecurityBean).L0(new m(this, z10, list), new n(this, z10, list));
    }

    public void x0() {
        this.f61859q.merge(this.f61858p);
        if (this.f61859q.getEnable() != null && !this.f61859q.getEnable().booleanValue()) {
            this.f61859q.setMode((String) null);
            this.f61859q.setDaily((TimeBlockModeBean) null);
        } else if (this.f61859q.getMode() == null || !"daily".equals(this.f61859q.getMode())) {
            if (this.f61859q.getMode() != null && "workday".equals(this.f61859q.getMode())) {
                this.f61859q.setDaily((TimeBlockModeBean) null);
            }
            S0(this.f61859q);
        }
        this.f61859q.setWeekend((TimeBlockModeBean) null);
        this.f61859q.setWorkday((TimeBlockModeBean) null);
        S0(this.f61859q);
    }

    public void y() {
        z subscribeOn = z.fromCallable(new o(this)).subscribeOn(io.reactivex.schedulers.b.d());
        f0<List<ig.a>> f0Var = this.f61855m;
        Objects.requireNonNull(f0Var);
        subscribeOn.subscribe(new g0(f0Var));
    }

    public void y0() {
        this.f61852j.n(Boolean.valueOf(b0()));
    }

    public List<ClientBean> z() {
        return this.f61848f.d0();
    }

    public void z0(TimeBlockBean timeBlockBean) {
        this.f61858p.merge(timeBlockBean);
    }
}
