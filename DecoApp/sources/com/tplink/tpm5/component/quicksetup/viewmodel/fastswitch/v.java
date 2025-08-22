package com.tplink.tpm5.component.quicksetup.viewmodel.fastswitch;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.apps.data.tss.model.TssDeviceBean;
import com.tplink.apps.data.tss.model.TssNetworkBean;
import com.tplink.apps.data.tss.model.TssResponse;
import com.tplink.apps.data.tss.utils.TlvUtils;
import com.tplink.apps.extensions.rx.d;
import com.tplink.apps.network.tmp.bean.TMPResult;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.device.params.DeviceTSSV2ProvisioneeNotifyParams;
import com.tplink.cloud.bean.device.result.DeviceTSSV2NotifyListResult;
import com.tplink.cloud.bean.device.result.DeviceTSSV2NotifyResult;
import com.tplink.cloud.repository.f;
import com.tplink.libtpnetwork.exception.AppException;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.global.MeshNetworkManager;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceNicknameType;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumGroupStatus;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode;
import com.tplink.libtpnetwork.mesh.repository.bo.device.TMPDeviceBaseBean;
import com.tplink.libtpnetwork.mesh.repository.bo.device.params.DeviceNickParams;
import com.tplink.libtpnetwork.mesh.repository.bo.device.result.DeviceGatewayResult;
import com.tplink.libtpnetwork.mesh.repository.c0;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent;
import com.tplink.libtpwifi.l;
import com.tplink.tpm5.component.more.workingmode.repository.bo.result.WorkingModeResult;
import com.tplink.tpm5.component.more.workingmode.repository.j;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.component.quicksetup.bean.TssNicknameBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsNickNameBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsReplaceFapDeviceBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsReplaceFapNickNameBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.params.QsReplaceFapParams;
import com.tplink.tpm5.component.quicksetup.repository.bo.result.QsReplaceFapResult;
import com.tplink.tpm5.component.quicksetup.viewmodel.re.k;
import com.tplink.tpm5.component.smart.tss.repository.TssAccountRepository;
import io.reactivex.e0;
import io.reactivex.g;
import io.reactivex.z;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import yf.e;

public class v extends k {
    private static final int E3 = 2000;
    private static final int M3 = 60;
    private static final String O2 = "0";
    private static final int V1 = 10;
    private static final long V2 = 120000;

    /* renamed from: b2  reason: collision with root package name */
    private static final int f78913b2 = 5;

    /* renamed from: i2  reason: collision with root package name */
    private static final int f78914i2 = 3;

    /* renamed from: v2  reason: collision with root package name */
    private static final long f78915v2 = 10000;

    /* renamed from: w2  reason: collision with root package name */
    private static final int f78916w2 = 5;

    /* renamed from: w3  reason: collision with root package name */
    private static final int f78917w3 = 90000;

    /* renamed from: x2  reason: collision with root package name */
    private static final long f78918x2 = 10;

    /* renamed from: y2  reason: collision with root package name */
    private static final int f78919y2 = 3000;
    private int E = 0;
    private final MeshNetworkManager F = ((MeshNetworkManager) f.a(this.f60392b, MeshNetworkManager.class));
    private final TssAccountRepository G = ((TssAccountRepository) f.a(this.f60392b, TssAccountRepository.class));
    private final c0 H = ((c0) t.a(this.f60585c, c0.class));
    private final com.tplink.tpm5.component.quicksetup.repository.c I = ((com.tplink.tpm5.component.quicksetup.repository.c) t.a(this.f60585c, com.tplink.tpm5.component.quicksetup.repository.c.class));
    private final SingleLiveEvent<Boolean> J = new SingleLiveEvent<>();
    private final f0<Boolean> K = new f0<>();
    private final f0<Boolean> L = new f0<>();
    private final f0<Integer> M = new f0<>();
    private final f0<Boolean> P = new f0<>();
    private final SingleLiveEvent<Boolean> Q = new SingleLiveEvent<>();
    private final f0<Integer> S = new f0<>();
    private final io.reactivex.disposables.a W = new io.reactivex.disposables.a();
    private io.reactivex.disposables.b X = null;
    private io.reactivex.disposables.b Y = null;
    private String Z;

    /* renamed from: b1  reason: collision with root package name */
    private TssNicknameBean f78920b1;

    /* renamed from: i1  reason: collision with root package name */
    private TMPDeviceBaseBean f78921i1;

    /* renamed from: v1  reason: collision with root package name */
    private final Set<String> f78922v1 = new HashSet();

    /* renamed from: x1  reason: collision with root package name */
    private final Set<String> f78923x1 = new HashSet();

    /* renamed from: y1  reason: collision with root package name */
    private final Set<String> f78924y1 = new HashSet();

    class a extends d {
        a(int i10, long j10, z zVar) {
            super(i10, j10, zVar);
        }

        /* renamed from: d */
        public boolean test(Throwable th2) {
            return true;
        }
    }

    class b extends com.tplink.apps.extensions.rx.b {
        b(int i10, int i11) {
            super(i10, i11);
        }

        /* renamed from: d */
        public boolean test(Throwable th2) {
            return v.this.isWiFiConnected();
        }
    }

    class c extends com.tplink.apps.extensions.rx.f {
        c(int i10, int i11) {
            super(i10, i11);
        }

        /* renamed from: d */
        public boolean test(Throwable th2) {
            return (th2 instanceof TMPException) && ((TMPException) th2).getErrCode() == 1;
        }
    }

    public v(@NonNull Application application, m0 m0Var, com.tplink.libtpnetwork.mesh.context.c cVar, MeshOnboardingCriteria meshOnboardingCriteria) {
        super(application, m0Var, cVar, meshOnboardingCriteria);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A1(Throwable th2) throws Exception {
        this.K.n(Boolean.valueOf(this.f78924y1.contains(this.Z)));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Long B1(long j10) throws Exception {
        if (this.E != 0) {
            j10 = 0;
        }
        return Long.valueOf(j10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 D1(Long l10) throws Exception {
        return this.H.L();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean E1(List list) throws Exception {
        r1(list);
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 F1(Object obj) throws Exception {
        int i10 = this.E + 1;
        this.E = i10;
        if (i10 < 10) {
            return z.timer(5, TimeUnit.SECONDS);
        }
        throw new AppException(-1, "finish checkEnableSwitchFap");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 G1(z zVar) throws Exception {
        return zVar.flatMap(new j(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H1(Throwable th2) throws Exception {
        if (!(th2 instanceof AppException)) {
            this.L.n(Boolean.FALSE);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean I1(CloudResult cloudResult) throws Exception {
        if (!(cloudResult.getErrorCode() != 0 || cloudResult.getResult() == null || ((DeviceTSSV2NotifyListResult) cloudResult.getResult()).getDeviceList() == null)) {
            for (DeviceTSSV2NotifyResult next : ((DeviceTSSV2NotifyListResult) cloudResult.getResult()).getDeviceList()) {
                if ("0".equals(next.getErrorCode())) {
                    this.f78922v1.add(next.getDeviceId());
                }
            }
        }
        if (x1()) {
            b1();
            return Boolean.TRUE;
        }
        throw new AppException();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J1(Throwable th2) throws Exception {
        this.K.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K1(boolean z10, Throwable th2) throws Exception {
        (z10 ? this.Q : this.P).n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ g L1(boolean z10, Long l10) throws Exception {
        return d1().M(new s(this, z10)).O(new t(this, z10));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M1(boolean z10) throws Exception {
        if (z10) {
            a2();
        } else {
            this.P.n(Boolean.TRUE);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N1(QsReplaceFapResult qsReplaceFapResult) throws Exception {
        this.S.n(Integer.valueOf(qsReplaceFapResult.getWaitingTime()));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O1(DeviceGatewayResult deviceGatewayResult) throws Exception {
        W1();
        this.M.n(Integer.valueOf(deviceGatewayResult.getWaitTime()));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P1(Throwable th2) throws Exception {
        this.M.n(-1);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q1(WorkingModeResult workingModeResult) throws Exception {
        this.Q.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R1(Throwable th2) throws Exception {
        SingleLiveEvent<Boolean> singleLiveEvent;
        Boolean bool;
        if (!(th2 instanceof TMPException) || ((TMPException) th2).getErrCode() != -3301) {
            singleLiveEvent = this.Q;
            bool = Boolean.FALSE;
        } else {
            singleLiveEvent = this.Q;
            bool = Boolean.TRUE;
        }
        singleLiveEvent.n(bool);
    }

    private void W1() {
        yf.b.m().k(new yf.a(e.F, null), 0);
        yf.b.m().k(new yf.a(e.G, null), 0);
        yf.b.m().k(new yf.a(e.H, null), 0);
    }

    private void Y1() {
        io.reactivex.disposables.b bVar = this.X;
        if (bVar != null && !bVar.isDisposed()) {
            this.X.dispose();
            this.X = null;
        }
    }

    private void Z1() {
        io.reactivex.disposables.b bVar = this.Y;
        if (bVar != null && !bVar.isDisposed()) {
            this.Y.dispose();
            this.Y = null;
        }
    }

    private void a2() {
        Z1();
        EnumOperationMode enumOperationMode = EnumOperationMode.MODE_ROUTER;
        MeshOnboardingCriteria meshOnboardingCriteria = this.f78671f;
        if (!(meshOnboardingCriteria == null || meshOnboardingCriteria.getAppOnboardingMode() == enumOperationMode)) {
            enumOperationMode = OnboardingDeviceModel.fromModelOrDefault(this.f78671f.getNewFap().getDeviceModel()).getRecommendOperationMode();
        }
        this.Y = ((j) t.a(this.f60585c, j.class)).P(enumOperationMode).subscribe(new a(this), new l(this));
    }

    private io.reactivex.a d1() {
        return this.F.N2(getApplication(), this.Z).d1().timeout((long) f78918x2, TimeUnit.SECONDS).retryWhen(new b(5, 3000)).ignoreElements();
    }

    @NonNull
    private List<DeviceTSSV2ProvisioneeNotifyParams> e1(@NonNull List<TssDeviceBean> list) {
        ArrayList arrayList = new ArrayList();
        for (TssDeviceBean next : list) {
            List<TssNetworkBean> M2 = this.G.M2(next.getDeviceMac(), "RE", false);
            if (!M2.isEmpty() && !this.f78922v1.contains(next.getDeviceId())) {
                DeviceTSSV2ProvisioneeNotifyParams deviceTSSV2ProvisioneeNotifyParams = new DeviceTSSV2ProvisioneeNotifyParams();
                deviceTSSV2ProvisioneeNotifyParams.setSystemMode("RE");
                deviceTSSV2ProvisioneeNotifyParams.setOwner("True");
                deviceTSSV2ProvisioneeNotifyParams.setDeviceId(next.getDeviceId());
                deviceTSSV2ProvisioneeNotifyParams.setProvisionerDeviceId(M2.get(0).getDeviceId());
                String str = this.Z;
                if (!(str == null || !str.equals(next.getDeviceId()) || this.f78920b1 == null)) {
                    TssResponse tssResponse = new TssResponse();
                    tssResponse.setLocation(this.f78920b1.toString());
                    deviceTSSV2ProvisioneeNotifyParams.setAttributes(TlvUtils.f29430a.a(tssResponse));
                }
                arrayList.add(deviceTSSV2ProvisioneeNotifyParams);
            }
        }
        return arrayList;
    }

    @NonNull
    private List<QsReplaceFapDeviceBean> g1(TssDeviceBean tssDeviceBean, @NonNull List<TssDeviceBean> list) {
        ArrayList arrayList = new ArrayList();
        QsReplaceFapNickNameBean qsReplaceFapNickNameBean = new QsReplaceFapNickNameBean(this.f78920b1.getNickname(), xd.a.a(this.f78920b1.getCustomNickname()));
        for (TssDeviceBean next : list) {
            arrayList.add(new QsReplaceFapDeviceBean(next.getDeviceDisplayMacAddress(), qsReplaceFapNickNameBean, next.getDeviceMac().equals(tssDeviceBean.getDeviceMac())));
        }
        return arrayList;
    }

    private void r1(List<TMPDeviceBaseBean> list) {
        if (this.E >= 9) {
            s1(list);
            return;
        }
        for (TMPDeviceBaseBean next : list) {
            if (this.Z.equals(next.getDeviceId()) && next.isGatewaySupport() && next.getGroupStatus() == EnumGroupStatus.CONNECTED) {
                this.f78921i1 = next;
                this.L.n(Boolean.TRUE);
                throw new AppException(-1, "finish checkEnableSwitchFap");
            }
        }
    }

    private void s1(@NonNull List<TMPDeviceBaseBean> list) {
        TMPDeviceBaseBean tMPDeviceBaseBean;
        f0<Boolean> f0Var;
        Boolean bool;
        Iterator<TMPDeviceBaseBean> it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                tMPDeviceBaseBean = null;
                break;
            }
            tMPDeviceBaseBean = it2.next();
            if (this.Z.equals(tMPDeviceBaseBean.getDeviceId())) {
                break;
            }
        }
        if (tMPDeviceBaseBean == null || tMPDeviceBaseBean.getGroupStatus() != EnumGroupStatus.CONNECTED) {
            f0Var = this.L;
            bool = Boolean.FALSE;
        } else if (tMPDeviceBaseBean.isGatewaySupport()) {
            this.f78921i1 = tMPDeviceBaseBean;
            f0Var = this.L;
            bool = Boolean.TRUE;
        } else {
            this.L.n(null);
            return;
        }
        f0Var.n(bool);
    }

    /* access modifiers changed from: private */
    public void t1(Throwable th2) {
        int i10;
        if (th2 instanceof TMPException) {
            TMPException tMPException = (TMPException) th2;
            if (tMPException.getErrCode() == -1001) {
                this.S.n(-1001);
                return;
            } else if (tMPException.getErrCode() == -1002) {
                if (tMPException.getDetail() != null) {
                    TMPResult tMPResult = (TMPResult) rd.b.a().o(tMPException.getDetail(), new rd.a(TMPResult.class, new Class[]{QsReplaceFapResult.class}, (Type) null));
                    if (!(tMPResult == null || tMPResult.getResult() == null)) {
                        i10 = ((QsReplaceFapResult) tMPResult.getResult()).getWaitingTime();
                        this.S.n(Integer.valueOf(i10));
                        return;
                    }
                }
                i10 = 60;
                this.S.n(Integer.valueOf(i10));
                return;
            }
        }
        this.S.n(-1);
    }

    private void v1(@NonNull List<TssDeviceBean> list) {
        if (this.f78923x1.isEmpty()) {
            for (TssDeviceBean deviceId : list) {
                this.f78923x1.add(deviceId.getDeviceId());
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ z y1(long j10, List list) throws Exception {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            TMPDeviceBaseBean tMPDeviceBaseBean = (TMPDeviceBaseBean) it2.next();
            if (tMPDeviceBaseBean.isGroupConnected() && this.f78923x1.contains(tMPDeviceBaseBean.getDeviceId())) {
                this.f78924y1.add(tMPDeviceBaseBean.getDeviceId());
            }
        }
        if (this.f78924y1.size() != this.f78923x1.size() && System.currentTimeMillis() - j10 <= V2) {
            return z.empty();
        }
        throw new AppException();
    }

    public void S1(List<TssDeviceBean> list) {
        v1(list);
        this.G.X2(e1(list)).map(new k(this)).doOnError(new m(this)).subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
    }

    public void T1(long j10, boolean z10) {
        Y1();
        this.X = z.timer(j10, TimeUnit.SECONDS).flatMapCompletable(new i(this, z10)).N0(io.reactivex.schedulers.b.d()).J0();
    }

    public void U1(TssDeviceBean tssDeviceBean, @NonNull List<TssDeviceBean> list) {
        QsReplaceFapParams qsReplaceFapParams = new QsReplaceFapParams(g1(tssDeviceBean, list), B(true));
        this.W.e();
        this.W.b(this.I.s(qsReplaceFapParams).retryWhen(new c(f78917w3, 2000)).observeOn(io.reactivex.schedulers.b.d()).subscribe(new n(this), new o(this)));
    }

    public void V1() {
        this.J.n(Boolean.TRUE);
    }

    public void X1() {
        this.W.e();
        this.W.b(this.H.M0(this.Z).retryWhen(new a(3, f78915v2, z.just(Boolean.TRUE))).observeOn(io.reactivex.schedulers.b.d()).subscribe(new g(this), new h(this)));
    }

    public void a1(@NonNull Map<String, QsNickNameBean> map) {
        ArrayList<Map.Entry> arrayList = new ArrayList<>(map.entrySet());
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry entry : arrayList) {
            DeviceNickParams deviceNickParams = new DeviceNickParams();
            deviceNickParams.setDeviceId((String) entry.getKey());
            String nickname = ((QsNickNameBean) entry.getValue()).getNickname();
            if ("custom".equals(nickname)) {
                deviceNickParams.setNickname(EnumDeviceNicknameType.CUSTOM);
                deviceNickParams.setCustomNickname(((QsNickNameBean) entry.getValue()).getCustomNickname());
            } else {
                deviceNickParams.setNickname(EnumDeviceNicknameType.fromString(nickname));
            }
            arrayList2.add(deviceNickParams);
        }
        this.H.K0(arrayList2).J0();
    }

    public void b1() {
        this.f78924y1.clear();
        this.W.e();
        this.W.b(this.H.L().map(new p(this, System.currentTimeMillis())).repeatWhen(new q()).doOnError(new r(this)).subscribeOn(io.reactivex.schedulers.b.d()).subscribe());
    }

    public void c1(long j10) {
        this.E = 0;
        this.W.e();
        this.W.b(z.fromCallable(new u(this, j10)).flatMap(new b()).flatMap(new c(this)).filter(new d(this)).repeatWhen(new e(this)).doOnError(new f(this)).subscribeOn(io.reactivex.schedulers.b.d()).subscribe());
    }

    public LiveData<Boolean> f1() {
        return this.K;
    }

    public LiveData<Integer> h1() {
        return this.M;
    }

    public LiveData<Boolean> i1() {
        return this.L;
    }

    public boolean isWiFiConnected() {
        return l.s().A(this.f60585c.u().L());
    }

    public TMPDeviceBaseBean j1() {
        return this.f78921i1;
    }

    public String k1() {
        if (this.f60585c.j() == null) {
            return null;
        }
        return this.f60585c.j().getDeviceNickname();
    }

    public String l1() {
        if (this.f60585c.j() == null) {
            return null;
        }
        return ld.b.H(this.f60585c.j());
    }

    public LiveData<Boolean> m1() {
        return this.Q;
    }

    public LiveData<Boolean> n1() {
        return this.P;
    }

    public LiveData<Integer> o1() {
        return this.S;
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        this.W.e();
        Y1();
        Z1();
    }

    public LiveData<Boolean> p1() {
        return this.J;
    }

    public Set<String> q1() {
        return this.f78924y1;
    }

    public void u1(String str, QsNickNameBean qsNickNameBean) {
        this.Z = str;
        if (qsNickNameBean != null) {
            this.f78920b1 = new TssNicknameBean(qsNickNameBean);
        }
    }

    public boolean w1() {
        return this.f60585c.c3();
    }

    public boolean x1() {
        return this.f78922v1.contains(this.Z);
    }
}
