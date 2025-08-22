package com.tplink.apps.feature.smart.onboarding.viewmodel;

import android.content.Context;
import android.net.wifi.ScanResult;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import com.tplink.apps.data.iot.onboarding.repository.c0;
import com.tplink.apps.extensions.livedata.SingleLiveEvent;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingCriteria;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingDeviceModel;
import com.tplink.apps.feature.smart.onboarding.bean.IotDeviceScanInfoBean;
import com.tplink.apps.feature.smart.onboarding.bean.d;
import com.tplink.libtpwifi.TPWifiScanReceiver;
import com.tplink.libtpwifi.l;
import dagger.hilt.android.lifecycle.HiltViewModel;
import io.reactivex.disposables.a;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;

@HiltViewModel
public class IoTDeviceWifiScanViewModel extends IoTOnboardingFlowBaseViewModel {

    /* renamed from: e  reason: collision with root package name */
    private c0 f41989e;

    /* renamed from: f  reason: collision with root package name */
    private String f41990f;

    /* renamed from: g  reason: collision with root package name */
    private TPWifiScanReceiver f41991g;

    /* renamed from: h  reason: collision with root package name */
    private a f41992h;

    /* renamed from: i  reason: collision with root package name */
    private IoTOnboardingDeviceModel f41993i;

    /* renamed from: j  reason: collision with root package name */
    private final List<IotDeviceScanInfoBean> f41994j = new ArrayList();

    /* renamed from: k  reason: collision with root package name */
    private final SingleLiveEvent<Boolean> f41995k = new SingleLiveEvent<>();

    /* renamed from: l  reason: collision with root package name */
    private final SingleLiveEvent<Boolean> f41996l = new SingleLiveEvent<>();

    @Inject
    public IoTDeviceWifiScanViewModel(m0 m0Var, c0 c0Var) {
        super(m0Var);
        this.f41989e = c0Var;
    }

    private void o(Context context) {
        List<ScanResult> a10;
        SingleLiveEvent<Boolean> singleLiveEvent;
        Boolean bool;
        if (d.g(context) && (a10 = this.f41991g.a()) != null && !a10.isEmpty()) {
            List<IotDeviceScanInfoBean> a11 = d.a(a10, this.f41993i);
            if (!a11.isEmpty()) {
                this.f41994j.clear();
                this.f41994j.addAll(a11);
                singleLiveEvent = this.f41995k;
                bool = Boolean.TRUE;
            } else {
                singleLiveEvent = this.f41995k;
                bool = Boolean.FALSE;
            }
            singleLiveEvent.n(bool);
            return;
        }
        this.f41995k.n(Boolean.FALSE);
    }

    private void t(Context context) {
        this.f41992h.b(z.timer(5, TimeUnit.SECONDS).doOnNext(new u2(this, context)).subscribe());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w(Context context, Long l10) throws Exception {
        o(context);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x() throws Exception {
        this.f41996l.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y(Throwable th2) throws Exception {
        this.f41996l.n(Boolean.FALSE);
    }

    public void A() {
        this.f41992h.b(this.f41989e.f(this.f41993i.getAddDeviceType().getIoTDeviceType().getOriginalDeviceType()).M(new v2(this)).O(new w2(this)).J0());
    }

    public void B(String str) {
        this.f41990f = str;
    }

    public void C(Context context) {
        TPWifiScanReceiver tPWifiScanReceiver = this.f41991g;
        if (tPWifiScanReceiver != null) {
            context.unregisterReceiver(tPWifiScanReceiver);
            this.f41991g = null;
        }
    }

    public boolean D() {
        return d.m(d.c(), this.f41993i);
    }

    public IoTOnboardingDeviceModel g() {
        return this.f41993i;
    }

    public int n(Context context) {
        if (!d.g(context)) {
            A();
            return 2;
        } else if (!D()) {
            return 1;
        } else {
            B(d.c());
            return 0;
        }
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        this.f41992h.e();
    }

    public String p() {
        return this.f41990f;
    }

    public List<IotDeviceScanInfoBean> q() {
        return this.f41994j;
    }

    public LiveData<Boolean> r() {
        return this.f41995k;
    }

    public LiveData<Boolean> s() {
        return this.f41996l;
    }

    public void u(IoTOnboardingCriteria ioTOnboardingCriteria) {
        this.f41993i = ioTOnboardingCriteria.getDeviceModel();
        this.f41992h = new a();
        this.f41990f = null;
        this.f41994j.clear();
        if (ioTOnboardingCriteria.getScanResults() != null && !ioTOnboardingCriteria.getScanResults().isEmpty()) {
            this.f41994j.addAll(ioTOnboardingCriteria.getScanResults());
        }
    }

    public void v(Context context) {
        if (this.f41991g == null) {
            TPWifiScanReceiver tPWifiScanReceiver = new TPWifiScanReceiver();
            this.f41991g = tPWifiScanReceiver;
            z8.a.i(context, tPWifiScanReceiver, TPWifiScanReceiver.b());
        }
    }

    public void z(Context context) {
        l.s().E();
        t(context);
    }
}
