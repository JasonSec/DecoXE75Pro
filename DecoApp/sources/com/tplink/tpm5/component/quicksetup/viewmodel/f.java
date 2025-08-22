package com.tplink.tpm5.component.quicksetup.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import com.tplink.apps.data.iot.onboarding.model.DeviceIotTssBean;
import com.tplink.apps.data.tss.model.TssDeviceBean;
import com.tplink.apps.extensions.livedata.SingleLiveEvent;
import com.tplink.libtpnetwork.exception.AppException;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.global.MeshNetworkManager;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent2;
import com.tplink.tpble.l;
import com.tplink.tpm5.component.account.login.bean.RegionCode;
import com.tplink.tpm5.component.core.a;
import com.tplink.tpm5.component.more.wireless.repository.MeshWirelessRepository;
import com.tplink.tpm5.component.onboarding.net.wifi.j;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingAttachmentBean;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.component.quicksetup.repository.QuickSetupManager;
import com.tplink.tpm5.component.smart.tss.repository.TssAccountRepository;
import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import mb.d;

public class f extends a {

    /* renamed from: l  reason: collision with root package name */
    public static final String f78866l = "ERROR_CODE_BLE_SCAN_FINISH";

    /* renamed from: m  reason: collision with root package name */
    public static final String f78867m = "ERROR_CODE_WIFI_SCAN_EMPTY";

    /* renamed from: n  reason: collision with root package name */
    public static final String f78868n = "ERROR_CODE_WIFI_SCAN_FINISH";

    /* renamed from: o  reason: collision with root package name */
    public static final String f78869o = "ERROR_CODE_WIFI_SCAN_TIMEOUT";

    /* renamed from: p  reason: collision with root package name */
    private static final int f78870p = 0;

    /* renamed from: q  reason: collision with root package name */
    private static final int f78871q = -1;

    /* renamed from: r  reason: collision with root package name */
    private static final int f78872r = 3;

    /* renamed from: s  reason: collision with root package name */
    private static final int f78873s = 7;

    /* renamed from: c  reason: collision with root package name */
    private l f78874c;

    /* renamed from: d  reason: collision with root package name */
    private List<String> f78875d;

    /* renamed from: e  reason: collision with root package name */
    private b f78876e = null;

    /* renamed from: f  reason: collision with root package name */
    private b f78877f = null;

    /* renamed from: g  reason: collision with root package name */
    private final QuickSetupManager f78878g;

    /* renamed from: h  reason: collision with root package name */
    private final MeshNetworkManager f78879h;

    /* renamed from: i  reason: collision with root package name */
    private final SingleLiveEvent2<String> f78880i = new SingleLiveEvent2<>();

    /* renamed from: j  reason: collision with root package name */
    private final SingleLiveEvent<Integer> f78881j = new SingleLiveEvent<>();

    /* renamed from: k  reason: collision with root package name */
    private final SingleLiveEvent<Boolean> f78882k = new SingleLiveEvent<>();

    public f(@NonNull Application application, m0 m0Var, d dVar) {
        super(application, m0Var, dVar);
        this.f78879h = (MeshNetworkManager) com.tplink.cloud.repository.f.c(dVar).a(MeshNetworkManager.class);
        QuickSetupManager quickSetupManager = (QuickSetupManager) com.tplink.cloud.repository.f.c(dVar).a(QuickSetupManager.class);
        this.f78878g = quickSetupManager;
        quickSetupManager.Q2(getApplication());
    }

    private void C() {
        F();
        this.f78877f = this.f78878g.t3().flatMap(new a(this)).doFinally(new b(this)).subscribeOn(io.reactivex.schedulers.b.d()).subscribe(new c(), new d(this));
    }

    /* access modifiers changed from: private */
    public void D() {
        b bVar = this.f78876e;
        if (bVar != null && !bVar.isDisposed()) {
            this.f78876e.dispose();
            this.f78876e = null;
        }
    }

    private void F() {
        b bVar = this.f78877f;
        if (bVar != null && !bVar.isDisposed()) {
            this.f78877f.dispose();
            this.f78877f = null;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean s(l lVar) throws Exception {
        if (lVar == null) {
            return Boolean.FALSE;
        }
        F();
        this.f78874c = lVar;
        this.f78880i.n(f78866l);
        throw new AppException(0, f78866l);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 t(rj.b bVar) throws Exception {
        String t10 = com.tplink.libtpwifi.l.s().t();
        if (this.f78878g.T2(t10)) {
            td.a.e(j.f75279a, "MeshScanWifiViewModel already connect to deco default ssid");
            this.f78875d = Collections.singletonList(t10);
            return z.error((Throwable) new AppException(-1, f78868n));
        }
        List<String> O2 = this.f78878g.O2(bVar.c());
        this.f78875d = O2;
        if (!O2.isEmpty()) {
            String str = j.f75279a;
            td.a.e(str, "scan result: " + Arrays.toString(this.f78875d.toArray()));
            return z.error((Throwable) new AppException(-1, f78868n));
        } else if (bVar.b() == 7) {
            return z.error((Throwable) new AppException(-1, f78869o));
        } else {
            if (bVar.b() == 3) {
                this.f78880i.n(f78867m);
            }
            return z.just(Integer.valueOf(bVar.b()));
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void u(Integer num) throws Exception {
        String str = j.f75279a;
        td.a.e(str, "MeshScanWifiViewModel scan count = " + num);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v(Throwable th2) throws Exception {
        if (th2 instanceof AppException) {
            this.f78880i.n(((AppException) th2).getMsg());
        } else {
            this.f78880i.n(f78869o);
        }
    }

    public void A() {
        D();
        this.f78876e = this.f78878g.o3().map(new e(this)).subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
    }

    public void B() {
        A();
        C();
    }

    public void E() {
        D();
        F();
    }

    public List<DeviceIotTssBean> G(@NonNull List<TssDeviceBean> list) {
        ArrayList arrayList = new ArrayList();
        ((TssAccountRepository) com.tplink.cloud.repository.f.a(this.f60392b, TssAccountRepository.class)).D2(arrayList, list);
        return arrayList;
    }

    public void g() {
        this.f78880i.n(this.f78878g.H2((String) null));
    }

    public l h() {
        return this.f78874c;
    }

    public LiveData<Boolean> i() {
        return this.f78882k;
    }

    public LiveData<String> j() {
        return this.f78880i;
    }

    public LiveData<Integer> k() {
        return this.f78881j;
    }

    public MeshOnboardingAttachmentBean l(int i10, List<TssDeviceBean> list) {
        MeshOnboardingAttachmentBean meshOnboardingAttachmentBean = new MeshOnboardingAttachmentBean(OnboardingDeviceModel.M5);
        if (i10 != 2) {
            if (i10 == 3) {
                meshOnboardingAttachmentBean.setReOnBoarding(true);
            } else if (i10 == 4) {
                meshOnboardingAttachmentBean = ((MeshWirelessRepository) t.a(this.f78879h.T2(), MeshWirelessRepository.class)).h0();
            } else if (i10 == 5) {
                meshOnboardingAttachmentBean.setTssDeviceList(list);
                meshOnboardingAttachmentBean.setTssSyncGatewayConfigSetup(true);
                return meshOnboardingAttachmentBean;
            } else if (i10 != 6) {
                return null;
            } else {
                meshOnboardingAttachmentBean.setTssDeviceList(list);
                if ("Deco".equals(list.get(0).getBrandType())) {
                    meshOnboardingAttachmentBean.setEasyMeshAgentSetup(true);
                    return meshOnboardingAttachmentBean;
                }
                meshOnboardingAttachmentBean.setReOnBoarding(true);
                meshOnboardingAttachmentBean.setEasyMeshSetup(true);
                return meshOnboardingAttachmentBean;
            }
        }
        meshOnboardingAttachmentBean.setTssDeviceList(list);
        return meshOnboardingAttachmentBean;
    }

    public List<String> m() {
        List<String> singletonList = Collections.singletonList(com.tplink.libtpwifi.l.s().t().replace("\"", ""));
        this.f78875d = singletonList;
        return singletonList;
    }

    public List<String> n() {
        return this.f78875d;
    }

    public boolean o() {
        String K2 = this.f78878g.K2();
        if (!this.f78878g.T2(K2)) {
            return false;
        }
        this.f78875d = Collections.singletonList(K2);
        return true;
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        E();
        this.f78878g.clear();
    }

    public boolean p() {
        return this.f78879h.m3().booleanValue();
    }

    public boolean q() {
        return this.f78879h.o3().booleanValue();
    }

    public boolean r() {
        return Objects.equals(RegionCode.VN.getRegionCode(), this.f60392b.d().getCountryCode());
    }

    public void setCameraPermissionApply() {
        this.f78879h.S3();
    }

    public void w(boolean z10) {
        this.f78882k.n(Boolean.valueOf(z10));
    }

    public void x() {
        this.f78879h.T3();
    }

    public void y() {
        this.f78879h.V3();
    }

    public void z(int i10) {
        this.f78881j.n(Integer.valueOf(i10));
    }
}
