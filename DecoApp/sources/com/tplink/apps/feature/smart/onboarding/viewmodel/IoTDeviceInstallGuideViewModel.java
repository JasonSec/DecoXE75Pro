package com.tplink.apps.feature.smart.onboarding.viewmodel;

import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import com.tplink.apps.extensions.livedata.SingleLiveEvent2;
import com.tplink.apps.feature.smart.onboarding.bean.AddDeviceType;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingDeviceModel;
import com.tplink.apps.feature.smart.onboarding.bean.IotDeviceScanInfoBean;
import com.tplink.apps.feature.smart.onboarding.bean.d;
import com.tplink.libtpwifi.TPWifiScanReceiver;
import dagger.hilt.android.lifecycle.HiltViewModel;
import io.reactivex.android.schedulers.a;
import io.reactivex.disposables.b;
import io.reactivex.z;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;

@HiltViewModel
public class IoTDeviceInstallGuideViewModel extends IoTOnboardingFlowBaseViewModel {

    /* renamed from: e  reason: collision with root package name */
    private boolean f41922e = false;

    /* renamed from: f  reason: collision with root package name */
    private TPWifiScanReceiver f41923f;

    /* renamed from: g  reason: collision with root package name */
    private b f41924g = null;

    /* renamed from: h  reason: collision with root package name */
    private final SingleLiveEvent2<List<IotDeviceScanInfoBean>> f41925h = new SingleLiveEvent2<>();

    /* renamed from: i  reason: collision with root package name */
    private final SingleLiveEvent2<Void> f41926i = new SingleLiveEvent2<>();

    @Inject
    public IoTDeviceInstallGuideViewModel(m0 m0Var) {
        super(m0Var);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0006, code lost:
        r1 = r0.f41923f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean r(android.content.Context r1) {
        /*
            r0 = this;
            boolean r1 = com.tplink.apps.feature.smart.onboarding.bean.d.g(r1)
            if (r1 == 0) goto L_0x001e
            com.tplink.libtpwifi.TPWifiScanReceiver r1 = r0.f41923f
            if (r1 == 0) goto L_0x001e
            java.util.List r1 = r1.a()
            if (r1 == 0) goto L_0x001e
            com.tplink.libtpwifi.TPWifiScanReceiver r1 = r0.f41923f
            java.util.List r1 = r1.a()
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L_0x001e
            r1 = 1
            goto L_0x001f
        L_0x001e:
            r1 = 0
        L_0x001f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.onboarding.viewmodel.IoTDeviceInstallGuideViewModel.r(android.content.Context):boolean");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w(Context context, Long l10) throws Exception {
        if ((l10.longValue() > 5 && r(context)) || l10.longValue() == 15) {
            this.f41925h.q(d.a(this.f41923f.a(), this.f41997c.getDeviceModel()));
            n();
        }
    }

    public int l(Context context) {
        if (d.e(context)) {
            return 0;
        }
        if (!d.f(context)) {
            return 1;
        }
        return !d.i(context) ? 3 : 2;
    }

    public int m(Context context) {
        if (d.g(context)) {
            return 0;
        }
        return !d.f(context) ? 1 : 2;
    }

    public void n() {
        b bVar = this.f41924g;
        if (bVar != null) {
            bVar.dispose();
        }
    }

    public LiveData<List<IotDeviceScanInfoBean>> o() {
        return this.f41925h;
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        n();
    }

    public LiveData<Void> p() {
        return this.f41926i;
    }

    public void q(Context context) {
        this.f41924g = z.intervalRange(1, 15, 1, 1, TimeUnit.SECONDS).subscribeOn(io.reactivex.schedulers.b.d()).observeOn(a.c()).subscribe(new t0(this, context));
    }

    public void s(Context context) {
        if (this.f41923f == null) {
            this.f41923f = new TPWifiScanReceiver();
            z8.a.i(context.getApplicationContext(), this.f41923f, TPWifiScanReceiver.b());
        }
    }

    public boolean t() {
        return Objects.equals(this.f41997c.getDeviceModel().getAddDeviceType(), AddDeviceType.ADD_TP_LINK_DEVICE_LOCAL) || Objects.equals(this.f41997c.getDeviceModel().getAddDeviceType(), AddDeviceType.ADD_TP_LINK_DEVICE_OLD_FIRMWARE);
    }

    public boolean u() {
        return this.f41922e;
    }

    public boolean v() {
        return Objects.equals(this.f41997c.getDeviceModel().getDeviceBrand(), IoTOnboardingDeviceModel.IoTBrand.TP_LINK);
    }

    public void x(Boolean bool) {
        this.f41922e = bool.booleanValue();
    }

    public void y() {
        this.f41926i.n(null);
    }

    public void z(Context context) {
        if (this.f41923f != null) {
            if (context != null) {
                context.getApplicationContext().unregisterReceiver(this.f41923f);
            }
            this.f41923f = null;
        }
    }
}
