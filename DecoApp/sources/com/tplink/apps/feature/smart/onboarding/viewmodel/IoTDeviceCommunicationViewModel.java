package com.tplink.apps.feature.smart.onboarding.viewmodel;

import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import com.tplink.apps.data.iot.onboarding.model.c;
import com.tplink.apps.data.iot.onboarding.model.i;
import com.tplink.apps.data.iot.onboarding.model.j;
import com.tplink.apps.data.iot.onboarding.model.k;
import com.tplink.apps.data.iot.onboarding.model.o;
import com.tplink.apps.data.iot.onboarding.repository.c0;
import com.tplink.apps.extensions.livedata.SingleLiveEvent2;
import com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType;
import com.tplink.apps.feature.smart.onboarding.bean.IoTDeviceType;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingCriteria;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingDeviceModel;
import com.tplink.apps.feature.smart.onboarding.bean.d;
import com.tplink.apps.network.kasa.base.common.DeviceContext;
import com.tplink.apps.network.kasa.base.devices.common.AccessPointCipherType;
import com.tplink.apps.network.kasa.base.devices.common.AccessPointKeyType;
import com.tplink.apps.network.kasa.base.devices.common.BindCloudRequest;
import com.tplink.apps.network.kasa.base.devices.common.SetWiFiInfoRequest;
import com.tplink.apps.network.kasa.bean.DeviceContextImpl;
import com.tplink.apps.network.tapo.bean.quicksetup.params.DeviceTimeParams;
import com.tplink.apps.network.tapo.bean.quicksetup.params.LoginAccountParams;
import com.tplink.apps.network.tapo.bean.quicksetup.params.QuickSetupExtraInfoParams;
import com.tplink.apps.network.tapo.bean.quicksetup.params.QuickSetupInfoParams;
import com.tplink.apps.network.tapo.bean.quicksetup.params.WirelessInfoParams;
import com.tplink.cloud.context.TCAccountBean;
import dagger.hilt.android.lifecycle.HiltViewModel;
import io.reactivex.disposables.a;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.List;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import k5.b;
import ol.g;

@HiltViewModel
public class IoTDeviceCommunicationViewModel extends IoTOnboardingFlowBaseViewModel {

    /* renamed from: w  reason: collision with root package name */
    public static final String f41876w = "Kasa_Smart Plug_";

    /* renamed from: e  reason: collision with root package name */
    private boolean f41877e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f41878f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f41879g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f41880h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f41881i;

    /* renamed from: j  reason: collision with root package name */
    private Double f41882j;

    /* renamed from: k  reason: collision with root package name */
    private Double f41883k;

    /* renamed from: l  reason: collision with root package name */
    private String f41884l;

    /* renamed from: m  reason: collision with root package name */
    private String f41885m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f41886n;

    /* renamed from: o  reason: collision with root package name */
    private final a f41887o;

    /* renamed from: p  reason: collision with root package name */
    private TCAccountBean f41888p;

    /* renamed from: q  reason: collision with root package name */
    private final SingleLiveEvent2<Boolean> f41889q = new SingleLiveEvent2<>();

    /* renamed from: r  reason: collision with root package name */
    private final SingleLiveEvent2<Boolean> f41890r = new SingleLiveEvent2<>();

    /* renamed from: s  reason: collision with root package name */
    private final SingleLiveEvent2<Void> f41891s = new SingleLiveEvent2<>();

    /* renamed from: t  reason: collision with root package name */
    private final SingleLiveEvent2<Integer> f41892t = new SingleLiveEvent2<>();

    /* renamed from: u  reason: collision with root package name */
    private c0 f41893u;

    /* renamed from: v  reason: collision with root package name */
    private b f41894v;

    @Inject
    public IoTDeviceCommunicationViewModel(m0 m0Var, c0 c0Var, b bVar) {
        super(m0Var);
        this.f41888p = bVar.d();
        this.f41893u = c0Var;
        this.f41894v = bVar;
        this.f41887o = new a();
    }

    private boolean D() {
        if (AddDeviceType.ADD_DEVICE_SMART_DIMMER_KS220.equals(this.f41998d.getAddDeviceType()) || AddDeviceType.ADD_DEVICE_SMART_DIMMER_HS220.equals(this.f41998d.getAddDeviceType()) || AddDeviceType.ADD_DEVICE_SMART_DIMMER_KS230.equals(this.f41998d.getAddDeviceType()) || AddDeviceType.ADD_DEVICE_SMART_PLUG_OUTDOOR.equals(this.f41998d.getAddDeviceType())) {
            return !IoTOnboardingDeviceModel.KP401.equals(this.f41998d);
        }
        return false;
    }

    public static boolean G(Integer num, Integer num2) {
        if (num == null || num2 == null) {
            return false;
        }
        return (num.intValue() == 0 && num2.intValue() == 0) ? false : true;
    }

    private boolean L(DeviceContext deviceContext) {
        String deviceAlias = deviceContext.getDeviceAlias();
        return deviceAlias.length() != 0 && !deviceAlias.toLowerCase().startsWith(this.f41998d.getIotDeviceSSIDPrefix().toLowerCase()) && !deviceAlias.toLowerCase().startsWith("Kasa_Smart Plug_".toLowerCase());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M(i iVar) throws Exception {
        this.f41884l = iVar.d();
        this.f41889q.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 N(k kVar) throws Exception {
        if (V(kVar.f(), this.f41877e)) {
            this.f41892t.n(3);
            return z.empty();
        } else if (U(kVar.f(), this.f41877e)) {
            this.f41892t.n(2);
            return z.empty();
        } else {
            this.f41881i = kVar.g();
            this.f41886n = kVar.h();
            return this.f41893u.o(new j(this.f41997c.getAccessPointSSID(), this.f41997c.getAccessPointEncryptionMode())).doOnNext(new l(this));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O(Throwable th2) throws Exception {
        this.f41889q.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P(c cVar) throws Exception {
        this.f41997c.getDeviceContext().setIsBoundToCloud(Boolean.valueOf(cVar.h()));
        this.f41997c.getDeviceContext().setBoundEmail(cVar.f());
        this.f41885m = cVar.g();
        this.f41889q.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q(Throwable th2) throws Exception {
        this.f41889q.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R(Boolean bool) throws Exception {
        this.f41890r.n(bool);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S(Throwable th2) throws Exception {
        this.f41890r.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T(Context context) throws Exception {
        com.tplink.apps.feature.smart.onboarding.util.b.a(context);
        this.f41890r.n(Boolean.TRUE);
    }

    private boolean U(boolean z10, boolean z11) {
        return !z11 && !z10 && this.f41894v.u() && !this.f41894v.Q();
    }

    private boolean V(boolean z10, boolean z11) {
        return !z11 && z10 && !this.f41894v.u();
    }

    private void Z(Context context) {
        String str;
        QuickSetupInfoParams quickSetupInfoParams = new QuickSetupInfoParams();
        WirelessInfoParams wirelessInfoParams = new WirelessInfoParams();
        wirelessInfoParams.setSsid(this.f41997c.getAccessPointSSID());
        wirelessInfoParams.setPassword(this.f41997c.getAccessPointPassword());
        wirelessInfoParams.setKeyType(this.f41884l);
        quickSetupInfoParams.setWireless(wirelessInfoParams);
        LoginAccountParams loginAccountParams = new LoginAccountParams();
        TCAccountBean tCAccountBean = this.f41888p;
        if (tCAccountBean != null) {
            loginAccountParams.setUsername(tCAccountBean.getCloudUserName());
            str = this.f41888p.getPassword();
        } else {
            str = "";
            loginAccountParams.setUsername(str);
        }
        loginAccountParams.setPassword(str);
        quickSetupInfoParams.setAccount(loginAccountParams);
        quickSetupInfoParams.setTime(x());
        QuickSetupExtraInfoParams quickSetupExtraInfoParams = new QuickSetupExtraInfoParams();
        quickSetupExtraInfoParams.setSpecs(this.f41893u.g());
        quickSetupInfoParams.setExtraInfo(quickSetupExtraInfoParams);
        this.f41887o.b(this.f41893u.n(quickSetupInfoParams).timeout(15, TimeUnit.SECONDS).doFinally(new n(this, context)).subscribe());
    }

    private void s() {
        if (E(this.f41997c.getDeviceContext())) {
            this.f41891s.n(null);
        } else {
            X();
        }
    }

    public LiveData<Integer> A() {
        return this.f41892t;
    }

    public LiveData<Boolean> B() {
        return this.f41890r;
    }

    public void C(IoTOnboardingCriteria ioTOnboardingCriteria) {
        this.f41997c = ioTOnboardingCriteria;
        if (ioTOnboardingCriteria.getDeviceLocationInfo() != null) {
            this.f41882j = ioTOnboardingCriteria.getDeviceLocationInfo().getLatitude();
            this.f41883k = ioTOnboardingCriteria.getDeviceLocationInfo().getLongitude();
        }
        if (this.f41882j == null) {
            this.f41882j = Double.valueOf(0.0d);
        }
        if (this.f41883k == null) {
            this.f41883k = Double.valueOf(0.0d);
        }
        if (!this.f41878f) {
            return;
        }
        if (this.f41877e) {
            this.f41893u.i(ioTOnboardingCriteria.getIotDevice());
            return;
        }
        this.f41893u.k(ioTOnboardingCriteria.getIotDeiceMac(), this.f41879g);
    }

    public boolean E(DeviceContext deviceContext) {
        if (deviceContext.isBoundToCloud() != null && deviceContext.isBoundToCloud().booleanValue()) {
            return true;
        }
        if (this.f41998d.getAddDeviceType().isClassADevice()) {
            List<DeviceContext> childDevices = deviceContext.getChildDevices();
            if (childDevices == null || childDevices.isEmpty()) {
                return L(deviceContext);
            }
            for (DeviceContext L : childDevices) {
                if (L(L)) {
                    return true;
                }
            }
        }
        return L(deviceContext);
    }

    public boolean F() {
        DeviceContextImpl deviceContext = this.f41997c.getDeviceContext();
        return deviceContext.isBoundToCloud() != null && deviceContext.isBoundToCloud().booleanValue();
    }

    public boolean H() {
        return this.f41881i;
    }

    public boolean I() {
        String boundEmail = this.f41997c.getDeviceContext().getBoundEmail();
        if (this.f41997c.getDeviceContext() == null || TextUtils.isEmpty(boundEmail)) {
            return false;
        }
        return this.f41888p.getCloudUserName().equalsIgnoreCase(boundEmail) || this.f41888p.getCloudUserName().equalsIgnoreCase(d.d(boundEmail));
    }

    public boolean J() {
        return this.f41880h;
    }

    public boolean K() {
        return this.f41878f;
    }

    public void W(boolean z10) {
        this.f41880h = z10;
    }

    public void X() {
        BindCloudRequest bindCloudRequest = new BindCloudRequest();
        bindCloudRequest.setUsername(this.f41888p.getCloudUserName());
        bindCloudRequest.setPassword(this.f41888p.getPassword());
        SetWiFiInfoRequest setWiFiInfoRequest = new SetWiFiInfoRequest();
        setWiFiInfoRequest.setSsid(this.f41997c.getAccessPointSSID());
        setWiFiInfoRequest.setPassword(this.f41997c.getAccessPointPassword());
        setWiFiInfoRequest.setKeyType(AccessPointKeyType.fromValue(this.f41885m));
        setWiFiInfoRequest.setCipherType(AccessPointCipherType.NONE);
        this.f41887o.b(this.f41893u.c(this.f41997c.getDeviceContext(), new com.tplink.apps.data.iot.onboarding.model.d(bindCloudRequest, setWiFiInfoRequest)).doOnNext(new o(this)).doOnError(new p(this)).subscribe());
    }

    public void Y(Context context) {
        if (this.f41878f) {
            Z(context);
        } else {
            s();
        }
    }

    public IoTOnboardingCriteria h() {
        return this.f41997c;
    }

    public void j(IoTOnboardingCriteria ioTOnboardingCriteria) {
        super.j(ioTOnboardingCriteria);
        this.f41879g = ioTOnboardingCriteria.getDeviceModel().isKasaDiscoverAndTapoCommunication();
        this.f41878f = ioTOnboardingCriteria.getDeviceModel().isTapoDevice() || this.f41879g;
        this.f41877e = !ioTOnboardingCriteria.getDeviceModel().isBleSupported();
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        t();
        this.f41893u.e();
    }

    public void t() {
        this.f41887o.e();
    }

    public void u() {
        this.f41887o.b(this.f41893u.p(new o(this.f41997c.getDeviceContext(), D(), IoTDeviceType.SMART_BULB == this.f41998d.getAddDeviceType().getIoTDeviceType())).L(new m(this)).J0());
    }

    public List<i5.b> v() {
        return this.f41894v.N();
    }

    public LiveData<Boolean> w() {
        return this.f41889q;
    }

    public DeviceTimeParams x() {
        int doubleValue = (int) (this.f41883k.doubleValue() * 10000.0d);
        int doubleValue2 = (int) (this.f41882j.doubleValue() * 10000.0d);
        TimeZone timeZone = TimeZone.getDefault();
        DeviceTimeParams deviceTimeParams = new DeviceTimeParams(System.currentTimeMillis() / 1000, (timeZone.getRawOffset() / 1000) / 60, timeZone.getID());
        if (this.f41886n && G(Integer.valueOf(doubleValue), Integer.valueOf(doubleValue2))) {
            deviceTimeParams.setLongitude(Integer.valueOf(doubleValue));
            deviceTimeParams.setLatitude(Integer.valueOf(doubleValue2));
        }
        return deviceTimeParams;
    }

    public LiveData<Void> y() {
        return this.f41891s;
    }

    public void z() {
        g gVar;
        z<c> zVar;
        if (this.f41878f) {
            zVar = this.f41893u.d().flatMap(new q(this));
            gVar = new r(this);
        } else {
            zVar = this.f41893u.a(this.f41997c.getDeviceContext(), this.f41997c.getAccessPointSSID(), this.f41997c.getAccessPointEncryptionMode()).doOnNext(new s(this));
            gVar = new t(this);
        }
        zVar.doOnError(gVar).subscribe();
    }
}
