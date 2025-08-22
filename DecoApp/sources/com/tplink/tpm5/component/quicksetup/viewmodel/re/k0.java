package com.tplink.tpm5.component.quicksetup.viewmodel.re;

import android.app.Application;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.repository.s1;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent2;
import com.tplink.tmp.exception.TPGeneralNetworkException;
import com.tplink.tmp.transport.ble.BLETransportLayerException;
import com.tplink.tpble.BLEStateReceiver;
import com.tplink.tpble.b0;
import com.tplink.tpble.c0;
import com.tplink.tpble.u;
import com.tplink.tpble.z;
import com.tplink.tpm5.component.more.wireless.repository.MeshWirelessRepository;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessHostBean;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.component.quicksetup.repository.bo.params.QsModeParams;
import com.tplink.tpm5.component.quicksetup.repository.bo.result.QsMasterResult;
import com.tplink.tpm5.component.quicksetup.repository.bo.result.QsNegotiationResult;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import io.reactivex.disposables.b;
import io.reactivex.e0;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class k0 extends com.tplink.tpm5.component.quicksetup.viewmodel.common.a {

    /* renamed from: y  reason: collision with root package name */
    private static final int f78996y = 23;

    /* renamed from: z  reason: collision with root package name */
    private static final long f78997z = 2000;

    /* renamed from: g  reason: collision with root package name */
    private int f78998g;

    /* renamed from: h  reason: collision with root package name */
    private int f78999h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f79000i;

    /* renamed from: j  reason: collision with root package name */
    private QsMasterResult f79001j;

    /* renamed from: k  reason: collision with root package name */
    private c f79002k;

    /* renamed from: l  reason: collision with root package name */
    private OnboardingDeviceModel f79003l;

    /* renamed from: m  reason: collision with root package name */
    private b f79004m;

    /* renamed from: n  reason: collision with root package name */
    private b f79005n;

    /* renamed from: o  reason: collision with root package name */
    private BLEStateReceiver f79006o;

    /* renamed from: p  reason: collision with root package name */
    private com.tplink.tpm5.component.quicksetup.repository.c f79007p;

    /* renamed from: q  reason: collision with root package name */
    private final z f79008q = z.d();

    /* renamed from: r  reason: collision with root package name */
    private final MeshWirelessRepository f79009r = ((MeshWirelessRepository) t.a(this.f60585c, MeshWirelessRepository.class));

    /* renamed from: s  reason: collision with root package name */
    private final com.tplink.tpm5.component.quicksetup.repository.c f79010s = ((com.tplink.tpm5.component.quicksetup.repository.c) t.a(this.f60585c, com.tplink.tpm5.component.quicksetup.repository.c.class));

    /* renamed from: t  reason: collision with root package name */
    private final SingleLiveEvent2<Void> f79011t = new SingleLiveEvent2<>();
    /* access modifiers changed from: private */

    /* renamed from: u  reason: collision with root package name */
    public final SingleLiveEvent2<Void> f79012u = new SingleLiveEvent2<>();

    /* renamed from: v  reason: collision with root package name */
    private final SingleLiveEvent2<Integer> f79013v = new SingleLiveEvent2<>();

    /* renamed from: w  reason: collision with root package name */
    private final SingleLiveEvent2<com.tplink.tpm5.component.quicksetup.bean.b> f79014w = new SingleLiveEvent2<>();

    /* renamed from: x  reason: collision with root package name */
    private final SingleLiveEvent2<k<QsNegotiationResult>> f79015x = new SingleLiveEvent2<>();

    class a implements b0 {
        a() {
        }

        public void a() {
        }

        public void b() {
            k0.this.l();
            k0.this.f79012u.n(null);
        }
    }

    public k0(@NonNull Application application, m0 m0Var, c cVar, MeshOnboardingCriteria meshOnboardingCriteria) {
        super(application, m0Var, cVar, meshOnboardingCriteria);
    }

    private void D() {
        if (this.f79006o == null) {
            BLEStateReceiver bLEStateReceiver = new BLEStateReceiver();
            this.f79006o = bLEStateReceiver;
            bLEStateReceiver.b(new a());
            ExtensionsKt.T(getApplication(), this.f79006o, BLEStateReceiver.a());
        }
    }

    private boolean F() {
        return Build.VERSION.SDK_INT >= 31;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 L(String str) throws Exception {
        if (TextUtils.isEmpty(str)) {
            return io.reactivex.z.just(new com.tplink.tpm5.component.quicksetup.bean.b((int) BLETransportLayerException.ERR_TRANSPORT_PARAMS_BLE_DEVICE_ADDRESS_EMPTY, (c) null));
        }
        this.f79008q.k();
        c cVar = new c(this.f60392b, new GenericNetwork(), str, str);
        return ((s1) t.a(cVar, s1.class)).Q(str, false).o(io.reactivex.z.just(new com.tplink.tpm5.component.quicksetup.bean.b(true, cVar)));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N(QsNegotiationResult qsNegotiationResult) throws Exception {
        this.f79015x.n(k.m(qsNegotiationResult));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O(Throwable th2) throws Exception {
        this.f79015x.n(k.a(null, th2));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P(com.tplink.tpm5.component.quicksetup.bean.b bVar) throws Exception {
        if (bVar.c() && bVar.a() != null) {
            this.f79002k = bVar.a();
            this.f79007p = (com.tplink.tpm5.component.quicksetup.repository.c) t.a(bVar.a(), com.tplink.tpm5.component.quicksetup.repository.c.class);
        }
        this.f79014w.n(bVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q(Throwable th2) throws Exception {
        this.f79014w.n(new com.tplink.tpm5.component.quicksetup.bean.b(-1, (c) null));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R(Long l10) throws Exception {
        if (this.f79000i) {
            w();
        } else {
            V();
        }
    }

    @RequiresApi(api = 31)
    private boolean m() {
        return (ContextCompat.checkSelfPermission(getApplication(), "android.permission.BLUETOOTH_SCAN") == 0 && ContextCompat.checkSelfPermission(getApplication(), "android.permission.BLUETOOTH_CONNECT") == 0) ? false : true;
    }

    private int p() {
        int i10;
        QsMasterResult qsMasterResult = this.f79001j;
        if (qsMasterResult != null) {
            i10 = qsMasterResult.getOnBoardingVersion();
        } else {
            List<Integer> H0 = this.f60585c.H0();
            i10 = (H0 == null || H0.isEmpty()) ? 1 : H0.get(H0.size() - 1).intValue();
        }
        return Math.max(1, i10);
    }

    public OnboardingDeviceModel A() {
        return this.f79003l;
    }

    public int B() {
        return this.f78999h;
    }

    public void C() {
        this.f79000i = true;
        this.f79011t.n(null);
    }

    public void E(QsMasterResult qsMasterResult) {
        this.f79001j = qsMasterResult;
        int p10 = p();
        this.f78998g = p10;
        this.f79000i = p10 >= 2;
    }

    public boolean G(Throwable th2) {
        return this.f79000i && (th2 instanceof TPGeneralNetworkException) && ((TPGeneralNetworkException) th2).isConnectionException();
    }

    public boolean H() {
        MeshOnboardingCriteria meshOnboardingCriteria = this.f78671f;
        return meshOnboardingCriteria != null && meshOnboardingCriteria.isFastSwitchSetup();
    }

    public boolean I() {
        QsMasterResult qsMasterResult = this.f79001j;
        return qsMasterResult != null ? "online".equals(qsMasterResult.getInetStatus()) : this.f60585c.q6();
    }

    public boolean J() {
        return this.f79000i;
    }

    public boolean K() {
        return this.f60585c.e9() && "band24_off".equals(this.f60585c.J0());
    }

    public void S(OnboardingDeviceModel onboardingDeviceModel) {
        this.f79003l = onboardingDeviceModel;
    }

    public void T(int i10) {
        this.f78999h = i10;
    }

    public void U(boolean z10) {
        this.f79000i = z10;
    }

    public void V() {
        SingleLiveEvent2<Integer> singleLiveEvent2;
        int i10;
        if (F() && m()) {
            singleLiveEvent2 = this.f79013v;
            i10 = 4;
        } else if (!c0.c(getApplication())) {
            singleLiveEvent2 = this.f79013v;
            i10 = 1;
        } else if (!c0.d(getApplication())) {
            singleLiveEvent2 = this.f79013v;
            i10 = 2;
        } else if (n()) {
            singleLiveEvent2 = this.f79013v;
            i10 = 3;
        } else {
            W();
            return;
        }
        singleLiveEvent2.n(Integer.valueOf(i10));
    }

    public void W() {
        D();
        this.f79004m = k(getApplication()).observeOn(io.reactivex.android.schedulers.a.c()).doOnNext(new d0(this)).doOnError(new e0(this)).subscribe();
    }

    public void X() {
        Y(f78997z);
    }

    public void Y(long j10) {
        this.f79005n = io.reactivex.z.timer(j10, TimeUnit.MILLISECONDS).doOnNext(new j0(this)).subscribe();
    }

    public void Z() {
        if (this.f79006o != null) {
            getApplication().unregisterReceiver(this.f79006o);
            this.f79006o = null;
        }
    }

    public io.reactivex.z<com.tplink.tpm5.component.quicksetup.bean.b> k(Application application) {
        return this.f79008q.h(application, new u(s1.f56712i)).observeOn(io.reactivex.android.schedulers.a.c()).flatMap(new i0(this));
    }

    public void l() {
        b bVar = this.f79004m;
        if (bVar != null) {
            bVar.dispose();
            this.f79004m = null;
        }
    }

    public boolean n() {
        return (ContextCompat.checkSelfPermission(getApplication(), "android.permission.ACCESS_COARSE_LOCATION") == 0 && ContextCompat.checkSelfPermission(getApplication(), "android.permission.ACCESS_FINE_LOCATION") == 0) ? false : true;
    }

    public void o() {
        c cVar = this.f79002k;
        if (cVar != null) {
            ((s1) t.a(cVar, s1.class)).X();
            t.b(this.f79002k);
            this.f79002k = null;
        }
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        l();
        b bVar = this.f79005n;
        if (bVar != null && !bVar.isDisposed()) {
            this.f79005n.dispose();
            this.f79005n = null;
        }
    }

    public LiveData<Void> q() {
        return this.f79012u;
    }

    public c r() {
        return this.f79002k;
    }

    public LiveData<Integer> s() {
        return this.f79013v;
    }

    public LiveData<com.tplink.tpm5.component.quicksetup.bean.b> t() {
        return this.f79014w;
    }

    public LiveData<Void> u() {
        return this.f79011t;
    }

    public LiveData<k<QsNegotiationResult>> v() {
        return this.f79015x;
    }

    public void w() {
        com.tplink.tpm5.component.quicksetup.repository.c cVar = this.f79000i ? this.f79010s : this.f79007p;
        if (cVar == null) {
            this.f79015x.n(k.a(null, (Throwable) null));
        } else {
            cVar.r((QsModeParams) null).doOnSubscribe(new f0(cVar)).doOnNext(new g0(this)).doOnError(new h0(this)).subscribe();
        }
    }

    public String x() {
        WirelessHostBean l02 = this.f79009r.l0(MeshWirelessRepository.f70962i);
        return l02 == null ? "" : l02.getPassword();
    }

    public String y() {
        WirelessHostBean l02 = this.f79009r.l0(MeshWirelessRepository.f70962i);
        return l02 == null ? this.f60585c.u().L() : l02.getSsid();
    }

    public int z() {
        return this.f78998g;
    }
}
