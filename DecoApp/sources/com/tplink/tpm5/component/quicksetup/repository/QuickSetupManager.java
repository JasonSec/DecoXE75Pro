package com.tplink.tpm5.component.quicksetup.repository;

import android.app.Application;
import android.bluetooth.BluetoothDevice;
import android.net.Network;
import android.net.wifi.ScanResult;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.tplink.apps.network.cloud.AppCloudNetworkService;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.apps.network.tdp.TDPNetworkService;
import com.tplink.apps.network.tdp.bean.TDPMeshDevice;
import com.tplink.libtpnetwork.cloud.basic.repository.AbstractStoreCloudRepository;
import com.tplink.libtpnetwork.exception.AppException;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.MeshNetworkManager;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumComponent;
import com.tplink.libtpnetwork.mesh.repository.s1;
import com.tplink.libtpwifi.TPWifiConnectReceiver;
import com.tplink.tpble.l;
import com.tplink.tpm5.component.onboarding.net.bluetooth.f;
import com.tplink.tpm5.component.onboarding.net.wifi.i;
import com.tplink.tpm5.component.onboarding.net.wifi.j;
import com.tplink.tpm5.component.quicksetup.repository.bo.ComponentExtraInfoBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.DeviceTssBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.params.QsModeParams;
import com.tplink.tpm5.component.quicksetup.repository.bo.result.QsNegotiationResult;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import mb.d;
import yf.e;

public class QuickSetupManager extends AbstractStoreCloudRepository {

    /* renamed from: m  reason: collision with root package name */
    private static final String f76475m = "QuickSetupManager";

    /* renamed from: n  reason: collision with root package name */
    private static final long f76476n = 5;

    /* renamed from: o  reason: collision with root package name */
    private static final int f76477o = -1;

    /* renamed from: p  reason: collision with root package name */
    private static final int f76478p = 60;

    /* renamed from: q  reason: collision with root package name */
    private static final int f76479q = 1;

    /* renamed from: e  reason: collision with root package name */
    private i f76480e;

    /* renamed from: f  reason: collision with root package name */
    private f f76481f;

    /* renamed from: g  reason: collision with root package name */
    private TPWifiConnectReceiver f76482g;

    /* renamed from: h  reason: collision with root package name */
    private b f76483h = null;

    /* renamed from: i  reason: collision with root package name */
    private QsNegotiationResult f76484i;

    /* renamed from: j  reason: collision with root package name */
    private c f76485j;

    /* renamed from: k  reason: collision with root package name */
    private String f76486k;

    /* renamed from: l  reason: collision with root package name */
    private TDPMeshDevice f76487l;

    class a implements com.tplink.libtpwifi.c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Application f76488a;

        a(Application application) {
            this.f76488a = application;
        }

        public void a(String str) {
        }

        public void b(String str, String str2) {
            QuickSetupManager.this.F2(this.f76488a, str, (Network) null);
        }

        public void c(String str) {
        }

        public void d(String str, String str2, Network network) {
            QuickSetupManager.this.F2(this.f76488a, str, network);
        }
    }

    public QuickSetupManager(d dVar) {
        super(dVar);
    }

    private String E2(String str) {
        f fVar = this.f76481f;
        return fVar == null ? com.tplink.tpm5.component.onboarding.net.bluetooth.a.f75231d : !fVar.f() ? str == null ? j.f75280b : str : (Build.VERSION.SDK_INT < 31 || !this.f76481f.g()) ? this.f76481f.d() ? str == null ? j.f75280b : str : com.tplink.tpm5.component.onboarding.net.bluetooth.a.f75231d : com.tplink.tpm5.component.onboarding.net.bluetooth.a.f75235h;
    }

    /* access modifiers changed from: private */
    public void F2(Application application, String str, Network network) {
        if (!TextUtils.isEmpty(str)) {
            String replace = str.replace("\"", "");
            if (T2(replace)) {
                m3(application, replace, network);
            }
        }
    }

    private boolean P2(com.tplink.tpm5.component.quicksetup.bean.b bVar) {
        QsNegotiationResult qsNegotiationResult;
        ComponentExtraInfoBean extraInfo;
        if (bVar == null || !bVar.c() || (qsNegotiationResult = this.f76484i) == null || qsNegotiationResult.getComponentVersion(EnumComponent.QUICK_SETUP) <= 0 || (extraInfo = this.f76484i.getExtraInfo()) == null || TextUtils.isEmpty(extraInfo.getDeviceModel())) {
            return false;
        }
        yf.b.m().n(new yf.a(e.P, new DeviceTssBean(extraInfo.getDeviceType(), extraInfo.getDeviceModel(), bVar.a().j().getDeviceMac(), extraInfo.getDeviceColor())), e.f68367a0);
        return true;
    }

    public static boolean X2(l lVar) {
        List<UUID> f10;
        if (!(lVar == null || lVar.f() == null || (f10 = lVar.f()) == null || f10.isEmpty())) {
            for (UUID uuid : f10) {
                if (uuid.toString().equalsIgnoreCase(f.f75243o)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a3(b bVar) throws Exception {
        this.f76487l = null;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ boolean b3(String str, TDPMeshDevice tDPMeshDevice) throws Exception {
        return TextUtils.isEmpty(str) ? tDPMeshDevice.isFactoryDefault() && !TextUtils.isEmpty(tDPMeshDevice.getDeviceId()) : str.equals(tDPMeshDevice.getDeviceId());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 c3(TDPMeshDevice tDPMeshDevice) throws Exception {
        this.f76487l = tDPMeshDevice;
        c cVar = new c(AppCloudNetworkService.k(), new GenericNetwork(new GenericDevice(tDPMeshDevice), (com.tplink.apps.network.manager.model.f) null));
        return ((MeshNetworkManager) com.tplink.apps.network.cloud.c.a(cVar.g(), MeshNetworkManager.class)).I3(cVar).o(z.just(cVar));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ com.tplink.tpm5.component.quicksetup.bean.b d3(String str, c cVar) throws Exception {
        try {
            this.f76486k = str;
            this.f76485j = cVar;
            this.f76484i = ((c) t.a(cVar, c.class)).r((QsModeParams) null).blockingSingle();
            throw new AppException(0, (Object) cVar);
        } catch (Exception unused) {
            return new com.tplink.tpm5.component.quicksetup.bean.b();
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ com.tplink.tpm5.component.quicksetup.bean.b e3(Throwable th2) throws Exception {
        if (th2 instanceof AppException) {
            AppException appException = (AppException) th2;
            if (appException.getErrCode() == 0) {
                return new com.tplink.tpm5.component.quicksetup.bean.b(true, (c) appException.getTag());
            }
        }
        return new com.tplink.tpm5.component.quicksetup.bean.b();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean f3(com.tplink.tpm5.component.quicksetup.bean.b bVar) throws Exception {
        TDPNetworkService.f44820a.N1();
        return Boolean.valueOf(P2(bVar));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean g3(QsNegotiationResult qsNegotiationResult) throws Exception {
        this.f76484i = qsNegotiationResult;
        if (qsNegotiationResult.getComponentVersion(EnumComponent.QUICK_SETUP) <= 0) {
            return Boolean.FALSE;
        }
        ComponentExtraInfoBean extraInfo = this.f76484i.getExtraInfo();
        yf.b.m().n(new yf.a(e.P, new DeviceTssBean(extraInfo.getDeviceType(), extraInfo.getDeviceModel(), this.f76485j.y().replace(":", "-"), extraInfo.getDeviceColor())), e.f68367a0);
        throw new AppException();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 h3(l lVar) throws Exception {
        this.f76486k = null;
        String address = lVar.a().getAddress();
        c cVar = new c(this.mAccountContext, new GenericNetwork(), address, address);
        this.f76485j = cVar;
        return ((s1) t.a(cVar, s1.class)).Q(address, X2(lVar)).o(((c) t.a(this.f76485j, c.class)).r((QsModeParams) null));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ e0 i3(List list) throws Exception {
        String str;
        String str2;
        if (list.isEmpty()) {
            str = f76475m;
            str2 = "StartBleScan: device list empty repeat";
        } else {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                l lVar = (l) it2.next();
                BluetoothDevice a10 = lVar.a();
                if (a10 != null && !TextUtils.isEmpty(a10.getAddress())) {
                    return z.just(lVar);
                }
            }
            str = f76475m;
            str2 = "StartBleScan: no deco device repeat";
        }
        td.a.e(str, str2);
        return z.empty();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ rj.b k3(rj.b bVar) throws Exception {
        if (j.f75280b.equals(bVar.a())) {
            return bVar;
        }
        String str = f76475m;
        td.a.e(str, "StartWifiScan ErrorMessage = " + bVar.a());
        throw new AppException(-1, bVar.a());
    }

    private void m3(Application application, String str, Network network) {
        b bVar = this.f76483h;
        if (bVar == null || bVar.isDisposed()) {
            this.f76483h = I2(application, str, 60, network, (String) null).map(new l(this, str)).filter(new m()).onErrorReturn(new n()).defaultIfEmpty(new com.tplink.tpm5.component.quicksetup.bean.b()).map(new o(this)).subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
        }
    }

    private void u3() {
        b bVar = this.f76483h;
        if (bVar != null && !bVar.isDisposed()) {
            this.f76483h.dispose();
            this.f76483h = null;
        }
    }

    public boolean G2() {
        TDPMeshDevice tDPMeshDevice = this.f76487l;
        return (tDPMeshDevice == null || tDPMeshDevice.getVer() == null || this.f76487l.getVer().intValue() <= 1) ? false : true;
    }

    public String H2(String str) {
        i iVar = this.f76480e;
        return (iVar != null && iVar.i()) ? !this.f76480e.c() ? "ERROR_CODE_LOCATION_OFF" : this.f76480e.b() ? E2(str) : "ERROR_CODE_NO_LOCATION_PERMISSION" : j.f75282d;
    }

    public z<c> I2(Application application, String str, int i10, Network network, String str2) {
        return TDPNetworkService.f44820a.q1(application, str, i10, network).doOnSubscribe(new i(this)).filter(new j(str2)).observeOn(io.reactivex.schedulers.b.d()).flatMap(new k(this));
    }

    public String J2() {
        i iVar = this.f76480e;
        return iVar != null ? iVar.e() : "";
    }

    public String K2() {
        i iVar = this.f76480e;
        return iVar != null ? iVar.k() : "";
    }

    public c L2() {
        return this.f76485j;
    }

    public String M2() {
        return this.f76486k;
    }

    public QsNegotiationResult N2() {
        return this.f76484i;
    }

    @NonNull
    public List<String> O2(@NonNull List<ScanResult> list) {
        ArrayList arrayList = new ArrayList();
        if (list.isEmpty()) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            ScanResult scanResult = list.get(i10);
            if (scanResult != null && T2(scanResult.SSID) && !this.f76480e.g(scanResult.capabilities)) {
                arrayList2.add(scanResult);
            }
        }
        if (arrayList2.isEmpty()) {
            return arrayList;
        }
        HashSet hashSet = new HashSet();
        for (int i11 = 0; i11 < arrayList2.size(); i11++) {
            if (hashSet.add(((ScanResult) arrayList2.get(i11)).SSID)) {
                arrayList.add(((ScanResult) arrayList2.get(i11)).SSID);
            }
        }
        return arrayList;
    }

    public void Q2(Application application) {
        if (this.f76480e == null) {
            this.f76480e = new i(application);
        }
        if (this.f76481f == null) {
            this.f76481f = new f(application);
        }
    }

    public void R2(Application application, boolean z10) {
        if (this.f76482g == null && z10) {
            TPWifiConnectReceiver tPWifiConnectReceiver = new TPWifiConnectReceiver();
            this.f76482g = tPWifiConnectReceiver;
            tPWifiConnectReceiver.b(new a(application));
            ExtensionsKt.T(application, this.f76482g, TPWifiConnectReceiver.a());
        }
    }

    public boolean S2() {
        f fVar = this.f76481f;
        if (fVar == null) {
            return false;
        }
        return fVar.d();
    }

    public boolean T2(String str) {
        return !TextUtils.isEmpty(str) && str.matches(com.tplink.tpm5.b.f21612w);
    }

    public boolean U2(String str) {
        i iVar = this.f76480e;
        if (iVar == null) {
            return false;
        }
        return iVar.d(str);
    }

    public boolean V2() {
        i iVar = this.f76480e;
        if (iVar == null) {
            return false;
        }
        return iVar.c();
    }

    public boolean W2() {
        i iVar = this.f76480e;
        if (iVar == null) {
            return false;
        }
        return iVar.b();
    }

    public boolean Y2(String str) {
        i iVar = this.f76480e;
        if (iVar != null) {
            return iVar.g(str);
        }
        return false;
    }

    public boolean Z2() {
        i iVar = this.f76480e;
        if (iVar == null) {
            return false;
        }
        return iVar.i();
    }

    public void clear() {
        i iVar = this.f76480e;
        if (iVar != null) {
            iVar.a();
        }
        f fVar = this.f76481f;
        if (fVar != null) {
            fVar.a();
        }
        u3();
        TDPNetworkService.f44820a.N1();
        td.a.e(f76475m, "Clear QuickSetupManager");
    }

    public void l3() {
        this.f76486k = null;
        this.f76485j = null;
        this.f76484i = null;
        td.a.e(f76475m, "Reset QuickSetupManager");
    }

    public z<Boolean> n3() {
        b bVar = this.f76483h;
        return (bVar == null || bVar.isDisposed()) ? o3().flatMap(new g(this)).map(new h(this)) : z.just(Boolean.FALSE);
    }

    public z<l> o3() {
        f fVar = this.f76481f;
        return fVar == null ? z.empty() : fVar.h().flatMap(new e()).repeatWhen(new f());
    }

    public z<List<l>> p3() {
        f fVar = this.f76481f;
        return fVar == null ? z.just(Collections.emptyList()) : fVar.h();
    }

    public z<Boolean> q3() {
        f fVar = this.f76481f;
        return fVar == null ? z.just(Boolean.FALSE) : fVar.e();
    }

    public z<Boolean> r3() {
        i iVar = this.f76480e;
        return iVar == null ? z.just(Boolean.FALSE) : iVar.j();
    }

    public z<rj.a> s3(String str, String str2) {
        i iVar = this.f76480e;
        return iVar == null ? z.just(new rj.a("", "", j.f75282d)) : iVar.f(str, str2);
    }

    public z<rj.b> t3() {
        i iVar = this.f76480e;
        return iVar == null ? z.just(new rj.b(0, j.f75282d, (List<ScanResult>) null)) : iVar.h().map(new d());
    }

    public void v3(Application application) {
        TPWifiConnectReceiver tPWifiConnectReceiver = this.f76482g;
        if (tPWifiConnectReceiver != null) {
            application.unregisterReceiver(tPWifiConnectReceiver);
            this.f76482g = null;
        }
        u3();
    }
}
