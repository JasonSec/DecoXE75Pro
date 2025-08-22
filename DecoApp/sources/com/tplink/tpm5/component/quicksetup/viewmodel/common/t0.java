package com.tplink.tpm5.component.quicksetup.viewmodel.common;

import android.app.Application;
import android.bluetooth.BluetoothDevice;
import android.net.Network;
import android.net.wifi.ScanResult;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.feature.parentalcontrols.onthego.viewmodel.g0;
import com.tplink.apps.network.cloud.nbu.model.backup.ConfigBackupBean;
import com.tplink.apps.network.cloud.nbu.repo.subscription.NbuBillingIntegratedRepository;
import com.tplink.apps.network.cloud.nbu.repo.subscription.n;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.apps.network.tdp.TDPNetworkService;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.libtpnetwork.cloud.basic.repository.TCAccountRepository;
import com.tplink.libtpnetwork.cloud.nbu.repository.NbuConfigurationBackupRepository;
import com.tplink.libtpnetwork.exception.AppException;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.global.MeshNetworkManager;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumComponent;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode;
import com.tplink.libtpnetwork.mesh.repository.s1;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent2;
import com.tplink.tmp.exception.TPGeneralNetworkException;
import com.tplink.tmp.transport.ble.BLETransportLayerException;
import com.tplink.tpble.l;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.analysis.bean.NotificationTestAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.OcrAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.OnBoardingAnalysisBean;
import com.tplink.tpm5.component.analysis.bean.OnBoardingErrorAnalysisBean;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.more.configbackup.repository.bo.result.ConfigBackupSetResult;
import com.tplink.tpm5.component.more.configbackup.repository.h;
import com.tplink.tpm5.component.more.cpe.repository.bo.CpeProfileBean;
import com.tplink.tpm5.component.onboarding.flow.OnboardingStep;
import com.tplink.tpm5.component.onboarding.net.wifi.j;
import com.tplink.tpm5.component.quicksetup.bean.DiscoveredDeviceAliasBean;
import com.tplink.tpm5.component.quicksetup.bean.MeshInfoBean;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceCompat;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.component.quicksetup.bean.d;
import com.tplink.tpm5.component.quicksetup.repository.QuickSetupManager;
import com.tplink.tpm5.component.quicksetup.repository.bo.DialType;
import com.tplink.tpm5.component.quicksetup.repository.bo.DsLiteType;
import com.tplink.tpm5.component.quicksetup.repository.bo.DsLiteTypeAftr;
import com.tplink.tpm5.component.quicksetup.repository.bo.InternetBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsDslWanBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsMacCloneBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsNickNameBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsVlanBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsWanBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsWanIPv6Bean;
import com.tplink.tpm5.component.quicksetup.repository.bo.params.QsDiscoveredDeviceListParams;
import com.tplink.tpm5.component.quicksetup.repository.bo.params.QsHeartBeatParams;
import com.tplink.tpm5.component.quicksetup.repository.bo.params.QsModeParams;
import com.tplink.tpm5.component.quicksetup.repository.bo.params.QsWanParams;
import com.tplink.tpm5.component.quicksetup.repository.bo.result.QsMasterResult;
import com.tplink.tpm5.component.quicksetup.repository.bo.result.QsNegotiationResult;
import com.tplink.tpm5.component.quicksetup.repository.bo.result.QsTssSyncResult;
import com.tplink.tpm5.component.quicksetup.repository.c;
import com.tplink.tpm5.component.quicksetup.repository.m;
import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class t0 extends a {
    public static final String E4 = "ERROR_CODE_CONNECTING";
    public static final String G5 = "ERROR_CODE_LOCAL_CONNECTION_FAILED";
    public static final String G6 = "BACKUP_CONFIG_ACTION_RETRY";
    public static final String M4 = "ERROR_CODE_ISP_PROBLEM";
    public static final String M5 = "ERROR_CODE_LOCAL_CONNECTION_UPPER_TDP_VER";
    public static final String P7 = "BACKUP_CONFIG_ACTION_CREATE";
    public static final int P9 = -2;
    public static final String S4 = "ERROR_CODE_BLE_SWITCH_TO_WIFI";
    public static final int S7 = -1;

    /* renamed from: ad  reason: collision with root package name */
    private static final Map<String, List<String>> f78713ad = new HashMap();

    /* renamed from: cc  reason: collision with root package name */
    public static final int f78714cc = -1019;

    /* renamed from: dc  reason: collision with root package name */
    public static final int f78715dc = -1020;

    /* renamed from: ed  reason: collision with root package name */
    private static final Map<EnumOperationMode, QsNegotiationResult> f78716ed = new HashMap();

    /* renamed from: fd  reason: collision with root package name */
    private static final String f78717fd = "Deco_XXXX";

    /* renamed from: gd  reason: collision with root package name */
    private static final int f78718gd = 7;

    /* renamed from: hd  reason: collision with root package name */
    private static final int f78719hd = 60;

    /* renamed from: id  reason: collision with root package name */
    private static final long f78720id = 2;

    /* renamed from: jd  reason: collision with root package name */
    private static final long f78721jd = 30;

    /* renamed from: kd  reason: collision with root package name */
    private static final long f78722kd = 90;

    /* renamed from: ld  reason: collision with root package name */
    private static final long f78723ld = 3;

    /* renamed from: md  reason: collision with root package name */
    private static final int f78724md = 5;

    /* renamed from: nd  reason: collision with root package name */
    private static final long f78725nd = 3000;

    /* renamed from: pc  reason: collision with root package name */
    private static final String f78726pc = "t0";

    /* renamed from: sa  reason: collision with root package name */
    public static final int f78727sa = -1018;
    private final SingleLiveEvent<Boolean> A = new SingleLiveEvent<>();
    private final SingleLiveEvent<k<Boolean>> B = new SingleLiveEvent<>();
    private final SingleLiveEvent<k<Boolean>> C = new SingleLiveEvent<>();
    private final SingleLiveEvent<Boolean> D = new SingleLiveEvent<>();
    private final f0<List<ConfigBackupBean>> E = new f0<>();
    private boolean E3 = true;
    private final SingleLiveEvent2<k<ConfigBackupSetResult>> F = new SingleLiveEvent2<>();
    private final SingleLiveEvent2<String> G = new SingleLiveEvent2<>();
    private final SingleLiveEvent2<Integer> H = new SingleLiveEvent2<>();
    private final f0<List<d>> I = new f0<>();
    private final String J;
    private final MeshInfoBean K;
    private boolean L = false;
    private boolean M = true;
    private boolean M3 = true;
    private int O2 = 0;
    private boolean P = false;
    private boolean Q = false;
    private boolean S = false;
    private long V1;
    private int V2 = 0;
    private boolean W = true;
    private boolean X = false;
    private Network Y = null;
    private QsMasterResult Z = null;

    /* renamed from: b1  reason: collision with root package name */
    private InternetBean f78728b1 = null;

    /* renamed from: b2  reason: collision with root package name */
    private String f78729b2;

    /* renamed from: g  reason: collision with root package name */
    private final TDPNetworkService f78730g;

    /* renamed from: h  reason: collision with root package name */
    private final QuickSetupManager f78731h;

    /* renamed from: i  reason: collision with root package name */
    private final MeshNetworkManager f78732i;

    /* renamed from: i1  reason: collision with root package name */
    private EnumOperationMode f78733i1 = EnumOperationMode.MODE_ROUTER;

    /* renamed from: i2  reason: collision with root package name */
    private boolean f78734i2;

    /* renamed from: j  reason: collision with root package name */
    private b f78735j;

    /* renamed from: k  reason: collision with root package name */
    private c f78736k;

    /* renamed from: l  reason: collision with root package name */
    private h f78737l;

    /* renamed from: m  reason: collision with root package name */
    private final NbuConfigurationBackupRepository f78738m;

    /* renamed from: n  reason: collision with root package name */
    private com.tplink.libtpnetwork.mesh.context.c f78739n;

    /* renamed from: o  reason: collision with root package name */
    private com.tplink.libtpnetwork.mesh.context.c f78740o;

    /* renamed from: p  reason: collision with root package name */
    private b f78741p;

    /* renamed from: q  reason: collision with root package name */
    private b f78742q;

    /* renamed from: r  reason: collision with root package name */
    private b f78743r;

    /* renamed from: s  reason: collision with root package name */
    private b f78744s;

    /* renamed from: t  reason: collision with root package name */
    private final io.reactivex.disposables.a f78745t = new io.reactivex.disposables.a();

    /* renamed from: u  reason: collision with root package name */
    private final SingleLiveEvent2<Boolean> f78746u = new SingleLiveEvent2<>();

    /* renamed from: v  reason: collision with root package name */
    private final SingleLiveEvent2<Boolean> f78747v = new SingleLiveEvent2<>();

    /* renamed from: v1  reason: collision with root package name */
    private ConfigBackupBean f78748v1;

    /* renamed from: v2  reason: collision with root package name */
    private boolean f78749v2;

    /* renamed from: w  reason: collision with root package name */
    private final SingleLiveEvent<k<QsNegotiationResult>> f78750w = new SingleLiveEvent<>();

    /* renamed from: w2  reason: collision with root package name */
    private Integer f78751w2;

    /* renamed from: w3  reason: collision with root package name */
    private boolean f78752w3 = false;

    /* renamed from: x  reason: collision with root package name */
    private final SingleLiveEvent<String> f78753x = new SingleLiveEvent<>();

    /* renamed from: x1  reason: collision with root package name */
    private int f78754x1 = 0;

    /* renamed from: x2  reason: collision with root package name */
    private String f78755x2;

    /* renamed from: y  reason: collision with root package name */
    private final SingleLiveEvent2<QsNegotiationResult> f78756y = new SingleLiveEvent2<>();

    /* renamed from: y1  reason: collision with root package name */
    private String f78757y1;

    /* renamed from: y2  reason: collision with root package name */
    private OnboardingStep f78758y2;

    /* renamed from: z  reason: collision with root package name */
    private final SingleLiveEvent<QsTssSyncResult> f78759z = new SingleLiveEvent<>();

    class a extends com.tplink.apps.extensions.rx.d {
        a(int i10, long j10, z zVar) {
            super(i10, j10, zVar);
        }

        /* renamed from: d */
        public boolean test(Throwable th2) {
            return true;
        }
    }

    public t0(@NonNull Application application, m0 m0Var, com.tplink.libtpnetwork.mesh.context.c cVar, MeshOnboardingCriteria meshOnboardingCriteria) {
        super(application, m0Var, cVar, meshOnboardingCriteria);
        QuickSetupManager quickSetupManager = (QuickSetupManager) com.tplink.apps.network.cloud.c.c(this.f60392b).a(QuickSetupManager.class);
        this.f78731h = quickSetupManager;
        this.f78732i = (MeshNetworkManager) com.tplink.apps.network.cloud.c.a(this.f60392b, MeshNetworkManager.class);
        this.f78736k = (c) t.a(this.f60585c, c.class);
        this.f78737l = (h) t.a(this.f60585c, h.class);
        this.f78738m = (NbuConfigurationBackupRepository) com.tplink.apps.network.cloud.c.c(this.f60392b).a(NbuConfigurationBackupRepository.class);
        quickSetupManager.Q2(getApplication());
        this.f78730g = TDPNetworkService.f44820a;
        this.J = this.f60585c.r();
        this.K = new MeshInfoBean();
        e1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A2() throws Exception {
        this.B.n(k.m(Boolean.TRUE));
    }

    private void A3() {
        td.a.e(f78726pc, "stopBleScan");
        b bVar = this.f78741p;
        if (bVar != null && !bVar.isDisposed()) {
            this.f78741p.dispose();
            this.f78741p = null;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B2(Throwable th2) throws Exception {
        this.B.n(k.a(null, (Throwable) null));
    }

    private void B3() {
        td.a.e(f78726pc, "stopWifiConnect");
        b bVar = this.f78743r;
        if (bVar != null && !bVar.isDisposed()) {
            this.f78743r.dispose();
            this.f78743r = null;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C2(EnumOperationMode enumOperationMode, QsNegotiationResult qsNegotiationResult) throws Exception {
        if (qsNegotiationResult.getComponentVersion(EnumComponent.QUICK_SETUP) > 0 && qsNegotiationResult.getExtraInfo() != null && !TextUtils.isEmpty(qsNegotiationResult.getExtraInfo().getDeviceModel())) {
            this.K.setNegotiationResult(qsNegotiationResult);
            this.f78756y.n(qsNegotiationResult);
            f78716ed.put(enumOperationMode, qsNegotiationResult);
        }
        s3();
    }

    private void C3() {
        td.a.e(f78726pc, "stopWifiScan");
        b bVar = this.f78742q;
        if (bVar != null && !bVar.isDisposed()) {
            this.f78742q.dispose();
            this.f78742q = null;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean D2(String str) throws Exception {
        sk.c.k().v(a.b.f59317u0, a.C0470a.T5, new NotificationTestAnalysisBean(TCAccountRepository.f56004u.equals(str) ? "A" : TCAccountRepository.f56005v.equals(str) ? NotificationTestAnalysisBean.PLAN_B : "", e7.c.o(getApplication())).toString());
        return Boolean.TRUE;
    }

    private void E3() {
        String str = f78726pc;
        td.a.e(str, "switchToLocalConnection mIsWiFiCreated: " + this.X);
        B3();
        if (this.X) {
            G3();
        } else {
            F3();
        }
    }

    private QsModeParams F0(EnumOperationMode enumOperationMode) {
        if (enumOperationMode == null || enumOperationMode == EnumOperationMode.MODE_ROUTER) {
            return null;
        }
        return new QsModeParams(enumOperationMode);
    }

    private boolean F1(String str, String str2) {
        List list = f78713ad.get(str);
        if (list == null) {
            return true;
        }
        return !list.contains(str2);
    }

    private void F3() {
        QuickSetupManager quickSetupManager = this.f78731h;
        Application application = getApplication();
        String U0 = U0();
        Network network = this.Y;
        com.tplink.libtpnetwork.mesh.context.c cVar = this.f78739n;
        z<R> doOnNext = quickSetupManager.I2(application, U0, 60, network, cVar == null ? null : cVar.C()).doOnSubscribe(new g0(this)).timeout((long) f78722kd, TimeUnit.SECONDS).map(new h0(this)).filter(new m()).onErrorReturn(new j0()).defaultIfEmpty(new com.tplink.tpm5.component.quicksetup.bean.b()).doOnNext(new k0(this));
        TDPNetworkService tDPNetworkService = this.f78730g;
        Objects.requireNonNull(tDPNetworkService);
        doOnNext.doFinally(new l0(tDPNetworkService)).doOnError(new m0(this)).subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
    }

    private void G3() {
        QsMasterResult qsMasterResult = this.Z;
        this.f78732i.J3(getApplication(), xd.a.r(this.Z.getMasterDeviceId()), (qsMasterResult == null || qsMasterResult.getWireless() == null) ? "" : this.Z.getWireless().getSsid(), 60).timeout((long) f78722kd, TimeUnit.SECONDS).observeOn(io.reactivex.android.schedulers.a.c()).doOnNext(new i(this)).doOnError(new j(this)).subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0007, code lost:
        r0 = r3.f78671f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean J1() {
        /*
            r3 = this;
            boolean r0 = r3.h1()
            r1 = 0
            if (r0 == 0) goto L_0x001f
            com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria r0 = r3.f78671f
            if (r0 == 0) goto L_0x001f
            boolean r0 = r0.isTssV2Setup()
            if (r0 == 0) goto L_0x001f
            com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria r0 = r3.f78671f
            java.util.List r0 = r0.getTssDeviceList()
            int r0 = r0.size()
            r2 = 1
            if (r0 <= r2) goto L_0x001f
            r1 = r2
        L_0x001f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.quicksetup.viewmodel.common.t0.J1():boolean");
    }

    private String K0(String str) {
        return (DialType.DS_LITE_TRANSIX.equals(str) || DialType.DS_LITE_XPASS.equals(str) || DialType.DS_LITE_V6_CONNECT.equals(str) || DialType.DS_LITE_OTHER.equals(str)) ? "dslite" : (DialType.MAP_E_V6_PLUS.equals(str) || DialType.MAP_E_IPV6_OPTION.equals(str)) ? "v6_plus" : DialType.MAP_E_OCN.equals(str) ? "ocn" : str;
    }

    private List<ScanResult> M0(@NonNull List<ScanResult> list) {
        ArrayList arrayList = new ArrayList();
        if (list.isEmpty()) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            ScanResult scanResult = list.get(i10);
            if (scanResult != null && v1(scanResult.SSID)) {
                arrayList2.add(scanResult);
            }
        }
        if (arrayList2.isEmpty()) {
            return arrayList;
        }
        HashSet hashSet = new HashSet();
        for (int i11 = 0; i11 < arrayList2.size(); i11++) {
            if (hashSet.add(((ScanResult) arrayList2.get(i11)).SSID)) {
                arrayList.add((ScanResult) arrayList2.get(i11));
            }
        }
        return arrayList;
    }

    private boolean N1(boolean z10) {
        SingleLiveEvent<String> singleLiveEvent;
        String str;
        if (!this.f78731h.Z2()) {
            singleLiveEvent = this.f78753x;
            str = j.f75282d;
        } else if (z10) {
            return true;
        } else {
            if (!this.f78731h.V2()) {
                singleLiveEvent = this.f78753x;
                str = "ERROR_CODE_LOCATION_OFF";
            } else if (this.f78731h.W2()) {
                return true;
            } else {
                singleLiveEvent = this.f78753x;
                str = "ERROR_CODE_NO_LOCATION_PERMISSION";
            }
        }
        singleLiveEvent.q(str);
        return false;
    }

    private boolean O1() {
        MeshOnboardingCriteria meshOnboardingCriteria = this.f78671f;
        if (meshOnboardingCriteria != null) {
            return meshOnboardingCriteria.isConnectedWifiModified();
        }
        return false;
    }

    private void O3(QsWanBean qsWanBean) {
        int i10;
        String str;
        String dialType = qsWanBean.getDialType();
        if (DialType.DS_LITE_TRANSIX.equals(dialType)) {
            qsWanBean.setDialType("dslite");
            qsWanBean.setAftrType("manual");
            qsWanBean.setDsliteType(DsLiteType.TRANSIX);
            str = DsLiteTypeAftr.TRANSIX_AFTR;
        } else if (DialType.DS_LITE_XPASS.equals(dialType)) {
            qsWanBean.setDialType("dslite");
            qsWanBean.setAftrType("manual");
            qsWanBean.setDsliteType(DsLiteType.XPASS);
            str = DsLiteTypeAftr.XPASS_AFTR;
        } else if (DialType.DS_LITE_V6_CONNECT.equals(dialType)) {
            qsWanBean.setDialType("dslite");
            qsWanBean.setAftrType("manual");
            qsWanBean.setDsliteType(DsLiteType.V6_CONNECT);
            str = DsLiteTypeAftr.V6_CONNECT_AFTR;
        } else if (DialType.DS_LITE_OTHER.equals(dialType)) {
            qsWanBean.setDialType("dslite");
            qsWanBean.setDsliteType("other");
            return;
        } else {
            if (DialType.MAP_E_V6_PLUS.equals(dialType)) {
                qsWanBean.setDialType("v6_plus");
                i10 = 1;
            } else if (DialType.MAP_E_IPV6_OPTION.equals(dialType)) {
                qsWanBean.setDialType("v6_plus");
                i10 = 2;
            } else if (DialType.MAP_E_OCN.equals(dialType)) {
                qsWanBean.setDialType("ocn");
                return;
            } else {
                return;
            }
            qsWanBean.setCarrier(Integer.valueOf(i10));
            return;
        }
        qsWanBean.setAftrName(str);
    }

    private void P3() {
        String K2 = this.f78731h.K2();
        if (f78717fd.equals(U0()) && v1(K2)) {
            this.K.setSsidWifiOnBoarding(K2);
            this.K.setCurrentBSSID(this.f78731h.J2());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q1(boolean z10, b bVar) throws Exception {
        this.F.n(k.l(null, z10));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R1(boolean z10, ConfigBackupSetResult configBackupSetResult) throws Exception {
        this.F.n(k.n(configBackupSetResult, z10));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S1(boolean z10, Throwable th2) throws Exception {
        this.F.n(k.b(null, z10, th2));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T1(b bVar) throws Exception {
        this.E.n(null);
    }

    private l U(@NonNull List<l> list, boolean z10) {
        BluetoothDevice a10 = list.get(0).a();
        if (a10 == null || a10.getAddress() == null) {
            return null;
        }
        if (z10) {
            this.S = true;
        }
        return list.get(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U1(Throwable th2) throws Exception {
        this.E.n(new ArrayList());
    }

    private void V0() {
        String str;
        SingleLiveEvent<String> singleLiveEvent;
        td.a.e(f78726pc, "handleBleConnectFailed");
        if (this.f78731h.S2()) {
            singleLiveEvent = this.f78753x;
            str = com.tplink.tpm5.component.onboarding.net.bluetooth.a.f75236i;
        } else {
            singleLiveEvent = this.f78753x;
            str = com.tplink.tpm5.component.onboarding.net.bluetooth.a.f75231d;
        }
        singleLiveEvent.n(str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V1(QsNegotiationResult qsNegotiationResult) throws Exception {
        if (!l1(qsNegotiationResult.getExtraInfo().getDeviceModel()) || qsNegotiationResult.getComponentVersion(EnumComponent.QUICK_SETUP) == 1 || Boolean.TRUE.equals(qsNegotiationResult.getExtraInfo().getBleMtuCustom()) || n1(qsNegotiationResult.getExtraInfo().getDeviceModel(), qsNegotiationResult.getExtraInfo().getHardwareVer())) {
            this.f78750w.n(k.m(qsNegotiationResult));
        } else {
            this.f78753x.n(S4);
        }
    }

    private int W(String str, String str2) {
        String[] split = str.split("\\.");
        String[] split2 = str2.split("\\.");
        int max = Math.max(split.length, split2.length);
        int i10 = 0;
        while (i10 < max) {
            try {
                int parseInt = i10 < split.length ? Integer.parseInt(split[i10]) : 0;
                int parseInt2 = i10 < split2.length ? Integer.parseInt(split2[i10]) : 0;
                if (parseInt != parseInt2) {
                    return parseInt > parseInt2 ? 1 : -1;
                }
                i10++;
            } catch (NumberFormatException e10) {
                e10.printStackTrace();
            }
        }
        return 0;
    }

    /* access modifiers changed from: private */
    public void W0(@NonNull com.tplink.tpm5.component.quicksetup.bean.b bVar) {
        td.a.e(f78726pc, "handleBleConnectResult");
        if (bVar.b() == 0) {
            com.tplink.libtpnetwork.mesh.context.c a10 = bVar.a();
            this.f78740o = a10;
            this.f78736k = (c) t.a(a10, c.class);
            this.f78737l = (h) t.a(this.f78740o, h.class);
            h0();
        } else if (bVar.b() == -1500) {
            this.f78753x.n(com.tplink.tpm5.component.onboarding.net.bluetooth.a.f75237j);
        } else {
            V();
            V0();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W1(Throwable th2) throws Exception {
        this.f78750w.n(k.a(null, (Throwable) null));
    }

    private void X() {
        String U0 = U0();
        if (com.tplink.libtpwifi.l.s().A(U0)) {
            td.a.e(f78726pc, "connectDeviceNetwork isWifiConnected");
            this.K.setWifiSock(true);
            this.K.setCurrentBSSID(this.f78731h.J2());
            E3();
            return;
        }
        td.a.e(f78726pc, "connectDeviceNetwork wifiManager.startWifiConnect");
        this.K.setCurrentBSSID((String) null);
        this.K.setWifiSock(false);
        w3(U0);
    }

    private l X0(@NonNull List<l> list) {
        boolean z10;
        MeshOnboardingCriteria meshOnboardingCriteria = this.f78671f;
        String ocrSsid = (meshOnboardingCriteria == null || meshOnboardingCriteria.getOcrSsid() == null) ? "" : this.f78671f.getOcrSsid();
        if (TextUtils.isEmpty(ocrSsid)) {
            z10 = false;
        } else {
            for (l next : list) {
                BluetoothDevice a10 = next.a();
                if (a10 != null && ocrSsid.equals(com.tplink.tpm5.component.quicksetup.view.common.d.c(a10.getAddress()))) {
                    return next;
                }
            }
            z10 = true;
        }
        return U(list, z10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X1(Throwable th2) throws Exception {
        this.f78759z.n(null);
    }

    private void Y0(Integer num, boolean z10) {
        int i10;
        SingleLiveEvent2<Integer> singleLiveEvent2;
        if (o1() && k0() != null && num.intValue() == -1020 && !z10) {
            singleLiveEvent2 = this.H;
            i10 = -2;
        } else if (num.intValue() == -1018 || num.intValue() == -1019 || num.intValue() == -1020) {
            singleLiveEvent2 = this.H;
            i10 = -1;
        } else {
            singleLiveEvent2 = this.H;
            i10 = 1;
        }
        singleLiveEvent2.n(Integer.valueOf(i10));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y1(Boolean bool) throws Exception {
        SingleLiveEvent<String> singleLiveEvent;
        String str;
        if (!Boolean.TRUE.equals(bool)) {
            singleLiveEvent = this.f78753x;
            str = j.f75282d;
        } else if (!this.W) {
            singleLiveEvent = this.f78753x;
            str = j.f75281c;
        } else {
            return;
        }
        singleLiveEvent.n(str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z1(Boolean bool) throws Exception {
        SingleLiveEvent<String> singleLiveEvent;
        String str;
        if (!Boolean.TRUE.equals(bool)) {
            singleLiveEvent = this.f78753x;
            str = com.tplink.tpm5.component.onboarding.net.bluetooth.a.f75231d;
        } else if (!this.W) {
            singleLiveEvent = this.f78753x;
            str = com.tplink.tpm5.component.onboarding.net.bluetooth.a.f75230c;
        } else {
            return;
        }
        singleLiveEvent.n(str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a2() throws Exception {
        this.C.n(k.m(Boolean.TRUE));
    }

    private void b1() {
        td.a.e(f78726pc, "handleSwitchSSH2DefaultFailed");
        if (this.f78731h.Z2()) {
            if (this.K.isWifiSock()) {
                this.K.setWifiSock(false);
                this.K.setCurrentBSSID((String) null);
            }
            Z0();
            return;
        }
        this.f78753x.n(j.f75282d);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b2(Throwable th2) throws Exception {
        this.C.n(k.a(null, (Throwable) null));
    }

    private void c1() {
        String str;
        SingleLiveEvent<String> singleLiveEvent;
        td.a.e(f78726pc, "handleSwitchSSH2MasterDeviceIDFailed");
        if (this.f78731h.Z2()) {
            if (this.K.isWifiSock()) {
                this.K.setWifiSock(false);
                this.K.setCurrentBSSID((String) null);
            }
            if (this.f78731h.G2()) {
                singleLiveEvent = this.f78753x;
                str = M5;
            } else {
                singleLiveEvent = this.f78753x;
                str = G5;
            }
        } else {
            singleLiveEvent = this.f78753x;
            str = j.f75282d;
        }
        singleLiveEvent.n(str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c2() throws Exception {
        this.C.n(k.m(Boolean.TRUE));
    }

    /* access modifiers changed from: private */
    public void d1(rj.a aVar) {
        String str = f78726pc;
        td.a.e(str, "handleWifiConnectResult");
        if (aVar == null || aVar.b() == null) {
            Z0();
            return;
        }
        td.a.e(str, "handleWifiConnectResult error message: " + aVar.b());
        String b10 = aVar.b();
        b10.hashCode();
        char c10 = 65535;
        switch (b10.hashCode()) {
            case -343713169:
                if (b10.equals(j.f75289k)) {
                    c10 = 0;
                    break;
                }
                break;
            case 240599108:
                if (b10.equals(j.f75288j)) {
                    c10 = 1;
                    break;
                }
                break;
            case 924884573:
                if (b10.equals(j.f75290l)) {
                    c10 = 2;
                    break;
                }
                break;
            case 1895318309:
                if (b10.equals(j.f75291m)) {
                    c10 = 3;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
            case 1:
                if (!this.K.isWifiSock() && !com.tplink.libtpwifi.d.f57313a.equals(aVar.d()) && !"00:00:00:00:00:00".equals(aVar.a())) {
                    this.K.setCurrentBSSID(aVar.a());
                    this.K.setWifiSock(true);
                    this.Y = aVar.c();
                    E3();
                    return;
                }
                return;
            case 2:
                break;
            case 3:
                if (TextUtils.isEmpty(aVar.a()) || !aVar.a().equals(this.K.getCurrentBSSID())) {
                    return;
                }
            default:
                return;
        }
        this.K.setCurrentBSSID((String) null);
        this.K.setWifiSock(false);
        Z0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d2(Throwable th2) throws Exception {
        this.C.n(k.a(null, (Throwable) null));
    }

    private void e1() {
        g1();
        this.M = true;
        MeshOnboardingCriteria meshOnboardingCriteria = this.f78671f;
        if (meshOnboardingCriteria != null) {
            this.M = !meshOnboardingCriteria.isSwitchBle();
            this.f78733i1 = this.f78671f.getAppOnboardingMode();
            List<String> preScanResult = this.f78671f.getPreScanResult();
            if (preScanResult != null && preScanResult.size() == 1) {
                this.K.setSsidWifiOnBoarding(preScanResult.get(0));
                this.K.setPasswordWifiOnBoarding((String) null);
            }
        }
        this.f78745t.b(this.f78731h.r3().subscribeOn(io.reactivex.schedulers.b.d()).subscribe(new e0(this)));
        this.f78745t.b(this.f78731h.q3().subscribeOn(io.reactivex.schedulers.b.d()).subscribe(new f0(this)));
        e0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e2() throws Exception {
        this.C.n(k.m(Boolean.TRUE));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f2(Throwable th2) throws Exception {
        this.C.n(k.a(null, (Throwable) null));
    }

    private void g1() {
        OnboardingDeviceCompat onboardingDeviceCompat;
        Map<String, List<String>> map = f78713ad;
        if (map.isEmpty() && (onboardingDeviceCompat = (OnboardingDeviceCompat) kk.a.a(getApplication(), "mesh/onboarding/onboarding_device_compat.json", OnboardingDeviceCompat.class)) != null) {
            map.putAll(onboardingDeviceCompat.getDeviceSsidMap());
            td.a.c("## initOcrSsidMap success");
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean g2(InternetBean internetBean) throws Exception {
        this.f78728b1 = internetBean;
        return Boolean.TRUE;
    }

    private void h0() {
        c cVar = this.f78736k;
        if (cVar == null) {
            this.f78750w.n(k.a(null, (Throwable) null));
        } else {
            cVar.r(F0(this.f78733i1)).doOnNext(new r(this)).doOnError(new s(this)).subscribe();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ l i2(String str, List list) throws Exception {
        return q0(list, str == null ? null : str.replace(org.apache.commons.codec.language.l.f94698d, ':'));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j2(b bVar) throws Exception {
        this.f78753x.n(E4);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 k2(l lVar) throws Exception {
        if (lVar == null) {
            return z.just(new com.tplink.tpm5.component.quicksetup.bean.b((int) BLETransportLayerException.ERR_TRANSPORT_PARAMS_BLE_DEVICE_ADDRESS_EMPTY, (com.tplink.libtpnetwork.mesh.context.c) null));
        }
        String address = lVar.a().getAddress();
        com.tplink.libtpnetwork.mesh.context.c cVar = new com.tplink.libtpnetwork.mesh.context.c(this.f60392b, new GenericNetwork(), address, address);
        return ((s1) t.a(cVar, s1.class)).Q(address, QuickSetupManager.X2(lVar)).o(z.just(new com.tplink.tpm5.component.quicksetup.bean.b(true, cVar))).doOnSubscribe(new b(this));
    }

    private Integer l0(Throwable th2) {
        int errCode;
        if (th2 == null) {
            return null;
        }
        if (th2 instanceof TMPException) {
            errCode = ((TMPException) th2).getErrCode();
        } else if (!(th2 instanceof TPGeneralNetworkException)) {
            return null;
        } else {
            errCode = ((TPGeneralNetworkException) th2).getErrCode();
        }
        return Integer.valueOf(errCode);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l2(b bVar) throws Exception {
        this.f78753x.n(E4);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m2(Throwable th2) throws Exception {
        if (th2 instanceof AppException) {
            td.a.e(f78726pc, "startBleScanAndConnect AppException");
            this.f78753x.n(((AppException) th2).getMsg());
        } else if (th2 instanceof TimeoutException) {
            td.a.e(f78726pc, "startBleScanAndConnect TimeoutException");
            this.f78753x.n(com.tplink.tpm5.component.onboarding.net.bluetooth.a.f75237j);
        } else {
            td.a.e(f78726pc, "startBleScanAndConnect throwable");
            V0();
        }
    }

    private boolean n1(String str, String str2) {
        OnboardingDeviceModel fromModel = OnboardingDeviceModel.fromModel(str);
        if (str2 == null || str2.isEmpty()) {
            return false;
        }
        if (!OnboardingDeviceModel.M5.equals(fromModel) || W(str2, "3.2") < 0) {
            return OnboardingDeviceModel.M9PLUS.equals(fromModel) && W(str2, "2.2") >= 0;
        }
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o2(Throwable th2) throws Exception {
        if (th2 instanceof AppException) {
            this.f78753x.n(((AppException) th2).getMsg());
        } else {
            d1((rj.a) null);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 p2(rj.b bVar) throws Exception {
        String K2 = this.f78731h.K2();
        if (v1(K2)) {
            td.a.e(f78726pc, "scanWifiAndCheckResult switchToSSH2ModeDefault");
            this.K.setWifiSock(true);
            this.K.setSsidWifiOnBoarding(K2);
            this.K.setCurrentBSSID(this.f78731h.J2());
            E3();
            return z.error((Throwable) new Exception());
        }
        List<ScanResult> M0 = M0(bVar.c());
        if (M0.size() > 1) {
            td.a.e(f78726pc, "scanWifiAndCheckResult ERROR_CODE_MULTI_WIFI_FOUND");
            this.f78753x.n(j.f75286h);
            return z.error((Throwable) new Exception());
        } else if (M0.size() == 1) {
            String str = f78726pc;
            td.a.e(str, "scanWifiAndCheckResult connectTargetWifi");
            this.K.setCurrentBSSID((String) null);
            this.K.setSsidWifiOnBoarding(M0.get(0).SSID);
            if (this.f78731h.Y2(M0.get(0).capabilities)) {
                td.a.e(str, "scanWifiAndCheckResult wifiEncrypted");
            }
            X();
            return z.error((Throwable) new Exception());
        } else if (bVar.b() != 7) {
            return z.just(Boolean.TRUE);
        } else {
            td.a.e(f78726pc, "scanWifiAndCheckResult ERROR_CODE_WIFI_NOT_FOUND");
            this.f78753x.n(j.f75285g);
            return z.error((Throwable) new Exception());
        }
    }

    private l q0(@NonNull List<l> list, String str) {
        if (list.isEmpty()) {
            return null;
        }
        if (TextUtils.isEmpty(str)) {
            return X0(list);
        }
        for (l next : list) {
            BluetoothDevice a10 = next.a();
            if (a10 != null && str.equals(a10.getAddress())) {
                return next;
            }
        }
        return U(list, true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q2(Throwable th2) throws Exception {
        if (th2 instanceof TimeoutException) {
            td.a.e(f78726pc, "scanWifiAndCheckResult timeout");
            this.f78753x.n(j.f75285g);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r2(b bVar) throws Exception {
        this.f78753x.n(E4);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ com.tplink.tpm5.component.quicksetup.bean.b s2(com.tplink.libtpnetwork.mesh.context.c cVar) throws Exception {
        td.a.e(f78726pc, "switchToSSH2ModeDefault: tmp connected");
        P3();
        this.f78736k = (c) t.a(cVar, c.class);
        this.f78737l = (h) t.a(cVar, h.class);
        this.f78739n = cVar;
        try {
            this.f78750w.n(k.m(this.f78736k.r(F0(this.f78733i1)).blockingSingle()));
        } catch (TPGeneralNetworkException e10) {
            if (e10.isConnectionException()) {
                return new com.tplink.tpm5.component.quicksetup.bean.b();
            }
        } catch (Exception unused) {
        }
        throw new AppException(0, (Object) cVar);
        this.f78750w.n(k.a(null, (Throwable) null));
        throw new AppException(0, (Object) cVar);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ com.tplink.tpm5.component.quicksetup.bean.b t2(Throwable th2) throws Exception {
        if (th2 instanceof AppException) {
            AppException appException = (AppException) th2;
            if (appException.getErrCode() == 0) {
                return new com.tplink.tpm5.component.quicksetup.bean.b(true, (com.tplink.libtpnetwork.mesh.context.c) appException.getTag());
            }
        }
        td.a.e(f78726pc, "switchToSSH2ModeDefault: tmp disconnected");
        return new com.tplink.tpm5.component.quicksetup.bean.b();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u2(com.tplink.tpm5.component.quicksetup.bean.b bVar) throws Exception {
        if (bVar == null || !bVar.c()) {
            b1();
            return;
        }
        td.a.e(f78726pc, "switchToSSH2ModeDefault: network reconnected");
        this.f78747v.n(Boolean.TRUE);
    }

    private boolean v1(String str) {
        return !TextUtils.isEmpty(str) && str.matches(com.tplink.tpm5.b.f21612w);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v2(Throwable th2) throws Exception {
        b1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w2(k kVar) throws Exception {
        if (kVar != null && kVar.j()) {
            String str = f78726pc;
            td.a.e(str, "switchToSsh2ModeMasterDeviceID: network reconnected");
            SingleLiveEvent2<Boolean> singleLiveEvent2 = this.f78747v;
            Boolean bool = Boolean.TRUE;
            singleLiveEvent2.n(bool);
            if (kVar.c() != null) {
                td.a.e(str, "switchToSsh2ModeMasterDeviceID: network connected");
                this.f78746u.n(bool);
                this.f78739n = (com.tplink.libtpnetwork.mesh.context.c) kVar.c();
                this.f78736k = (c) t.a((com.tplink.libtpnetwork.mesh.context.c) kVar.c(), c.class);
                this.f78737l = (h) t.a((com.tplink.libtpnetwork.mesh.context.c) kVar.c(), h.class);
                return;
            }
        }
        td.a.e(f78726pc, "switchToSsh2ModeMasterDeviceID: disconnected");
        c1();
    }

    private void w3(String str) {
        td.a.e(f78726pc, "startWifiConnect");
        this.f78743r = this.f78731h.s3(str, T0()).timeout((long) f78722kd, TimeUnit.SECONDS).subscribeOn(io.reactivex.schedulers.b.d()).subscribe(new t(this), new u(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x2(Throwable th2) throws Exception {
        c1();
    }

    private void x3() {
        td.a.e(f78726pc, "scanWifiAndCheckResult");
        C3();
        this.f78742q = this.f78731h.t3().timeout(30, TimeUnit.SECONDS).flatMap(new m(this)).doOnError(new x(this)).subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String y2(boolean z10) throws Exception {
        return z10 ? QsDiscoveredDeviceListParams.DiscoverType.TSS : OcrAnalysisBean.MANUALLY;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z2(List list, String str) throws Exception {
        p.t().Q(this.f60585c.r(), this.f60585c.m(), this.f60585c.l(), list, str);
    }

    public MeshInfoBean A0() {
        return this.K;
    }

    public boolean A1() {
        return this.P;
    }

    public com.tplink.libtpnetwork.mesh.context.c B0() {
        return M1() ? this.f78739n : this.f78740o;
    }

    public boolean B1() {
        return A1() && A0() != null && A0().getWirelessVersion() < 1;
    }

    public void C0() {
        z<QsTssSyncResult> subscribeOn = this.f78736k.q().retryWhen(new a(5, f78725nd, z.just(Boolean.TRUE))).subscribeOn(io.reactivex.schedulers.b.d());
        SingleLiveEvent<QsTssSyncResult> singleLiveEvent = this.f78759z;
        Objects.requireNonNull(singleLiveEvent);
        subscribeOn.subscribe(new s0(singleLiveEvent), new c(this));
    }

    public boolean C1() {
        return this.E3;
    }

    public LiveData<Boolean> D0() {
        return this.f78746u;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0003, code lost:
        r1 = r2.f78758y2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean D1(com.tplink.tpm5.component.onboarding.flow.OnboardingStep r3) {
        /*
            r2 = this;
            r0 = 0
            if (r3 == 0) goto L_0x000b
            com.tplink.tpm5.component.onboarding.flow.OnboardingStep r1 = r2.f78758y2
            if (r1 != 0) goto L_0x0008
            goto L_0x000b
        L_0x0008:
            if (r1 != r3) goto L_0x000b
            r0 = 1
        L_0x000b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.quicksetup.viewmodel.common.t0.D1(com.tplink.tpm5.component.onboarding.flow.OnboardingStep):boolean");
    }

    public void D3() {
        this.f78732i.P2(this.f60585c).J0();
    }

    public OnboardingDeviceModel E0() {
        return OnboardingDeviceModel.fromModelOrDefault(this.f60585c.j() != null ? this.f60585c.j().getDeviceModel() : null);
    }

    public boolean E1() {
        return this.f60585c.o6();
    }

    public void E2() {
        this.A.n(Boolean.TRUE);
    }

    public void F2(String str) {
        this.G.n(str);
    }

    public QsNickNameBean G0() {
        MeshOnboardingCriteria meshOnboardingCriteria = this.f78671f;
        return meshOnboardingCriteria == null ? new QsNickNameBean() : meshOnboardingCriteria.getNickNameBean();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0009, code lost:
        r0 = r3.f78671f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean G1() {
        /*
            r3 = this;
            com.tplink.libtpnetwork.mesh.context.c r0 = r3.f60585c
            boolean r0 = r0.l7()
            r1 = 0
            if (r0 == 0) goto L_0x0021
            com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria r0 = r3.f78671f
            if (r0 == 0) goto L_0x0021
            com.tplink.apps.data.tss.model.TssDeviceBean r0 = r0.getTssApDevice()
            if (r0 == 0) goto L_0x0021
            com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria r0 = r3.f78671f
            com.tplink.apps.data.tss.model.TssDeviceBean r0 = r0.getTssApDevice()
            int r0 = r0.getReplacementVersion()
            r2 = 1
            if (r0 < r2) goto L_0x0021
            r1 = r2
        L_0x0021:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.quicksetup.viewmodel.common.t0.G1():boolean");
    }

    public void G2(@NonNull QsMasterResult qsMasterResult) {
        r3();
        this.Z = qsMasterResult;
        this.f78739n = new com.tplink.libtpnetwork.mesh.context.c(this.f60392b, new GenericNetwork(), xd.a.r(qsMasterResult.getMasterDeviceId()), xd.a.r(qsMasterResult.getGroupId()));
    }

    public int H0() {
        return this.V2;
    }

    public boolean H1() {
        return this.M3;
    }

    public void H2() {
        QsMasterResult qsMasterResult = this.Z;
        if (qsMasterResult != null) {
            this.f78732i.M3(getApplication(), xd.a.r(qsMasterResult.getMasterDeviceId()), (String) null).subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
        }
    }

    public void H3(List<DiscoveredDeviceAliasBean> list, boolean z10) {
        z.fromCallable(new a0(z10)).subscribeOn(io.reactivex.schedulers.b.d()).subscribe(new b0(this, list));
    }

    public QsNegotiationResult I0() {
        return this.f78731h.N2();
    }

    public boolean I1() {
        return this.f78752w3;
    }

    public void I2() {
        this.f78728b1 = null;
    }

    public void I3(QsWanBean qsWanBean) {
        c cVar = this.f78736k;
        if (cVar == null) {
            this.B.n(k.a(null, (Throwable) null));
        } else {
            cVar.I(qsWanBean).M(new k(this)).O(new l(this)).J0();
        }
    }

    public LiveData<Boolean> J0() {
        return this.f78747v;
    }

    public void J2() {
        this.L = true;
    }

    public void J3(MeshOnboardingCriteria meshOnboardingCriteria) {
        if (meshOnboardingCriteria != null) {
            this.f78671f = meshOnboardingCriteria;
            this.f78670e = meshOnboardingCriteria.getDeviceModel();
        }
    }

    public boolean K1() {
        String U0 = U0();
        if (this.f78731h.U2(U0)) {
            return false;
        }
        return !com.tplink.libtpwifi.l.s().A(U0);
    }

    public void K2(String str) {
        h hVar = (h) t.a(B0(), h.class);
        this.f78737l = hVar;
        hVar.z(str);
    }

    public void K3(EnumOperationMode enumOperationMode, QsNegotiationResult qsNegotiationResult) {
        f78716ed.put(enumOperationMode, qsNegotiationResult);
    }

    public LiveData<Boolean> L0() {
        return this.D;
    }

    public boolean L1() {
        return this.X;
    }

    public void L2(String str) {
        this.f78757y1 = str;
    }

    public void L3(String str, String str2, String str3) {
        if (F1(str, str2)) {
            this.K.setSsidWifiOnBoarding(str2);
            this.K.setPasswordWifiOnBoarding(str3);
        }
    }

    public boolean M1() {
        return this.M;
    }

    public void M2(EnumOperationMode enumOperationMode) {
        this.f78733i1 = enumOperationMode;
    }

    public void M3(EnumOperationMode enumOperationMode) {
        if (this.f78733i1 != enumOperationMode) {
            M2(enumOperationMode);
            QsNegotiationResult qsNegotiationResult = f78716ed.get(enumOperationMode);
            if (qsNegotiationResult != null) {
                this.K.setNegotiationResult(qsNegotiationResult);
                this.f78756y.q(qsNegotiationResult);
                return;
            }
            this.f78736k.r(F0(enumOperationMode)).doOnNext(new y(this, enumOperationMode)).subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
            return;
        }
        s3();
    }

    public LiveData<QsNegotiationResult> N0() {
        return this.f78756y;
    }

    public void N2(String str, boolean z10) {
        h hVar = (h) t.a(B0(), h.class);
        this.f78737l = hVar;
        hVar.A(str, z10);
    }

    public void N3() {
        this.O2++;
    }

    public int O0() {
        return this.O2;
    }

    public void O2(com.tplink.libtpnetwork.mesh.context.c cVar) {
        this.f78740o = cVar;
    }

    public int P0(QsMasterResult qsMasterResult) {
        int i10;
        if (qsMasterResult != null) {
            i10 = qsMasterResult.getSupportREModelVersion();
        } else {
            List<Integer> G0 = this.f60585c.G0();
            i10 = (G0 == null || G0.isEmpty()) ? 0 : G0.get(G0.size() - 1).intValue();
        }
        return Math.max(0, i10);
    }

    public boolean P1() {
        if (this.f78731h.Z2() && this.f78731h.V2()) {
            return this.f78731h.W2();
        }
        return false;
    }

    public void P2() {
        this.M = false;
    }

    public LiveData<k<Boolean>> Q0() {
        return this.B;
    }

    public void Q2(boolean z10) {
        this.W = z10;
    }

    public void Q3(boolean z10) {
        if (this.f78671f != null) {
            OnBoardingAnalysisBean onBoardingAnalysisBean = new OnBoardingAnalysisBean();
            onBoardingAnalysisBean.setTime((System.currentTimeMillis() - this.V1) / 1000);
            if (z10) {
                onBoardingAnalysisBean.setOnboardingType("AS_AGENT");
                onBoardingAnalysisBean.setDeviceModel(this.f78671f.getRealDeviceModel());
                if (!(this.f78671f.getMeshInfoBean() == null || this.f78671f.getMeshInfoBean().getExtraInfoBean() == null)) {
                    onBoardingAnalysisBean.setHardwareVer(this.f78671f.getMeshInfoBean().getExtraInfoBean().getHardwareVer());
                }
            } else {
                onBoardingAnalysisBean.setOnboardingType("AGENT");
                onBoardingAnalysisBean.setAgentConnectionType("wps");
            }
            sk.c.k().v(a.b.f59268c, a.C0470a.f59077a, rd.b.a().z(onBoardingAnalysisBean));
        }
    }

    public LiveData<QsTssSyncResult> R0() {
        return this.f78759z;
    }

    public void R2(Integer num) {
        this.f78751w2 = num;
    }

    public void R3() {
        if (this.f78729b2 != null) {
            OnBoardingAnalysisBean onBoardingAnalysisBean = new OnBoardingAnalysisBean();
            onBoardingAnalysisBean.setTime((System.currentTimeMillis() - this.V1) / 1000);
            onBoardingAnalysisBean.setEntry(this.f78729b2);
            onBoardingAnalysisBean.setOnboardingType(h1() ? "AP" : A1() ? "ISP" : "RE");
            sk.c.k().v(a.b.f59285h1, a.C0470a.f59093c, rd.b.a().z(onBoardingAnalysisBean));
        }
    }

    public void S() {
        b bVar = this.f78735j;
        if (bVar != null && !bVar.isDisposed()) {
            this.f78735j.dispose();
            this.f78735j = null;
        }
    }

    public LiveData<k<Boolean>> S0() {
        return this.C;
    }

    public void S2(ConfigBackupBean configBackupBean) {
        this.f78748v1 = configBackupBean;
    }

    public void S3() {
        this.f78732i.c3().map(new o0(this)).subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
    }

    public void T() {
        if (this.M) {
            td.a.e(f78726pc, "checkPermissionAndStartScanDevice wifi");
            MeshOnboardingCriteria meshOnboardingCriteria = this.f78671f;
            y3(meshOnboardingCriteria != null && meshOnboardingCriteria.isWifiSaved());
            return;
        }
        td.a.e(f78726pc, "checkPermissionAndStartScanDevice ble");
        t3();
    }

    public String T0() {
        if (this.X) {
            QsMasterResult qsMasterResult = this.Z;
            if (!(qsMasterResult == null || qsMasterResult.getWireless() == null)) {
                return this.Z.getWireless().getPassword();
            }
        } else if (this.K.getPasswordWifiOnBoarding() != null) {
            return this.K.getPasswordWifiOnBoarding();
        }
        return "";
    }

    public void T2(CpeProfileBean cpeProfileBean) {
        c cVar = this.f78736k;
        if (cVar == null) {
            this.C.n(k.a(null, (Throwable) null));
        } else {
            cVar.D(new QsWanParams(cpeProfileBean)).M(new n(this)).O(new o(this)).J0();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:32:0x0107  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x011c  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x012f  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0132  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x013b  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x0141  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x0199  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void T3() {
        /*
            r5 = this;
            com.tplink.tpm5.component.analysis.bean.OnBoardingAnalysisBean r0 = new com.tplink.tpm5.component.analysis.bean.OnBoardingAnalysisBean
            r0.<init>()
            com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria r1 = r5.f78671f
            if (r1 == 0) goto L_0x01a9
            long r1 = java.lang.System.currentTimeMillis()
            long r3 = r5.V1
            long r1 = r1 - r3
            r3 = 1000(0x3e8, double:4.94E-321)
            long r1 = r1 / r3
            r0.setTime(r1)
            com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria r1 = r5.f78671f
            com.tplink.tpm5.component.quicksetup.bean.MeshInfoBean r1 = r1.getMeshInfoBean()
            if (r1 == 0) goto L_0x002b
            com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria r1 = r5.f78671f
            com.tplink.tpm5.component.quicksetup.bean.MeshInfoBean r1 = r1.getMeshInfoBean()
            com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode r1 = r1.getDetectDeviceOnBoardingMode()
            r0.setOperationMode(r1)
        L_0x002b:
            com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria r1 = r5.f78671f
            com.tplink.tpm5.component.quicksetup.bean.MeshInfoBean r1 = r1.getMeshInfoBean()
            if (r1 == 0) goto L_0x0064
            com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria r1 = r5.f78671f
            com.tplink.tpm5.component.quicksetup.bean.MeshInfoBean r1 = r1.getMeshInfoBean()
            com.tplink.tpm5.component.quicksetup.repository.bo.result.QsNegotiationResult r1 = r1.getNegotiationResult()
            if (r1 == 0) goto L_0x0064
            com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria r1 = r5.f78671f
            com.tplink.tpm5.component.quicksetup.bean.MeshInfoBean r1 = r1.getMeshInfoBean()
            com.tplink.tpm5.component.quicksetup.repository.bo.result.QsNegotiationResult r1 = r1.getNegotiationResult()
            com.tplink.tpm5.component.quicksetup.repository.bo.ComponentExtraInfoBean r1 = r1.getExtraInfo()
            if (r1 == 0) goto L_0x0064
            com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria r1 = r5.f78671f
            com.tplink.tpm5.component.quicksetup.bean.MeshInfoBean r1 = r1.getMeshInfoBean()
            com.tplink.tpm5.component.quicksetup.repository.bo.result.QsNegotiationResult r1 = r1.getNegotiationResult()
            com.tplink.tpm5.component.quicksetup.repository.bo.ComponentExtraInfoBean r1 = r1.getExtraInfo()
            java.lang.String r1 = r1.getHardwareVer()
            r0.setHardwareVer(r1)
        L_0x0064:
            com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode.MODE_DSL_MODEM
            com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode r2 = r5.f78733i1
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x0091
            com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria r1 = r5.f78671f
            com.tplink.tpm5.component.quicksetup.repository.bo.QsDslWanBean r1 = r1.getDslWan()
            if (r1 == 0) goto L_0x0091
            com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria r1 = r5.f78671f
            com.tplink.tpm5.component.quicksetup.repository.bo.QsDslWanBean r1 = r1.getDslWan()
            com.tplink.tpm5.component.quicksetup.repository.bo.QsWanBean r1 = r1.getIpv4()
            if (r1 == 0) goto L_0x0091
            com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria r1 = r5.f78671f
            com.tplink.tpm5.component.quicksetup.repository.bo.QsDslWanBean r1 = r1.getDslWan()
            com.tplink.tpm5.component.quicksetup.repository.bo.QsWanBean r1 = r1.getIpv4()
            java.lang.String r1 = r1.getDialType()
            goto L_0x00ad
        L_0x0091:
            com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode.MODE_LTE
            com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode r2 = r5.f78733i1
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x00b1
            com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria r1 = r5.f78671f
            com.tplink.tpm5.component.more.cpe.repository.bo.CpeProfileBean r1 = r1.getCpeWan()
            if (r1 == 0) goto L_0x00b1
            com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria r1 = r5.f78671f
            com.tplink.tpm5.component.more.cpe.repository.bo.CpeProfileBean r1 = r1.getCpeWan()
            java.lang.String r1 = r1.getApnType()
        L_0x00ad:
            r0.setDialType(r1)
            goto L_0x00ff
        L_0x00b1:
            com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria r1 = r5.f78671f
            com.tplink.tpm5.component.quicksetup.repository.bo.QsWanBean r1 = r1.getWanBean()
            if (r1 == 0) goto L_0x00ff
            com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria r1 = r5.f78671f
            com.tplink.tpm5.component.quicksetup.repository.bo.QsWanBean r1 = r1.getWanBean()
            java.lang.String r1 = r1.getDialType()
            java.lang.String r1 = r5.K0(r1)
            r0.setDialType(r1)
            com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria r1 = r5.f78671f
            com.tplink.tpm5.component.quicksetup.repository.bo.QsWanBean r1 = r1.getWanBean()
            com.tplink.tpm5.component.quicksetup.repository.bo.QsWanIPv6Bean r1 = r1.getIpv6()
            if (r1 == 0) goto L_0x00ff
            com.tplink.tpm5.component.analysis.bean.IpInfoAnalysisBean r1 = new com.tplink.tpm5.component.analysis.bean.IpInfoAnalysisBean
            com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria r2 = r5.f78671f
            com.tplink.tpm5.component.quicksetup.repository.bo.QsWanBean r2 = r2.getWanBean()
            com.tplink.tpm5.component.quicksetup.repository.bo.QsWanIPv6Bean r2 = r2.getIpv6()
            java.lang.Boolean r2 = r2.getEnableIpv6()
            com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria r3 = r5.f78671f
            com.tplink.tpm5.component.quicksetup.repository.bo.QsWanBean r3 = r3.getWanBean()
            com.tplink.tpm5.component.quicksetup.repository.bo.QsWanIPv6Bean r3 = r3.getIpv6()
            java.lang.String r3 = r3.getDialType()
            java.lang.String r3 = r5.K0(r3)
            r4 = 0
            r1.<init>(r2, r4, r3)
            r0.setIpInfoAnalysisBean(r1)
        L_0x00ff:
            com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria r1 = r5.f78671f
            com.tplink.tpm5.component.quicksetup.repository.bo.QsVlanBean r1 = r1.getVlanBean()
            if (r1 == 0) goto L_0x0114
            com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria r1 = r5.f78671f
            com.tplink.tpm5.component.quicksetup.repository.bo.QsVlanBean r1 = r1.getVlanBean()
            boolean r1 = r1.isEnable()
            r0.setConfigureIptvVlan(r1)
        L_0x0114:
            com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria r1 = r5.f78671f
            com.tplink.tpm5.component.quicksetup.repository.bo.QsMacCloneBean r1 = r1.getMacCloneBean()
            if (r1 == 0) goto L_0x0129
            com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria r1 = r5.f78671f
            com.tplink.tpm5.component.quicksetup.repository.bo.QsMacCloneBean r1 = r1.getMacCloneBean()
            boolean r1 = r1.isEnable()
            r0.setModifiedMacAddress(r1)
        L_0x0129:
            boolean r1 = r5.A1()
            if (r1 == 0) goto L_0x0132
            java.lang.String r1 = "ISP"
            goto L_0x0134
        L_0x0132:
            java.lang.String r1 = "AP"
        L_0x0134:
            r0.setOnboardingType(r1)
            java.lang.String r1 = r5.f78757y1
            if (r1 != 0) goto L_0x0141
            java.lang.String r1 = "auto"
        L_0x013d:
            r0.setFoundDevice(r1)
            goto L_0x014f
        L_0x0141:
            com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria r1 = r5.f78671f
            com.tplink.tpm5.component.quicksetup.view.ap.entrance.ocr.OcrAnalyzeResult r1 = r1.getOcrAnalyzeResult()
            if (r1 == 0) goto L_0x014c
            java.lang.String r1 = "QRcode"
            goto L_0x013d
        L_0x014c:
            java.lang.String r1 = r5.f78757y1
            goto L_0x013d
        L_0x014f:
            com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria r1 = r5.f78671f
            com.tplink.tpm5.component.quicksetup.repository.bo.result.QsMasterResult r1 = r1.getMasterResult()
            if (r1 == 0) goto L_0x0195
            com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria r1 = r5.f78671f
            com.tplink.tpm5.component.quicksetup.repository.bo.result.QsMasterResult r1 = r1.getMasterResult()
            com.tplink.tpm5.component.quicksetup.repository.bo.QsWirelessBean r1 = r1.getWireless()
            if (r1 == 0) goto L_0x0195
            com.tplink.tpm5.component.analysis.bean.OnBoardingAnalysisBean$WirelessPasswordStrengthAnalysisBean r1 = new com.tplink.tpm5.component.analysis.bean.OnBoardingAnalysisBean$WirelessPasswordStrengthAnalysisBean
            com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria r2 = r5.f78671f
            com.tplink.tpm5.component.quicksetup.repository.bo.result.QsMasterResult r2 = r2.getMasterResult()
            com.tplink.tpm5.component.quicksetup.repository.bo.QsWirelessBean r2 = r2.getWireless()
            java.lang.String r2 = r2.getPassword()
            com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria r3 = r5.f78671f
            com.tplink.tpm5.component.quicksetup.repository.bo.result.QsMasterResult r3 = r3.getMasterResult()
            com.tplink.tpm5.component.quicksetup.repository.bo.QsWirelessBean r3 = r3.getWireless()
            java.lang.String r3 = r3.getPassword6g()
            com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria r4 = r5.f78671f
            com.tplink.tpm5.component.quicksetup.repository.bo.result.QsMasterResult r4 = r4.getMasterResult()
            com.tplink.tpm5.component.quicksetup.repository.bo.QsWirelessBean r4 = r4.getWireless()
            java.lang.String r4 = r4.getPasswordMlo()
            r1.<init>(r2, r3, r4)
            r0.setPasswordStrength(r1)
        L_0x0195:
            com.tplink.libtpnetwork.mesh.context.c r1 = r5.f78739n
            if (r1 == 0) goto L_0x01a9
            java.lang.String r1 = r1.r()
            r0.setDeviceModel(r1)
            com.tplink.libtpnetwork.mesh.context.c r1 = r5.f78739n
            java.lang.String r1 = r1.l()
            r0.setSoftwareVer(r1)
        L_0x01a9:
            sk.c r1 = sk.c.k()
            com.google.gson.Gson r2 = rd.b.a()
            java.lang.String r0 = r2.z(r0)
            java.lang.String r2 = "CategoryOnboardingOpt"
            java.lang.String r3 = "ActionConfigureComplete"
            r1.v(r2, r3, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.quicksetup.viewmodel.common.t0.T3():void");
    }

    public String U0() {
        if (this.X) {
            QsMasterResult qsMasterResult = this.Z;
            if (!(qsMasterResult == null || qsMasterResult.getWireless() == null)) {
                return this.Z.getWireless().getSsid();
            }
        } else if (this.K.getSsidWifiOnBoarding() != null) {
            return this.K.getSsidWifiOnBoarding();
        }
        return "";
    }

    public void U2(InternetBean internetBean) {
        if (internetBean.getDslWan() != null) {
            this.K.setDefaultIspInfo(internetBean.getDslWan().getIsp());
        }
    }

    public void U3(String str) {
        if (h1() && this.K != null) {
            OnBoardingErrorAnalysisBean onBoardingErrorAnalysisBean = new OnBoardingErrorAnalysisBean(str);
            String str2 = "";
            onBoardingErrorAnalysisBean.setDeviceModel(this.K.getDetectDeviceModel() == null ? str2 : this.K.getDetectDeviceModel().getModel());
            if (!(this.K.getNegotiationResult() == null || this.K.getExtraInfoBean() == null)) {
                str2 = this.K.getExtraInfoBean().getHardwareVer();
            }
            onBoardingErrorAnalysisBean.setHardwareVer(str2);
            sk.c.k().v(a.b.f59285h1, a.C0470a.J5, rd.b.a().z(onBoardingErrorAnalysisBean));
        }
    }

    public void V() {
        td.a.e(f78726pc, "closeBleConnect");
        com.tplink.libtpnetwork.mesh.context.c cVar = this.f78740o;
        if (cVar != null) {
            ((s1) t.a(cVar, s1.class)).X();
            t.b(this.f78740o);
            this.f78740o = null;
        }
    }

    public void V2(int i10) {
        this.f78754x1 = i10;
    }

    public void V3(MeshOnboardingCriteria meshOnboardingCriteria) {
        OnBoardingAnalysisBean onBoardingAnalysisBean = new OnBoardingAnalysisBean();
        if (!(this.f78671f == null || meshOnboardingCriteria == null)) {
            onBoardingAnalysisBean.setTime((System.currentTimeMillis() - this.V1) / 1000);
            if (meshOnboardingCriteria.getMeshInfoBean() != null) {
                onBoardingAnalysisBean.setOperationMode(meshOnboardingCriteria.getMeshInfoBean().getDetectDeviceOnBoardingMode());
            }
            if (!(meshOnboardingCriteria.getMeshInfoBean() == null || meshOnboardingCriteria.getMeshInfoBean().getNegotiationResult() == null || meshOnboardingCriteria.getMeshInfoBean().getNegotiationResult().getExtraInfo() == null)) {
                onBoardingAnalysisBean.setHardwareVer(meshOnboardingCriteria.getMeshInfoBean().getNegotiationResult().getExtraInfo().getHardwareVer());
            }
            if (meshOnboardingCriteria.getWanBean() != null) {
                onBoardingAnalysisBean.setDialType(K0(meshOnboardingCriteria.getWanBean().getDialType()));
            }
            if (meshOnboardingCriteria.getVlanBean() != null) {
                onBoardingAnalysisBean.setConfigureIptvVlan(meshOnboardingCriteria.getVlanBean().isEnable());
            }
            if (meshOnboardingCriteria.getMacCloneBean() != null) {
                onBoardingAnalysisBean.setModifiedMacAddress(meshOnboardingCriteria.getMacCloneBean().isEnable());
            }
            onBoardingAnalysisBean.setOnboardingType("ISP");
        }
        sk.c.k().v(a.b.f59268c, a.C0470a.f59077a, rd.b.a().z(onBoardingAnalysisBean));
    }

    public void W2(InternetBean internetBean) {
        if (internetBean.getIpv4() != null) {
            this.K.setMtuSize(internetBean.getIpv4().getMtuSize());
            this.K.setSupportMtuSize(internetBean.getIpv4().getSupportMtuSize());
        }
    }

    public void W3() {
        OnBoardingAnalysisBean onBoardingAnalysisBean = new OnBoardingAnalysisBean();
        if (this.f78671f != null) {
            onBoardingAnalysisBean.setTime((System.currentTimeMillis() - this.V1) / 1000);
            onBoardingAnalysisBean.setOnboardingType("RE");
            onBoardingAnalysisBean.setSpecialDeviceList(this.f78671f.isHasPoeDevice(), this.f78671f.isHasOutdoorDevice());
        }
        sk.c.k().v(a.b.f59268c, a.C0470a.f59077a, rd.b.a().z(onBoardingAnalysisBean));
    }

    public void X2(QsDslWanBean qsDslWanBean) {
        c cVar = this.f78736k;
        if (cVar == null) {
            this.C.n(k.a(null, (Throwable) null));
        } else {
            cVar.D(new QsWanParams(qsDslWanBean)).M(new v(this)).O(new w(this)).J0();
        }
    }

    public void Y(ConfigBackupBean configBackupBean, boolean z10) {
        this.f78737l.C(configBackupBean.getConfigFile(), this.f60392b.d().getAccountId(), configBackupBean.getGroupId()).doOnSubscribe(new p0(this, z10)).subscribe(new q0(this, z10), new r0(this, z10));
    }

    public void Y2(boolean z10) {
        this.Q = z10;
    }

    public EnumOperationMode Z() {
        return this.f78733i1;
    }

    public void Z0() {
        String str;
        SingleLiveEvent<String> singleLiveEvent;
        SingleLiveEvent<String> singleLiveEvent2;
        td.a.e(f78726pc, "handleConnectWifiFailed");
        B3();
        if (this.P) {
            singleLiveEvent2 = this.f78753x;
            str = M4;
        } else {
            boolean z10 = this.X;
            str = j.f75287i;
            if (z10) {
                singleLiveEvent2 = this.f78753x;
            } else {
                if (this.f78731h.G2()) {
                    singleLiveEvent = this.f78753x;
                    str = M5;
                } else if (TextUtils.isEmpty(U0())) {
                    singleLiveEvent = this.f78753x;
                    str = j.f75285g;
                } else {
                    singleLiveEvent = this.f78753x;
                }
                singleLiveEvent.n(str);
                return;
            }
        }
        singleLiveEvent2.n(str);
    }

    public void Z2() {
        this.f78732i.V3();
    }

    public LiveData<String> a0() {
        return this.G;
    }

    public void a1(Throwable th2, boolean z10) {
        Integer l02 = l0(th2);
        if (l02 != null) {
            Y0(l02, z10);
        } else {
            this.H.n(1);
        }
    }

    public void a3(boolean z10) {
        this.f78734i2 = z10;
    }

    public LiveData<List<ConfigBackupBean>> b0() {
        return this.E;
    }

    public void b3(boolean z10) {
        this.f78749v2 = z10;
    }

    public LiveData<k<ConfigBackupSetResult>> c0() {
        return this.F;
    }

    public void c3(boolean z10) {
        this.P = z10;
    }

    public LiveData<Integer> d0() {
        return this.H;
    }

    public void d3(boolean z10) {
        this.E3 = z10;
    }

    public void e0() {
        z<List<ConfigBackupBean>> doOnSubscribe = this.f78738m.V().doOnSubscribe(new p(this));
        f0<List<ConfigBackupBean>> f0Var = this.E;
        Objects.requireNonNull(f0Var);
        doOnSubscribe.subscribe(new g0(f0Var), new q(this));
    }

    public void e3(String str) {
        this.f78755x2 = str;
    }

    public com.tplink.libtpnetwork.mesh.context.c f0() {
        return this.f78740o;
    }

    public void f1(boolean z10, boolean z11) {
        this.I.q(vj.a.b(getApplication(), z10, true, z11));
    }

    public void f3(OnboardingStep onboardingStep) {
        this.f78758y2 = onboardingStep;
    }

    public Integer g0() {
        return this.f78751w2;
    }

    public void g3() {
        if (M1()) {
            this.K.setWifiSock(true);
            this.f78739n = this.f78731h.L2();
            this.K.setSsidWifiOnBoarding(this.f78731h.M2());
        } else {
            this.f78740o = this.f78731h.L2();
        }
        if (B0() != null) {
            this.f78736k = (c) t.a(B0(), c.class);
            this.f78737l = (h) t.a(B0(), h.class);
        }
    }

    public boolean h1() {
        return this.L;
    }

    public void h3(QsMasterResult qsMasterResult) {
        this.Z = qsMasterResult;
    }

    public LiveData<k<QsNegotiationResult>> i0() {
        return this.f78750w;
    }

    public boolean i1() {
        return ((n) com.tplink.apps.network.cloud.c.a(this.f60585c.g(), NbuBillingIntegratedRepository.class)).C0();
    }

    public void i3(boolean z10) {
        this.D.n(Boolean.valueOf(z10));
    }

    public boolean isFirstTimeApplyCameraPermission() {
        return this.f78732i.l3();
    }

    public ConfigBackupSetResult j0() {
        MeshOnboardingCriteria meshOnboardingCriteria = this.f78671f;
        if (meshOnboardingCriteria == null) {
            return null;
        }
        return meshOnboardingCriteria.getConfigBackupBean();
    }

    public boolean j1(QsMasterResult qsMasterResult) {
        OnboardingDeviceModel E0 = E0();
        boolean z10 = P0(qsMasterResult) > 0;
        int z02 = z0(qsMasterResult);
        return E0 != null ? E0.isPureReOnboardingEnable(z10, z02) : z10 || z02 > 2;
    }

    public void j3(QsWanBean qsWanBean, QsVlanBean qsVlanBean, QsMacCloneBean qsMacCloneBean) {
        if (this.f78736k == null) {
            this.C.n(k.a(null, (Throwable) null));
            return;
        }
        QsWanIPv6Bean ipv6 = qsWanBean.getIpv6();
        QsWanBean qsWanBean2 = (QsWanBean) com.tplink.libtputility.serialize.a.a(qsWanBean);
        qsWanBean2.setIpv6((QsWanIPv6Bean) null);
        O3(qsWanBean2);
        this.f78736k.D(new QsWanParams(qsWanBean2, qsVlanBean, qsMacCloneBean, ipv6)).M(new c0(this)).O(new d0(this)).J0();
    }

    public ConfigBackupBean k0() {
        return this.f78748v1;
    }

    public boolean k1() {
        MeshOnboardingCriteria meshOnboardingCriteria = this.f78671f;
        return meshOnboardingCriteria != null && meshOnboardingCriteria.isAppLocalConfigImport();
    }

    public void k3(String str) {
        this.f78729b2 = str;
    }

    public boolean l1(String str) {
        OnboardingDeviceModel fromModel = OnboardingDeviceModel.fromModel(str);
        return Build.VERSION.SDK_INT > 32 && (OnboardingDeviceModel.M5.equals(fromModel) || OnboardingDeviceModel.M9PLUS.equals(fromModel) || OnboardingDeviceModel.P7.equals(fromModel));
    }

    public void l3(boolean z10) {
        this.M3 = z10;
    }

    public int m0() {
        int v02 = this.f60585c.v0();
        this.V2 = v02;
        return v02;
    }

    public boolean m1() {
        return this.S;
    }

    public void m3() {
        this.f78752w3 = true;
    }

    public int n0() {
        return this.f78754x1;
    }

    public void n3(long j10) {
        this.V1 = j10;
    }

    public LiveData<List<d>> o0() {
        return this.I;
    }

    public boolean o1() {
        MeshOnboardingCriteria meshOnboardingCriteria = this.f78671f;
        return (meshOnboardingCriteria == null || meshOnboardingCriteria.getMeshInfoBean() == null || !this.f78671f.getMeshInfoBean().isConfigBackupSupport()) ? false : true;
    }

    public void o3(String str, String str2) {
        this.K.setSsidWifiOnBoarding(str);
        this.K.setPasswordWifiOnBoarding(str2);
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        z3();
        S();
        this.f78731h.clear();
        this.f78745t.e();
        B3();
        C3();
        V();
        A3();
    }

    public LiveData<String> p0() {
        return this.f78753x;
    }

    public boolean p1() {
        MeshOnboardingCriteria meshOnboardingCriteria = this.f78671f;
        return meshOnboardingCriteria != null && meshOnboardingCriteria.isConfigImport();
    }

    public void p3(InternetBean internetBean) {
        if (internetBean.getDslWan() != null) {
            this.K.setUsernameAppendSupported(internetBean.getDslWan().getUsernameAppendSupported());
        }
    }

    public boolean q1() {
        return p1() && j0() != null && Boolean.TRUE.equals(j0().getEnableAutoBackup());
    }

    public void q3() {
        this.X = true;
    }

    public LiveData<Boolean> r0() {
        return this.A;
    }

    public boolean r1() {
        return p1() && j0() != null && Boolean.TRUE.equals(j0().getEnableAutoUpdate());
    }

    public void r3() {
        this.M = true;
    }

    public InternetBean s0() {
        return this.f78728b1;
    }

    public boolean s1() {
        SingleLiveEvent<String> singleLiveEvent;
        String str;
        String str2;
        SingleLiveEvent<String> singleLiveEvent2;
        if (this.M) {
            if (!this.f78731h.Z2()) {
                singleLiveEvent = this.f78753x;
                str = j.f75282d;
            } else if (!K1()) {
                return true;
            } else {
                td.a.e(f78726pc, "isConnectPrepared: isWiFiChanged!!!");
                if (this.P) {
                    singleLiveEvent2 = this.f78753x;
                    str2 = M4;
                } else {
                    singleLiveEvent2 = this.f78753x;
                    str2 = j.f75287i;
                }
                singleLiveEvent2.q(str2);
                return false;
            }
        } else if (this.f78731h.S2()) {
            return true;
        } else {
            singleLiveEvent = this.f78753x;
            str = com.tplink.tpm5.component.onboarding.net.bluetooth.a.f75231d;
        }
        singleLiveEvent.q(str);
        return false;
    }

    public void s3() {
        z3();
        c cVar = this.f78736k;
        if (cVar != null) {
            this.f78728b1 = null;
            this.f78744s = cVar.o(F0(this.f78733i1)).map(new i0(this)).repeatWhen(new n0()).subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
        }
    }

    public void setCameraPermissionApply() {
        this.f78732i.S3();
    }

    public String t0() {
        return this.f78755x2;
    }

    public boolean t1(String str) {
        String K2 = this.f78731h.K2();
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(K2)) {
            return false;
        }
        return str.equals(K2);
    }

    public void t3() {
        z<R> zVar;
        boolean z10 = false;
        this.S = false;
        MeshOnboardingCriteria meshOnboardingCriteria = this.f78671f;
        String str = null;
        String ocrDeviceMac = (meshOnboardingCriteria == null || TextUtils.isEmpty(meshOnboardingCriteria.getOcrDeviceMac())) ? null : this.f78671f.getOcrDeviceMac();
        MeshOnboardingCriteria meshOnboardingCriteria2 = this.f78671f;
        if (meshOnboardingCriteria2 != null && !TextUtils.isEmpty(meshOnboardingCriteria2.getPreScanAddress())) {
            str = this.f78671f.getPreScanAddress();
        }
        MeshOnboardingCriteria meshOnboardingCriteria3 = this.f78671f;
        if (meshOnboardingCriteria3 != null) {
            z10 = meshOnboardingCriteria3.isTlsBleDevice();
        }
        A3();
        V();
        td.a.e(f78726pc, "startBleScanAndConnect");
        if (str == null) {
            zVar = this.f78731h.p3().map(new d(this, ocrDeviceMac)).flatMap(new e(this));
        } else {
            com.tplink.libtpnetwork.mesh.context.c cVar = new com.tplink.libtpnetwork.mesh.context.c(this.f60392b, new GenericNetwork(), str, str);
            zVar = ((s1) t.a(cVar, s1.class)).Q(str, z10).o(z.just(new com.tplink.tpm5.component.quicksetup.bean.b(true, cVar))).doOnSubscribe(new f(this));
        }
        this.f78741p = zVar.timeout(30, TimeUnit.SECONDS).subscribeOn(io.reactivex.schedulers.b.d()).subscribe(new g(this), new h(this));
    }

    public int u0() {
        return OnboardingDeviceModel.fromModelOrDefault(this.f60585c.r()).getCategoryImageResource(this.f60585c.z0());
    }

    public boolean u1() {
        if (!M1()) {
            return false;
        }
        return v1(this.f78731h.K2());
    }

    public void u3() {
        S();
        this.f78735j = this.f78736k.n(J1() ? new QsHeartBeatParams(QsHeartBeatParams.TYPE_TSS) : this.Q ? new QsHeartBeatParams(QsHeartBeatParams.TYPE_AGENT) : null).z0(new z()).J0();
    }

    public QsMasterResult v0() {
        QsMasterResult qsMasterResult = new QsMasterResult();
        qsMasterResult.setGroupId(this.f60585c.x());
        qsMasterResult.setMasterDeviceId(this.f60585c.B());
        qsMasterResult.setDeviceModel(this.f60585c.r());
        qsMasterResult.setDeviceColor(this.f60585c.z0());
        List<Integer> H0 = this.f60585c.H0();
        if (H0 != null && !H0.isEmpty()) {
            qsMasterResult.setOnBoardingVersion(H0.get(H0.size() - 1).intValue());
        }
        List<Integer> G0 = this.f60585c.G0();
        if (G0 != null && !G0.isEmpty()) {
            qsMasterResult.setSupportREModelVersion(G0.get(G0.size() - 1).intValue());
        }
        return qsMasterResult;
    }

    public void v3() {
        com.tplink.libtpwifi.l.s().E();
    }

    public String w0() {
        return this.J;
    }

    public boolean w1() {
        return this.f60585c.q6();
    }

    public String x0() {
        return this.f60585c.j().getHardwareVersion();
    }

    public boolean x1() {
        return this.f78732i.o3().booleanValue();
    }

    public String y0() {
        return this.f60585c.l();
    }

    public boolean y1() {
        return this.f78734i2;
    }

    public void y3(boolean z10) {
        String str = f78726pc;
        td.a.e(str, "startWifiScanAndConnect isWifiSaved: " + z10);
        if (N1(z10)) {
            String K2 = this.f78731h.K2();
            if (!this.X && v1(K2)) {
                td.a.e(str, "startWifiScanAndConnect update default ssid");
                this.K.setWifiSock(true);
                this.K.setSsidWifiOnBoarding(K2);
                this.K.setCurrentBSSID(this.f78731h.J2());
            }
            String U0 = U0();
            if (!TextUtils.isEmpty(U0) && !com.tplink.libtpwifi.d.f57313a.equals(U0)) {
                td.a.e(str, "startWifiScanAndConnect connect target ssid");
                X();
            } else if (v1(K2) || O1() || this.P) {
                td.a.e(str, "startWifiScanAndConnect switch to ssh2 mode");
                this.K.setWifiSock(true);
                this.K.setSsidWifiOnBoarding(K2);
                this.K.setCurrentBSSID(this.f78731h.J2());
                E3();
            } else if (this.f78731h.U2(K2)) {
                td.a.e(str, "startWifiScanAndConnect isFuzzyLocationEnabled");
                this.K.setSsidWifiOnBoarding(f78717fd);
                this.K.setCurrentBSSID(this.f78731h.J2());
                X();
            } else {
                td.a.e(str, "startWifiScanAndConnect scanWifiAndCheckResult");
                x3();
            }
        }
    }

    public int z0(QsMasterResult qsMasterResult) {
        int i10;
        if (qsMasterResult != null) {
            i10 = qsMasterResult.getOnBoardingVersion();
        } else {
            List<Integer> H0 = this.f60585c.H0();
            i10 = (H0 == null || H0.isEmpty()) ? 1 : H0.get(H0.size() - 1).intValue();
        }
        return Math.max(1, i10);
    }

    public boolean z1() {
        return this.f78749v2;
    }

    public void z3() {
        b bVar = this.f78744s;
        if (bVar != null && !bVar.isDisposed()) {
            this.f78744s.dispose();
            this.f78744s = null;
        }
    }
}
