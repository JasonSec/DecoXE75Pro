package com.tplink.apps.feature.smart.onboarding.viewmodel;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import androidx.lifecycle.CoroutineLiveDataKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import com.tplink.apps.data.iot.onboarding.model.e;
import com.tplink.apps.data.iot.onboarding.repository.c0;
import com.tplink.apps.extensions.livedata.SingleLiveEvent2;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingCriteria;
import com.tplink.apps.feature.smart.onboarding.bean.d;
import com.tplink.apps.network.kasa.base.common.DeviceContext;
import com.tplink.apps.network.kasa.base.common.DeviceType;
import com.tplink.apps.network.kasa.bean.DeviceContextImpl;
import com.tplink.apps.network.kasa.bean.DeviceLocationInfo;
import com.tplink.apps.network.kasa.util.f;
import com.tplink.apps.network.tapo.TPIoTDeviceContext;
import com.tplink.libtpwifi.l;
import com.tplink.tpble.z;
import dagger.hilt.android.lifecycle.HiltViewModel;
import io.reactivex.disposables.a;
import io.reactivex.subjects.PublishSubject;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import k5.b;
import ol.g;

@HiltViewModel
public class IoTDeviceConnectViewModel extends IoTOnboardingFlowBaseViewModel {

    /* renamed from: t  reason: collision with root package name */
    private static final String f41895t = "IoTDeviceConnectViewModel";

    /* renamed from: u  reason: collision with root package name */
    public static final String f41896u = "Kasa_Smart Plug_";

    /* renamed from: v  reason: collision with root package name */
    private static final int f41897v = 120;

    /* renamed from: e  reason: collision with root package name */
    private final z f41898e;

    /* renamed from: f  reason: collision with root package name */
    private final a f41899f = new a();

    /* renamed from: g  reason: collision with root package name */
    private String f41900g;

    /* renamed from: h  reason: collision with root package name */
    private String f41901h;

    /* renamed from: i  reason: collision with root package name */
    private TPIoTDeviceContext f41902i;

    /* renamed from: j  reason: collision with root package name */
    private DeviceContextImpl f41903j;

    /* renamed from: k  reason: collision with root package name */
    private DeviceLocationInfo f41904k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f41905l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f41906m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f41907n;

    /* renamed from: o  reason: collision with root package name */
    private final SingleLiveEvent2<Integer> f41908o = new SingleLiveEvent2<>();

    /* renamed from: p  reason: collision with root package name */
    private final SingleLiveEvent2<Boolean> f41909p = new SingleLiveEvent2<>();

    /* renamed from: q  reason: collision with root package name */
    private final PublishSubject<Boolean> f41910q = PublishSubject.l();

    /* renamed from: r  reason: collision with root package name */
    private c0 f41911r;

    /* renamed from: s  reason: collision with root package name */
    private b f41912s;

    @Inject
    public IoTDeviceConnectViewModel(m0 m0Var, c0 c0Var, b bVar) {
        super(m0Var);
        this.f41911r = c0Var;
        this.f41912s = bVar;
        this.f41898e = z.d();
    }

    private int A(TPIoTDeviceContext tPIoTDeviceContext) {
        if (tPIoTDeviceContext == null || !tPIoTDeviceContext.isFactoryDefault()) {
            return 1;
        }
        String deviceEncryptType = tPIoTDeviceContext.getDeviceEncryptType();
        if (c0(deviceEncryptType)) {
            return 3;
        }
        if (e0(deviceEncryptType)) {
            return 2;
        }
        this.f41911r.i(tPIoTDeviceContext);
        return 0;
    }

    private void J(Context context) {
        f.h().g(CoroutineLiveDataKt.f11872a, d.f(context)).doOnNext(new g0(this)).subscribe();
    }

    private boolean O(DeviceContext deviceContext) {
        String deviceAlias = deviceContext.getDeviceAlias();
        return deviceAlias.length() != 0 && !deviceAlias.toLowerCase().startsWith(this.f41998d.getIotDeviceSSIDPrefix().toLowerCase()) && !deviceAlias.toLowerCase().startsWith("Kasa_Smart Plug_".toLowerCase());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P(DeviceLocationInfo deviceLocationInfo) throws Exception {
        if (deviceLocationInfo != null && deviceLocationInfo.getLatitude() != null && deviceLocationInfo.getLongitude() != null) {
            this.f41904k = deviceLocationInfo;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R(Boolean bool) throws Exception {
        o0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S(Boolean bool) throws Exception {
        if (this.f41905l) {
            n0();
        } else {
            l0();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T(com.tplink.apps.data.iot.onboarding.model.b bVar) throws Exception {
        td.a.l(f41895t, "kasa statSearDeviceByWifi success :" + bVar.f());
        this.f41900g = bVar.f();
        DeviceContextImpl deviceContextImpl = (DeviceContextImpl) bVar.e();
        this.f41903j = deviceContextImpl;
        this.f41908o.n(Integer.valueOf(w(deviceContextImpl)));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U(Throwable th2) throws Exception {
        td.a.h(f41895t, th2, "kasa statSearDeviceByWifi error", new Object[0]);
        this.f41908o.n(1);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V(k kVar) throws Exception {
        SingleLiveEvent2<Integer> singleLiveEvent2;
        int i10;
        if (!kVar.j() || kVar.c() == null) {
            singleLiveEvent2 = this.f41908o;
            i10 = 1;
        } else {
            this.f41902i = (TPIoTDeviceContext) kVar.c();
            this.f41900g = ((TPIoTDeviceContext) kVar.c()).getMac();
            int A = A(this.f41902i);
            td.a.l(f41895t, "sendTDPBroadcastInner:enableQSTransportResult:" + true + " tdpConnectResult.isConnected()：" + kVar.j());
            singleLiveEvent2 = this.f41908o;
            i10 = Integer.valueOf(A);
        }
        singleLiveEvent2.n(i10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W(Throwable th2) throws Exception {
        td.a.g(f41895t, "sendTDPBroadcastInner exception:" + th2);
        this.f41908o.n(1);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X(com.tplink.apps.data.iot.onboarding.model.b bVar) throws Exception {
        td.a.l(f41895t, "kasa statSearDeviceByBle success :" + bVar.f());
        this.f41900g = bVar.f();
        this.f41903j = (DeviceContextImpl) bVar.e();
        this.f41909p.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y(Throwable th2) throws Exception {
        td.a.h(f41895t, th2, "kasa statSearDeviceByBle error", new Object[0]);
        this.f41909p.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z(com.tplink.apps.data.iot.onboarding.model.b bVar) throws Exception {
        td.a.l(f41895t, "tapo statSearDeviceByBle success :" + bVar.f());
        this.f41900g = bVar.f();
        this.f41909p.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a0(Throwable th2) throws Exception {
        td.a.h(f41895t, th2, "tapo statSearDeviceByBle error", new Object[0]);
        this.f41909p.n(Boolean.FALSE);
    }

    private boolean b0(boolean z10) {
        return z10 && !this.f41912s.t();
    }

    private boolean c0(String str) {
        return str.equals("KLAP") && !this.f41912s.u();
    }

    private boolean d0(boolean z10) {
        return !z10 && this.f41912s.t() && !this.f41912s.y();
    }

    private boolean e0(String str) {
        return !str.equals("KLAP") && this.f41912s.u() && !this.f41912s.Q();
    }

    private void g0(DeviceContext deviceContext) {
        if (this.f41998d.getAddDeviceType().isClassADevice() && K(deviceContext)) {
            ((DeviceContextImpl) deviceContext).setDeviceAlias("MY_" + this.f41998d.getAddDeviceType().getIoTDeviceType().getValue());
        }
    }

    private void l0() {
        this.f41911r.l(new e(this.f41998d.getAddDeviceType().getIoTDeviceType().getOriginalDeviceType(), this.f41998d.getAddDeviceType().isClassADevice(), this.f41998d.getIotDeviceSSIDPrefix().toLowerCase(), this.f41998d.getAddDeviceType().getIoTDeviceType().getValue())).subscribe(new y(this), new z(this));
    }

    private io.reactivex.z<k<TPIoTDeviceContext>> m0() {
        return this.f41911r.j(this.f41997c.getIotDeviceSSid(), this.f41998d.getAddDeviceType().getIoTDeviceType().getOriginalDeviceType());
    }

    private void n0() {
        this.f41899f.b(m0().doOnNext(new e0(this)).doOnError(new f0(this)).subscribe());
    }

    private void o0() {
        a aVar;
        io.reactivex.z<com.tplink.apps.data.iot.onboarding.model.b> m10;
        g xVar;
        g a0Var;
        td.a.l(f41895t, "statSearDeviceByBle");
        if (this.f41905l || this.f41906m) {
            com.tplink.apps.data.iot.onboarding.model.a aVar2 = new com.tplink.apps.data.iot.onboarding.model.a(true, this.f41906m ? "00008926-0000-1000-8000-00805f9b34fb" : "00008641-0000-1000-8000-00805f9b34fb", this.f41998d.getAddDeviceType().getIoTDeviceType().getOriginalDeviceType(), this.f41998d.getAddDeviceType().getIoTDeviceType().getValue(), this.f41998d.getAddDeviceType().isClassADevice(), this.f41998d.getIotDeviceSSIDPrefix().toLowerCase());
            aVar = this.f41899f;
            m10 = this.f41911r.m(aVar2);
            xVar = new x(this);
            a0Var = new a0(this);
        } else {
            com.tplink.apps.data.iot.onboarding.model.a aVar3 = new com.tplink.apps.data.iot.onboarding.model.a(false, "00008926-0000-1000-8000-00805f9b34fb", this.f41998d.getAddDeviceType().getIoTDeviceType().getOriginalDeviceType(), this.f41998d.getAddDeviceType().getIoTDeviceType().getValue(), this.f41998d.getAddDeviceType().isClassADevice(), this.f41998d.getIotDeviceSSIDPrefix().toLowerCase());
            aVar = this.f41899f;
            m10 = this.f41911r.m(aVar3);
            xVar = new b0(this);
            a0Var = new c0(this);
        }
        aVar.b(m10.subscribe(xVar, a0Var));
    }

    private int w(DeviceContextImpl deviceContextImpl) {
        if (deviceContextImpl == null) {
            return 1;
        }
        boolean booleanValue = deviceContextImpl.getKlap().booleanValue();
        if (b0(booleanValue)) {
            return 3;
        }
        return d0(booleanValue) ? 5 : 0;
    }

    private boolean z(DeviceContext deviceContext) {
        return DeviceType.getDeviceTypeFrom(deviceContext).getValue().equals(this.f41998d.getAddDeviceType().getIoTDeviceType().getValue());
    }

    public LiveData<Boolean> B() {
        return this.f41909p;
    }

    public DeviceContextImpl C() {
        return this.f41903j;
    }

    public DeviceLocationInfo D() {
        return this.f41904k;
    }

    public TPIoTDeviceContext E() {
        return this.f41902i;
    }

    public String F() {
        return this.f41900g;
    }

    public String G() {
        return this.f41901h;
    }

    public LiveData<Integer> H() {
        return this.f41908o;
    }

    public void I(IoTOnboardingCriteria ioTOnboardingCriteria, Context context) {
        J(context);
        this.f41900g = null;
        this.f41902i = null;
        this.f41903j = null;
        this.f41901h = ioTOnboardingCriteria.getIotDeviceSSid();
    }

    public boolean K(DeviceContext deviceContext) {
        if (deviceContext.isBoundToCloud() != null && deviceContext.isBoundToCloud().booleanValue()) {
            return true;
        }
        if (this.f41998d.getAddDeviceType().isClassADevice()) {
            List<DeviceContext> childDevices = deviceContext.getChildDevices();
            if (childDevices == null || childDevices.isEmpty()) {
                return O(deviceContext);
            }
            for (DeviceContext O : childDevices) {
                if (O(O)) {
                    return true;
                }
            }
        }
        return O(deviceContext);
    }

    public boolean L() {
        return this.f41906m;
    }

    public boolean M() {
        Locale locale = Locale.getDefault();
        return "ko".equalsIgnoreCase(locale.getLanguage()) || "KR".equalsIgnoreCase(locale.getCountry());
    }

    public boolean N() {
        return this.f41905l;
    }

    public void f0(String str, String str2, String str3) {
        if (Build.VERSION.SDK_INT < 29) {
            l.s().i(str, str2, str3);
        }
    }

    public io.reactivex.z<Boolean> h0(boolean z10, Context context) {
        if (z10) {
            com.tplink.apps.feature.smart.onboarding.util.b.a(context);
        }
        return io.reactivex.z.timer(6, TimeUnit.SECONDS).observeOn(io.reactivex.android.schedulers.a.c()).map(new d0());
    }

    public void i0(Context context) {
        h0(false, context).doOnNext(new h0(this)).subscribe();
    }

    public void j(IoTOnboardingCriteria ioTOnboardingCriteria) {
        super.j(ioTOnboardingCriteria);
        this.f41905l = ioTOnboardingCriteria.getDeviceModel().isTapoDevice();
        this.f41906m = ioTOnboardingCriteria.getDeviceModel().isKasaDiscoverAndTapoCommunication();
        this.f41907n = !ioTOnboardingCriteria.getDeviceModel().isBleSupported();
    }

    public void j0(Context context) {
        h0(true, context).doOnNext(new i0(this)).subscribe();
    }

    public void k0(DeviceContext deviceContext) {
        this.f41900g = deviceContext.getDeviceAddress();
        this.f41903j = (DeviceContextImpl) deviceContext;
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        x();
        this.f41911r.h();
    }

    public void x() {
        this.f41899f.e();
    }

    public void y(String str, String str2, String str3) {
        boolean equals = TextUtils.equals("\"" + str + "\"", l.s().t());
        if (Build.VERSION.SDK_INT < 29 || !equals) {
            l.s().i(str, str2, str3);
        }
    }
}
