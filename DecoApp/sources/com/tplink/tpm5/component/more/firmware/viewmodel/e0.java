package com.tplink.tpm5.component.more.firmware.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.tplink.apps.data.security.homeshield.repository.l0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.cloud.c;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.apps.network.manager.model.TmpGenericDevice;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.libtpnetwork.mesh.common.MeshTmpDevice;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.global.MeshNetworkManager;
import com.tplink.libtpnetwork.mesh.repository.bo.negotiation.ProviderExtraBean;
import com.tplink.libtpnetwork.mesh.repository.s1;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent2;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.analysis.bean.FirmwareDownloadAnalysisBean;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.antivirus.avira.di.SecurityModule;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.firmware.repository.bo.AutoUpdateBean;
import com.tplink.tpm5.component.more.firmware.repository.bo.LatestFirmwareBean;
import com.tplink.tpm5.component.more.firmware.repository.bo.UpdateProgressBean;
import com.tplink.tpm5.component.more.firmware.repository.bo.UpdateSyncBean;
import com.tplink.tpm5.component.more.firmware.repository.bo.UpdateTimeBean;
import com.tplink.tpm5.component.more.firmware.repository.m;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import gh.a;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import ld.b;
import org.jetbrains.annotations.NotNull;

public class e0 extends h {

    /* renamed from: e  reason: collision with root package name */
    private final s1 f62992e = ((s1) t.a(this.f60585c, s1.class));

    /* renamed from: f  reason: collision with root package name */
    private final m f62993f = ((m) t.a(this.f60585c, m.class));

    /* renamed from: g  reason: collision with root package name */
    private final l0 f62994g = SecurityModule.f59697a.b(this.f60585c);

    /* renamed from: h  reason: collision with root package name */
    protected final MeshNetworkManager f62995h = ((MeshNetworkManager) c.c(this.f60585c.g()).a(MeshNetworkManager.class));

    /* renamed from: i  reason: collision with root package name */
    private final List<String> f62996i = new ArrayList();

    /* renamed from: j  reason: collision with root package name */
    private final List<String> f62997j = new ArrayList();

    /* renamed from: k  reason: collision with root package name */
    private final List<LatestFirmwareBean> f62998k = new ArrayList();

    /* renamed from: l  reason: collision with root package name */
    private volatile boolean f62999l = false;

    /* renamed from: m  reason: collision with root package name */
    private final f0<List<a>> f63000m = new f0<>();

    /* renamed from: n  reason: collision with root package name */
    private final f0<Integer> f63001n = new f0<>();

    /* renamed from: o  reason: collision with root package name */
    private final f0<Integer> f63002o = new f0<>();

    /* renamed from: p  reason: collision with root package name */
    private final f0<Boolean> f63003p = new f0<>();

    /* renamed from: q  reason: collision with root package name */
    private final f0<UpdateTimeBean> f63004q = new f0<>();

    /* renamed from: r  reason: collision with root package name */
    private final f0<UpdateProgressBean> f63005r = new f0<>();

    /* renamed from: s  reason: collision with root package name */
    private final io.reactivex.disposables.a f63006s = new io.reactivex.disposables.a();

    /* renamed from: t  reason: collision with root package name */
    private final io.reactivex.disposables.a f63007t = new io.reactivex.disposables.a();

    /* renamed from: u  reason: collision with root package name */
    private final f0<Boolean> f63008u = new f0<>();

    /* renamed from: v  reason: collision with root package name */
    private final SingleLiveEvent<Boolean> f63009v = new SingleLiveEvent<>();

    /* renamed from: w  reason: collision with root package name */
    private final f0<Boolean> f63010w = new f0<>();

    /* renamed from: x  reason: collision with root package name */
    private final SingleLiveEvent2<Boolean> f63011x = new SingleLiveEvent2<>();

    /* renamed from: y  reason: collision with root package name */
    private boolean f63012y = false;

    public e0(@NotNull @NonNull Application application, m0 m0Var, com.tplink.libtpnetwork.mesh.context.c cVar) {
        super(application, m0Var, cVar);
    }

    private Map<String, List<TmpGenericDevice>> A(List<TmpGenericDevice> list) {
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (TmpGenericDevice next : list) {
            ProviderExtraBean ispExtra = next instanceof MeshTmpDevice ? ((MeshTmpDevice) next).getIspExtra() : null;
            if (ispExtra == null || ispExtra.getProvider() == null || !f0(ispExtra.getProvider())) {
                arrayList2.add(next);
            } else {
                arrayList.add(next);
            }
        }
        hashMap.put("ispTag", arrayList);
        hashMap.put("noIspTag", arrayList2);
        return hashMap;
    }

    /* access modifiers changed from: private */
    public void A0(UpdateProgressBean updateProgressBean) throws TMPException {
        f0 f0Var;
        int i10;
        this.f63005r.n(updateProgressBean);
        String status = updateProgressBean.getStatus();
        status.hashCode();
        char c10 = 65535;
        switch (status.hashCode()) {
            case -1211129254:
                if (status.equals(UpdateProgressBean.UpdateStatus.DOWNLOADING)) {
                    c10 = 0;
                    break;
                }
                break;
            case -1011416060:
                if (status.equals(UpdateProgressBean.UpdateStatus.PREPARING)) {
                    c10 = 1;
                    break;
                }
                break;
            case 3135262:
                if (status.equals("fail")) {
                    c10 = 2;
                    break;
                }
                break;
            case 3227604:
                if (status.equals("idle")) {
                    c10 = 3;
                    break;
                }
                break;
            case 1182441433:
                if (status.equals(UpdateProgressBean.UpdateStatus.UPGRADING)) {
                    c10 = 4;
                    break;
                }
                break;
            case 2039141159:
                if (status.equals(UpdateProgressBean.UpdateStatus.DOWNLOADED)) {
                    c10 = 5;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
            case 1:
                this.f63001n.n(6);
                throw new TMPException();
            case 2:
                this.f63001n.n(6);
                return;
            case 3:
                this.f63000m.n(u(O()));
                f0Var = this.f63001n;
                i10 = 4;
                break;
            case 4:
                f0Var = this.f63001n;
                i10 = 7;
                break;
            case 5:
                this.f63000m.n(u(P()));
                Integer f10 = this.f63001n.f();
                if (f10 != null && f10.intValue() == 6) {
                    f0Var = this.f63009v;
                    i10 = Boolean.TRUE;
                    break;
                } else {
                    f0Var = this.f63001n;
                    i10 = 5;
                    break;
                }
                break;
            default:
                return;
        }
        f0Var.n(i10);
    }

    private String B(String str, List<LatestFirmwareBean> list) {
        for (LatestFirmwareBean next : list) {
            if (next.getDeviceIdList() != null && next.getDeviceIdList().contains(str)) {
                return next.getOemId() + next.getHwId();
            }
        }
        return null;
    }

    private void B0() {
        this.f62994g.U(true, false);
    }

    private List<LatestFirmwareBean> E(List<LatestFirmwareBean> list) {
        this.f62998k.clear();
        if (list != null && !list.isEmpty()) {
            Iterator<LatestFirmwareBean> it2 = list.iterator();
            while (it2.hasNext()) {
                LatestFirmwareBean next = it2.next();
                List<String> deviceIdList = next.getDeviceIdList();
                if (deviceIdList != null && !deviceIdList.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    Iterator<String> it3 = deviceIdList.iterator();
                    while (it3.hasNext()) {
                        String next2 = it3.next();
                        if (!this.f62997j.contains(next2)) {
                            arrayList.add(next2);
                            it3.remove();
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        LatestFirmwareBean latestFirmwareBean = (LatestFirmwareBean) com.tplink.libtputility.serialize.a.a(next);
                        latestFirmwareBean.setDeviceIdList(arrayList);
                        this.f62998k.add(latestFirmwareBean);
                    }
                    if (!deviceIdList.isEmpty()) {
                    }
                }
                it2.remove();
            }
        }
        return list;
    }

    private void H0(Boolean bool) {
        if (!this.f63012y) {
            boolean g02 = g0();
            p.t().d0(g02, (!g02 || this.f62993f.t().f() == null || this.f62993f.t().f().c() == null || ((AutoUpdateBean) this.f62993f.t().f().c()).getEnableAutoUpdate() == null) ? false : ((AutoUpdateBean) this.f62993f.t().f().c()).getEnableAutoUpdate().booleanValue(), bool);
            this.f63012y = true;
        }
    }

    private void I0() {
        ArrayList arrayList = new ArrayList();
        for (GenericDevice next : this.f60585c.i()) {
            ProviderExtraBean o10 = b.o(next);
            if (next != null && !this.f60585c.B().equals(next.getDeviceId()) && o10 != null && "delta".equals(o10.getProvider())) {
                arrayList.add(new FirmwareDownloadAnalysisBean.DeviceAnalysisBean(next.getDeviceModel(), next.getFirmwareVersion()));
            }
        }
        if (this.f60585c.L2() || !arrayList.isEmpty()) {
            sk.c.k().v(a.b.U0, a.C0470a.U4, new FirmwareDownloadAnalysisBean(this.f60585c.r(), this.f60585c.l(), arrayList).toString());
        }
    }

    private List<LatestFirmwareBean> N() {
        return this.f62993f.z();
    }

    private List<LatestFirmwareBean> O() {
        return this.f62993f.A();
    }

    private List<LatestFirmwareBean> P() {
        return this.f62993f.B();
    }

    /* access modifiers changed from: private */
    public void X(List<LatestFirmwareBean> list) {
        this.f62996i.clear();
        for (LatestFirmwareBean next : list) {
            if (next.isNeedToUpgrade() && next.getDeviceIdList() != null && !next.getDeviceIdList().isEmpty()) {
                this.f62996i.addAll(next.getDeviceIdList());
            }
        }
        List<LatestFirmwareBean> P = P();
        boolean z10 = true;
        boolean z11 = P != null && !P.isEmpty();
        List<LatestFirmwareBean> O = O();
        if (O == null || O.isEmpty()) {
            z10 = false;
        }
        if (z11) {
            w().doFinally(new j(this, P, z10)).subscribe();
        } else {
            this.f63000m.n(u(N()));
            this.f63001n.n(3);
        }
        H0(Boolean.valueOf(z11));
    }

    private List<GenericDevice> Y(LatestFirmwareBean latestFirmwareBean, GenericDevice genericDevice) {
        ArrayList arrayList = new ArrayList();
        if (!(latestFirmwareBean == null || genericDevice == null || latestFirmwareBean.getDeviceIdList() == null)) {
            for (String equals : latestFirmwareBean.getDeviceIdList()) {
                if (Objects.equals(equals, genericDevice.getDeviceId())) {
                    arrayList.add(genericDevice);
                }
            }
        }
        return arrayList;
    }

    private boolean Z() {
        List<gh.a> f10 = this.f63000m.f();
        if (f10 == null) {
            return true;
        }
        for (gh.a s10 : f10) {
            if (!s10.s()) {
                return false;
            }
        }
        return true;
    }

    private boolean a0() {
        List<gh.a> f10 = this.f63000m.f();
        if (f10 == null) {
            return false;
        }
        for (gh.a r10 : f10) {
            if (r10.r()) {
                return true;
            }
        }
        return false;
    }

    private boolean c0() {
        if (this.f62997j.isEmpty() || this.f62996i.isEmpty()) {
            return true;
        }
        for (String contains : this.f62996i) {
            if (!this.f62997j.contains(contains)) {
                return true;
            }
        }
        return false;
    }

    private boolean f0(String str) {
        return "delta".equals(str) || "ziggo".equals(str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k0(Throwable th2) throws Exception {
        this.f63000m.n(Collections.emptyList());
        this.f63001n.n(2);
        H0((Boolean) null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l0(Throwable th2) throws Exception {
        UpdateProgressBean updateProgressBean = new UpdateProgressBean();
        updateProgressBean.setStatus("fail");
        A0(updateProgressBean);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ AutoUpdateBean m0(k kVar) {
        if (kVar == null) {
            return null;
        }
        return (AutoUpdateBean) kVar.c();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o0(UpdateSyncBean updateSyncBean) throws Exception {
        if (!UpdateSyncBean.SyncStatus.SYNC.equals(updateSyncBean.getStatus())) {
            this.f62997j.clear();
            List<String> failedDeviceIdList = updateSyncBean.getFailedDeviceIdList();
            if (failedDeviceIdList != null && !failedDeviceIdList.isEmpty()) {
                this.f62997j.addAll(failedDeviceIdList);
            }
            throw new TMPException();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p0(Throwable th2) throws Exception {
        if (c0()) {
            this.f62999l = true;
            return;
        }
        this.f62999l = false;
        this.f63007t.e();
        W(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q0(Throwable th2) throws Exception {
        this.f63000m.n(u(O()));
        this.f63001n.n(4);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ io.reactivex.e0 r0(Throwable th2) throws Exception {
        return (!(th2 instanceof TMPException) || ((TMPException) th2).getErrCode() != 0) ? z.error(th2) : z.timer(2000, TimeUnit.MILLISECONDS);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t0() throws Exception {
        this.f60585c.F(Boolean.FALSE);
        if (e0()) {
            B0();
        }
    }

    private List<gh.a> u(List<LatestFirmwareBean> list) {
        String str;
        if (list == null || list.isEmpty()) {
            return new ArrayList();
        }
        ArrayList<GenericDevice> arrayList = new ArrayList<>();
        for (GenericDevice next : this.f60585c.i()) {
            for (LatestFirmwareBean Y : list) {
                arrayList.addAll(Y(Y, next));
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.addAll(this.f60585c.i());
        }
        HashMap hashMap = new HashMap();
        for (GenericDevice genericDevice : arrayList) {
            if (genericDevice.getTmpDevice() != null) {
                if (genericDevice.getOemId() == null && genericDevice.getHwId() == null) {
                    str = B(genericDevice.getDeviceId(), list);
                } else {
                    str = genericDevice.getOemId() + genericDevice.getHwId();
                }
                List list2 = (List) hashMap.get(str);
                if (list2 == null) {
                    list2 = new ArrayList();
                    hashMap.put(str, list2);
                }
                list2.add(genericDevice.getTmpDevice());
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (LatestFirmwareBean next2 : list) {
            List list3 = (List) hashMap.get(next2.getOemId() + next2.getHwId());
            if (list3 != null) {
                Map<String, List<TmpGenericDevice>> A = A(list3);
                List list4 = A.get("ispTag");
                if (list4 != null && !list4.isEmpty()) {
                    arrayList2.add(new gh.a(next2, list4));
                }
                List list5 = A.get("noIspTag");
                if (list5 != null && !list5.isEmpty()) {
                    arrayList2.add(new gh.a(next2, list5));
                }
            }
        }
        Collections.sort(arrayList2);
        return arrayList2;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u0() throws Exception {
        f0<Integer> f0Var;
        f0<Integer> f0Var2;
        int i10 = 3;
        if (this.f62997j.isEmpty()) {
            this.f63000m.n(u(N()));
            if (this.f60585c.L2()) {
                f0Var2 = this.f63001n;
                i10 = 9;
            } else {
                f0Var2 = this.f63001n;
            }
            f0Var2.n(i10);
            I0();
        } else {
            List<LatestFirmwareBean> E = E(P());
            if (E == null || E.isEmpty()) {
                this.f63000m.n(u(N()));
                f0Var = this.f63001n;
            } else {
                this.f63000m.n(u(E));
                f0Var = this.f63001n;
                i10 = 8;
            }
            f0Var.n(i10);
        }
        this.f63003p.n(Boolean.TRUE);
    }

    private void v() {
        this.f63006s.e();
        this.f63007t.e();
        this.f62997j.clear();
        this.f62996i.clear();
        this.f62999l = false;
        this.f62993f.q().subscribe(new u(this), new w(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v0(Throwable th2) throws Exception {
        this.f63003p.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w0(List list, boolean z10) throws Exception {
        f0<Integer> f0Var;
        int i10;
        if (y()) {
            this.f63000m.n(u(list));
            f0Var = this.f63001n;
            i10 = 4;
        } else if (z10) {
            S();
            return;
        } else {
            this.f63000m.n(u(list));
            f0Var = this.f63001n;
            i10 = 5;
        }
        f0Var.n(Integer.valueOf(i10));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x0(int i10, int i11, int i12, Long l10) throws Exception {
        long longValue = ((long) i10) - l10.longValue();
        if (longValue <= ((long) (i11 + i12))) {
            this.f63006s.e();
        }
        if (this.f62999l) {
            longValue -= (long) ((i10 - i11) - i12);
        }
        if (longValue >= 0) {
            W((int) longValue);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y0(Throwable th2) throws Exception {
        this.f63004q.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z0() throws Exception {
        if (h0()) {
            S();
        }
    }

    public LiveData<AutoUpdateBean> C() {
        return r0.b(this.f62993f.t(), new v());
    }

    public void C0(boolean z10) {
        this.f63010w.n(Boolean.valueOf(z10));
    }

    public LiveData<Boolean> D() {
        return this.f63009v;
    }

    public void D0() {
        this.f63001n.n(5);
    }

    public void E0(boolean z10) {
        this.f63008u.n(Boolean.valueOf(z10));
    }

    public LiveData<Integer> F() {
        return this.f63001n;
    }

    public void F0(int i10, int i11, int i12) {
        this.f63007t.e();
        this.f63007t.b(z.intervalRange(0, ((long) i10) + 1, 100, 1000, TimeUnit.MILLISECONDS).subscribe(new b0(this, i10, i11, i12)));
    }

    public LiveData<Integer> G() {
        return this.f63002o;
    }

    public void G0() {
        z<UpdateTimeBean> f02 = this.f62993f.f0();
        f0<UpdateTimeBean> f0Var = this.f63004q;
        Objects.requireNonNull(f0Var);
        f02.subscribe(new c0(f0Var), new d0(this), new k(this));
    }

    public LiveData<Boolean> H() {
        return this.f63003p;
    }

    public void I() {
        this.f63006s.e();
        this.f63007t.e();
        this.f62997j.clear();
        this.f62996i.clear();
        this.f62999l = false;
        X(this.f62993f.v());
    }

    public void J() {
        v();
        if (this.f60585c.v8()) {
            this.f62993f.s().subscribe();
        }
    }

    public void K() {
        this.f63006s.b(this.f62993f.u().repeatWhen(new x()).subscribe(new y(this), new z(this)));
    }

    public int L() {
        return Z() ? a0() ? R.string.firmware_installing_with_ap_title : R.string.firmware_installing_without_ap_title : a0() ? R.string.firmware_installing_with_ap_easymesh_title : R.string.firmware_installing_with_easymesh_title;
    }

    public LiveData<List<gh.a>> M() {
        return this.f63000m;
    }

    public LiveData<Boolean> Q() {
        return this.f63008u;
    }

    public List<gh.a> R() {
        return u(this.f62998k);
    }

    public void S() {
        this.f63006s.b(this.f62993f.D().doOnError(new r(this)).doOnNext(new s(this)).retryWhen(new t()).subscribe());
    }

    public LiveData<UpdateProgressBean> T() {
        return this.f63005r;
    }

    public LiveData<UpdateTimeBean> U() {
        return this.f63004q;
    }

    public LiveData<Boolean> V() {
        return this.f63010w;
    }

    public void W(int i10) {
        this.f63002o.n(Integer.valueOf(i10));
        if (i10 <= 0) {
            z(this.f60585c.C()).o(this.f62992e.X0()).retry(1).ignoreElements().L(new o(this)).L0(new p(this), new q(this));
        }
    }

    public boolean b0() {
        return this.f60585c.K3();
    }

    public boolean d0() {
        return OnboardingDeviceModel.M5 == OnboardingDeviceModel.fromModel(this.f60585c.r());
    }

    public boolean e0() {
        return this.f63011x.f() != null && this.f63011x.f().booleanValue() && this.f60585c.D7() && !this.f60585c.G3();
    }

    public boolean g0() {
        return this.f60585c.v8();
    }

    public boolean h0() {
        return !this.f60585c.z8(2);
    }

    public boolean i0() {
        return this.f60585c.z8(4);
    }

    public boolean j0() {
        return this.f60585c.U8();
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        this.f63006s.e();
        this.f63007t.e();
    }

    public z<Boolean> w() {
        z<Boolean> x10 = this.f62994g.x(this.f60585c.B());
        SingleLiveEvent2<Boolean> singleLiveEvent2 = this.f63011x;
        Objects.requireNonNull(singleLiveEvent2);
        return x10.doOnNext(new a0(singleLiveEvent2));
    }

    public void x() {
        this.f62993f.r().L0(new l(this), new m(this));
    }

    public boolean y() {
        if (this.f60585c.w8()) {
            return false;
        }
        for (GenericDevice next : this.f60585c.i()) {
            TmpGenericDevice tmpDevice = next.getTmpDevice();
            if (tmpDevice != null && b.z0(next)) {
                if (this.f62996i.contains(tmpDevice.getDeviceId())) {
                    return true;
                }
                if (!this.f62996i.isEmpty()) {
                    continue;
                } else {
                    for (LatestFirmwareBean next2 : P()) {
                        if (xd.b.a(next2.getHwId(), tmpDevice.getDeviceHwId()) && xd.b.a(next2.getOemId(), tmpDevice.getDeviceOemId())) {
                            return true;
                        }
                    }
                    continue;
                }
            }
        }
        return false;
    }

    public io.reactivex.a z(String str) {
        com.tplink.apps.network.manager.context.a R2 = this.f62995h.R2(str);
        return R2 != null ? this.f62995h.P2(R2) : this.f62995h.M3(getApplication(), this.f60585c.C(), (String) null).ignoreElements();
    }
}
