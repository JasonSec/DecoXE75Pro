package oj;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.tpm5.component.network.scan.repository.bo.AviraScanClientBean;
import com.tplink.tpm5.component.network.scan.repository.bo.AviraScanParams;
import com.tplink.tpm5.component.network.scan.repository.bo.AviraScanResult;
import com.tplink.tpm5.component.network.scan.repository.bo.AviraScanType;
import com.tplink.tpm5.component.network.scan.repository.bo.ClientSecurityBean;
import com.tplink.tpm5.component.network.scan.repository.bo.NetworkQualityBean;
import com.tplink.tpm5.component.network.scan.repository.bo.NetworkQualityDetailBean;
import com.tplink.tpm5.component.network.scan.repository.bo.NetworkSecurityBean;
import com.tplink.tpm5.component.network.scan.repository.bo.NetworkSecurityDetailBean;
import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;
import pd.a;

public class s extends d {

    /* renamed from: e  reason: collision with root package name */
    private static final String f87250e = "meshScanRepository";

    /* renamed from: f  reason: collision with root package name */
    private static final String f87251f = "ScanResult";

    /* renamed from: a  reason: collision with root package name */
    private final f0<AviraScanResult> f87252a = new f0<>();

    /* renamed from: b  reason: collision with root package name */
    private final AviraScanResult f87253b = new AviraScanResult();

    /* renamed from: c  reason: collision with root package name */
    private boolean f87254c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f87255d;

    public s(c cVar) {
        super(cVar);
        D();
    }

    private z<AviraScanResult> B() {
        return (!((c) getNetworkContext()).k1() || !((c) getNetworkContext()).D7()) ? z.just(new AviraScanResult()) : X().flatMap(new r(this));
    }

    private z<AviraScanResult> C() {
        return ((c) getNetworkContext()).v1() ? Y().flatMap(new f(this)) : z.just(new AviraScanResult());
    }

    private void D() {
        z.zip(C(), B(), new n()).flatMap(new o()).doOnNext(new p(this)).subscribe();
    }

    private boolean F() {
        return ((c) getNetworkContext()).k1() && ((c) this.networkContext).D7() && this.f87255d;
    }

    private boolean G() {
        return ((c) getNetworkContext()).v1() && this.f87254c;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H(String str, AviraScanResult aviraScanResult) throws Exception {
        StringBuilder sb2;
        str.hashCode();
        if (!str.equals("network_security")) {
            if (str.equals("client_security")) {
                this.mNetworkDataStoreDAO.E0(System.currentTimeMillis());
                this.f87255d = false;
                sb2 = new StringBuilder();
            }
            k0(aviraScanResult);
        }
        this.mNetworkDataStoreDAO.k1(System.currentTimeMillis());
        this.f87254c = false;
        sb2 = new StringBuilder();
        sb2.append(f87251f);
        sb2.append(str);
        saveToDatabase(sb2.toString(), aviraScanResult);
        k0(aviraScanResult);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 I(Boolean bool) throws Exception {
        return !bool.booleanValue() ? loadFromDatabase("ScanResultclient_security", AviraScanResult.class).N1() : z.just(new AviraScanResult());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 J(Boolean bool) throws Exception {
        return !bool.booleanValue() ? loadFromDatabase("ScanResultnetwork_security", AviraScanResult.class).N1() : z.just(new AviraScanResult());
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ e0 L(AviraScanResult aviraScanResult) throws Exception {
        return (aviraScanResult.getNetworkSecurityInfo() == null && aviraScanResult.getClientSecurityInfo() == null) ? z.empty() : z.just(aviraScanResult);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 M(Long l10) throws Exception {
        Calendar instance = Calendar.getInstance();
        instance.setTimeInMillis(l10.longValue());
        boolean z10 = !a.y(instance);
        this.f87255d = z10;
        return z.just(Boolean.valueOf(z10));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 N(Long l10) throws Exception {
        Calendar instance = Calendar.getInstance();
        instance.setTimeInMillis(l10.longValue());
        boolean z10 = !a.y(instance);
        this.f87254c = z10;
        return z.just(Boolean.valueOf(z10));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 O(String str, Long l10) throws Exception {
        return A(str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P(Throwable th2) throws Exception {
        j0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean Q(String str) throws Exception {
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case -1808932303:
                if (str.equals("network_security")) {
                    c10 = 0;
                    break;
                }
                break;
            case -809318092:
                if (str.equals("client_security")) {
                    c10 = 1;
                    break;
                }
                break;
            case 1670624238:
                if (str.equals(AviraScanType.NETWORK_QUALITY)) {
                    c10 = 2;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                return this.f87253b.getNetworkSecurityInfo() != null && this.f87253b.getNetworkSecurityInfo().isScanned();
            case 1:
                return this.f87253b.getClientSecurityInfo() != null && this.f87253b.getClientSecurityInfo().isScanned();
            case 2:
                return this.f87253b.getNetworkQualityInfo() != null && this.f87253b.getNetworkQualityInfo().isScanned();
            default:
                return true;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R(Throwable th2) throws Exception {
        j0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S(b bVar) throws Exception {
        k0(y("idle", "scanning", "waiting"));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T(b bVar) throws Exception {
        k0(y("idle", "scanning", "waiting"));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U(b bVar) throws Exception {
        k0(y("idle", "idle", "scanning"));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V(b bVar) throws Exception {
        k0(y("scanning", "waiting", "waiting"));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W(b bVar) throws Exception {
        j0();
    }

    private z<Boolean> X() {
        return this.mNetworkDataStoreDAO.q().flatMap(new d(this)).subscribeOn(io.reactivex.schedulers.b.d());
    }

    private z<Boolean> Y() {
        return this.mNetworkDataStoreDAO.Q().flatMap(new c(this)).subscribeOn(io.reactivex.schedulers.b.d());
    }

    private io.reactivex.a b0(AviraScanParams aviraScanParams) {
        return postRequestForSet(r.f56372n3, aviraScanParams, Boolean.class).R(new g(this)).S(new h(this)).t0();
    }

    private io.reactivex.a i0(String str) {
        return postRequestForSet(r.f56383o3, x(str), Boolean.class).t0();
    }

    /* access modifiers changed from: private */
    public void j0() {
        NetworkSecurityBean networkSecurityInfo = this.f87253b.getNetworkSecurityInfo();
        if (networkSecurityInfo == null) {
            this.f87253b.mergeNetworkSecurity(new NetworkSecurityBean("abort"));
        } else {
            String scanState = networkSecurityInfo.getScanState();
            if (scanState == null || scanState.equals("waiting") || scanState.equals("scanning")) {
                networkSecurityInfo.setScanState("abort");
            }
            List<NetworkSecurityDetailBean> networkSecurityDetails = networkSecurityInfo.getNetworkSecurityDetails();
            if (networkSecurityDetails != null) {
                for (NetworkSecurityDetailBean next : networkSecurityDetails) {
                    String securityState = next.getSecurityState();
                    if (securityState == null || securityState.equals("waiting") || securityState.equals("checking")) {
                        next.setSecurityState("abort");
                    }
                }
            }
        }
        ClientSecurityBean clientSecurityInfo = this.f87253b.getClientSecurityInfo();
        if (clientSecurityInfo == null) {
            this.f87253b.mergeClientSecurity(new ClientSecurityBean("abort"));
        } else {
            String scanState2 = clientSecurityInfo.getScanState();
            if (scanState2 == null || scanState2.equals("waiting") || scanState2.equals("scanning")) {
                clientSecurityInfo.setScanState("abort");
            }
        }
        NetworkQualityBean networkQualityInfo = this.f87253b.getNetworkQualityInfo();
        if (networkQualityInfo == null) {
            this.f87253b.mergeNetworkQuality(new NetworkQualityBean("abort"));
        } else {
            String scanState3 = networkQualityInfo.getScanState();
            if (scanState3 == null || scanState3.equals("waiting") || scanState3.equals("scanning")) {
                networkQualityInfo.setScanState("abort");
            }
            List<NetworkQualityDetailBean> networkQualityDetails = networkQualityInfo.getNetworkQualityDetails();
            if (networkQualityDetails != null) {
                for (NetworkQualityDetailBean next2 : networkQualityDetails) {
                    String qualityState = next2.getQualityState();
                    if (qualityState == null || qualityState.equals("waiting") || qualityState.equals("checking")) {
                        next2.setQualityState("abort");
                    }
                }
            }
        }
        this.f87252a.n(this.f87253b);
    }

    /* access modifiers changed from: private */
    public void k0(AviraScanResult aviraScanResult) {
        this.f87253b.merge(aviraScanResult);
        this.f87252a.n(this.f87253b);
    }

    private AviraScanParams w(List<String> list) {
        ArrayList arrayList = new ArrayList();
        for (String mac : list) {
            AviraScanClientBean aviraScanClientBean = new AviraScanClientBean();
            aviraScanClientBean.setMac(mac);
            arrayList.add(aviraScanClientBean);
        }
        return new AviraScanParams(new ArrayList(Collections.singletonList("client_security")), arrayList);
    }

    private AviraScanParams x(String... strArr) {
        return new AviraScanParams(Arrays.asList(strArr));
    }

    private AviraScanResult y(String str, String str2, String str3) {
        AviraScanResult aviraScanResult = new AviraScanResult();
        NetworkSecurityBean networkSecurityBean = new NetworkSecurityBean(str);
        NetworkSecurityBean networkSecurityInfo = this.f87253b.getNetworkSecurityInfo();
        if (networkSecurityInfo != null) {
            boolean equals = "scanning".equals(str);
            if (networkSecurityInfo.getNetworkSecurityDetails() != null) {
                for (NetworkSecurityDetailBean next : networkSecurityInfo.getNetworkSecurityDetails()) {
                    if (equals) {
                        next.setSecurityState("checking");
                    }
                }
            }
            if (!equals) {
                if (networkSecurityInfo.getWifiPwdStrengthList() != null) {
                    networkSecurityBean.setWifiPwdStrengthList(new ArrayList(networkSecurityInfo.getWifiPwdStrengthList()));
                }
                if (networkSecurityInfo.getMloWifiPwdStrengthList() != null) {
                    networkSecurityBean.setMloWifiPwdStrengthList(new ArrayList(networkSecurityInfo.getMloWifiPwdStrengthList()));
                }
                if (networkSecurityInfo.getIotWifiPwdStrengthList() != null) {
                    networkSecurityBean.setIotWifiPwdStrengthList(new ArrayList(networkSecurityInfo.getIotWifiPwdStrengthList()));
                }
            }
        }
        aviraScanResult.setNetworkSecurityInfo(networkSecurityBean);
        ClientSecurityBean clientSecurityBean = new ClientSecurityBean(str2);
        if (this.f87253b.getClientSecurityInfo() != null && ("scanning".equals(str2) || "waiting".equals(str2))) {
            clientSecurityBean.setClientList(new ArrayList());
        }
        aviraScanResult.setClientSecurityInfo(clientSecurityBean);
        NetworkQualityBean networkQualityBean = new NetworkQualityBean(str3);
        NetworkQualityBean networkQualityInfo = this.f87253b.getNetworkQualityInfo();
        if (!(networkQualityInfo == null || networkQualityInfo.getNetworkQualityDetails() == null)) {
            for (NetworkQualityDetailBean next2 : networkQualityInfo.getNetworkQualityDetails()) {
                if ("waiting".equals(str3)) {
                    next2.setQualityState("waiting");
                } else if ("scanning".equals(str3)) {
                    next2.setQualityState("checking");
                }
            }
        }
        aviraScanResult.setNetworkQualityInfo(networkQualityBean);
        return aviraScanResult;
    }

    public z<AviraScanResult> A(String str) {
        return postRequestForGet(r.f56394p3, x(str), AviraScanResult.class).V(new l(this, str)).N1();
    }

    public boolean E() {
        return G() || F();
    }

    public z<AviraScanResult> Z(long j10) {
        return this.f87253b.getScanningType() != null ? a0(this.f87253b.getScanningType(), j10) : z.empty();
    }

    public z<AviraScanResult> a0(String str, long j10) {
        return z.timer(j10, TimeUnit.MILLISECONDS).flatMap(new a(this, str)).retry(1).doOnError(new j(this)).repeatUntil(new k(this, str));
    }

    public io.reactivex.a c0() {
        return b0(x("client_security")).R(new q(this));
    }

    public io.reactivex.a d0(List<String> list) {
        return b0(w(list)).R(new e(this));
    }

    public io.reactivex.a e0() {
        return postRequestForSet(r.f56405q3, null, Boolean.class).t0();
    }

    public io.reactivex.a f0() {
        return b0(x(AviraScanType.NETWORK_QUALITY)).R(new m(this));
    }

    public io.reactivex.a g0() {
        return b0(x("network_security")).R(new i(this));
    }

    public String getModuleTag() {
        return f87250e;
    }

    public io.reactivex.a h0() {
        return this.f87253b.getScanningType() == null ? io.reactivex.a.w() : i0(this.f87253b.getScanningType()).R(new b(this));
    }

    public LiveData<AviraScanResult> z() {
        return this.f87252a;
    }
}
