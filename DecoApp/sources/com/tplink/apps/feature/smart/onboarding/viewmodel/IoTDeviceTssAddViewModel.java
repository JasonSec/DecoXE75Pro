package com.tplink.apps.feature.smart.onboarding.viewmodel;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.core.util.d;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.data.iot.onboarding.exception.IoTOnboardingException;
import com.tplink.apps.data.iot.onboarding.model.DeviceIotTssBean;
import com.tplink.apps.data.tss.model.TssNetworkBean;
import com.tplink.apps.data.tss.model.TssResourceBean;
import com.tplink.apps.data.tss.model.TssResponse;
import com.tplink.apps.data.tss.repository.c;
import com.tplink.apps.data.tss.repository.f;
import com.tplink.apps.data.tss.repository.h;
import com.tplink.apps.data.tss.utils.TlvUtils;
import com.tplink.apps.extensions.livedata.SingleLiveEvent;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.device.params.DeviceTSSV2ProvisioneeNotifyParams;
import com.tplink.cloud.bean.device.result.DeviceTSSV2NotifyListResult;
import com.tplink.cloud.bean.device.result.DeviceTSSV2NotifyResult;
import dagger.hilt.android.lifecycle.HiltViewModel;
import io.reactivex.e0;
import io.reactivex.z;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.TimeZone;
import javax.inject.Inject;
import k5.a;
import k5.b;

@HiltViewModel
public class IoTDeviceTssAddViewModel extends IoTOnboardingFlowBaseViewModel {

    /* renamed from: t  reason: collision with root package name */
    private static final String f41970t = "0";

    /* renamed from: u  reason: collision with root package name */
    private static final long f41971u = 1000;

    /* renamed from: v  reason: collision with root package name */
    private static final long f41972v = 5;

    /* renamed from: w  reason: collision with root package name */
    private static final long f41973w = 120000;

    /* renamed from: e  reason: collision with root package name */
    private final a f41974e;

    /* renamed from: f  reason: collision with root package name */
    private final b f41975f;

    /* renamed from: g  reason: collision with root package name */
    private final h f41976g;

    /* renamed from: h  reason: collision with root package name */
    private final f f41977h;

    /* renamed from: i  reason: collision with root package name */
    private final c f41978i;

    /* renamed from: j  reason: collision with root package name */
    private final io.reactivex.disposables.a f41979j = new io.reactivex.disposables.a();

    /* renamed from: k  reason: collision with root package name */
    private final SingleLiveEvent<Boolean> f41980k = new SingleLiveEvent<>();

    /* renamed from: l  reason: collision with root package name */
    private long f41981l;

    /* renamed from: m  reason: collision with root package name */
    private final Set<String> f41982m = new HashSet();

    /* renamed from: n  reason: collision with root package name */
    private final Set<String> f41983n = new HashSet();

    /* renamed from: o  reason: collision with root package name */
    private String f41984o;

    /* renamed from: p  reason: collision with root package name */
    private List<DeviceIotTssBean> f41985p;

    /* renamed from: q  reason: collision with root package name */
    private final Set<String> f41986q = new HashSet();

    /* renamed from: r  reason: collision with root package name */
    private final List<String> f41987r = new ArrayList();

    /* renamed from: s  reason: collision with root package name */
    private final List<IotClientBean> f41988s = new ArrayList();

    @Inject
    public IoTDeviceTssAddViewModel(m0 m0Var, a aVar, b bVar, h hVar, c cVar, f fVar) {
        super(m0Var);
        this.f41974e = aVar;
        this.f41975f = bVar;
        this.f41976g = hVar;
        this.f41978i = cVar;
        this.f41977h = fVar;
    }

    @NonNull
    private String D() {
        String replace = new SimpleDateFormat("z", Locale.getDefault()).format(new Date()).replace("GMT", "UTC");
        return replace + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + TimeZone.getDefault().getID();
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private java.lang.String E() {
        /*
            r5 = this;
            java.lang.String r0 = r5.f41984o
            java.lang.String r1 = "Master"
            if (r0 != 0) goto L_0x0007
            return r1
        L_0x0007:
            int r2 = r0.hashCode()
            r3 = 2
            r4 = 1
            switch(r2) {
                case -1967822518: goto L_0x002f;
                case -877904825: goto L_0x0025;
                case 213613117: goto L_0x001b;
                case 213616863: goto L_0x0011;
                default: goto L_0x0010;
            }
        L_0x0010:
            goto L_0x0039
        L_0x0011:
            java.lang.String r2 = "NETWORK_MLO"
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L_0x0039
            r0 = r3
            goto L_0x003a
        L_0x001b:
            java.lang.String r2 = "NETWORK_IOT"
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L_0x0039
            r0 = 0
            goto L_0x003a
        L_0x0025:
            java.lang.String r2 = "NETWORK_GUEST"
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L_0x0039
            r0 = r4
            goto L_0x003a
        L_0x002f:
            java.lang.String r2 = "NETWORK_MAIN"
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L_0x0039
            r0 = 3
            goto L_0x003a
        L_0x0039:
            r0 = -1
        L_0x003a:
            if (r0 == 0) goto L_0x0047
            if (r0 == r4) goto L_0x0044
            if (r0 == r3) goto L_0x0041
            return r1
        L_0x0041:
            java.lang.String r0 = "MLO"
            return r0
        L_0x0044:
            java.lang.String r0 = "Guest"
            return r0
        L_0x0047:
            java.lang.String r0 = "IoT"
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.onboarding.viewmodel.IoTDeviceTssAddViewModel.E():java.lang.String");
    }

    @NonNull
    private String F(String str, String str2) {
        for (TssNetworkBean next : this.f41978i.C(str2, "IoT", false)) {
            if (str.equals(next.getFunctionType())) {
                return next.getSsid();
            }
        }
        return "";
    }

    /* access modifiers changed from: private */
    public /* synthetic */ z J(long j10, List list) throws Exception {
        this.f41986q.clear();
        this.f41988s.clear();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            IotClientBean iotClientBean = (IotClientBean) it2.next();
            String mac = iotClientBean.getMac();
            if (iotClientBean.isOnline() && this.f41982m.contains(mac)) {
                this.f41986q.add(mac);
                this.f41988s.add(iotClientBean.clone());
            }
        }
        if (this.f41988s.size() != this.f41982m.size() && System.currentTimeMillis() - j10 <= f41973w) {
            return z.empty();
        }
        throw new IoTOnboardingException();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L(Throwable th2) throws Exception {
        this.f41980k.n(Boolean.valueOf(th2 instanceof IoTOnboardingException));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 M(com.tplink.apps.data.tss.model.c cVar, com.tplink.apps.data.tss.model.c cVar2) throws Exception {
        return this.f41977h.f(cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ z N(com.tplink.apps.data.tss.model.c cVar, com.tplink.apps.data.tss.model.b bVar) throws Exception {
        this.f41986q.clear();
        this.f41987r.clear();
        if (bVar.f() != null) {
            this.f41986q.addAll(bVar.f());
            this.f41987r.addAll(bVar.f());
        }
        this.f41988s.clear();
        if (bVar.g() != null) {
            for (IotClientBean next : bVar.g()) {
                String mac = next.getMac();
                if (!TextUtils.isEmpty(mac)) {
                    this.f41986q.add(mac);
                    this.f41988s.add(next);
                }
            }
        }
        if (cVar.f()) {
            cVar.h(false);
            this.f41981l = System.currentTimeMillis();
        }
        if (this.f41987r.size() + this.f41988s.size() != this.f41982m.size() && System.currentTimeMillis() - this.f41981l <= ((long) bVar.h()) * 1000) {
            return z.empty();
        }
        throw new IoTOnboardingException();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P(Throwable th2) throws Exception {
        this.f41980k.n(Boolean.valueOf(th2 instanceof IoTOnboardingException));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean Q(CloudResult cloudResult) throws Exception {
        if (!(cloudResult.getErrorCode() != 0 || cloudResult.getResult() == null || ((DeviceTSSV2NotifyListResult) cloudResult.getResult()).getDeviceList() == null)) {
            for (DeviceTSSV2NotifyResult next : ((DeviceTSSV2NotifyListResult) cloudResult.getResult()).getDeviceList()) {
                if ("0".equals(next.getErrorCode())) {
                    this.f41983n.add(next.getDeviceId());
                }
            }
            if (!this.f41983n.isEmpty()) {
                u();
            } else {
                throw new IoTOnboardingException();
            }
        }
        return Boolean.TRUE;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R(Throwable th2) throws Exception {
        this.f41980k.n(Boolean.FALSE);
    }

    private void V() {
        this.f41977h.m().N0(io.reactivex.schedulers.b.d()).J0();
    }

    private void v() {
        this.f41979j.b(this.f41974e.g().map(new k2(this, System.currentTimeMillis())).repeatWhen(new l2()).doOnError(new m2(this)).subscribeOn(io.reactivex.schedulers.b.d()).subscribe());
    }

    private void w() {
        com.tplink.apps.data.tss.model.c cVar = new com.tplink.apps.data.tss.model.c(new ArrayList(this.f41982m), true);
        this.f41979j.b(z.just(cVar).flatMap(new n2(this, cVar)).map(new o2(this, cVar)).repeatWhen(new p2()).doOnError(new q2(this)).subscribeOn(io.reactivex.schedulers.b.d()).subscribe());
    }

    @NonNull
    private List<DeviceTSSV2ProvisioneeNotifyParams> x() {
        ArrayList arrayList = new ArrayList();
        for (DeviceIotTssBean deviceIotTssBean : new ArrayList(this.f41985p)) {
            DeviceTSSV2ProvisioneeNotifyParams deviceTSSV2ProvisioneeNotifyParams = new DeviceTSSV2ProvisioneeNotifyParams();
            deviceTSSV2ProvisioneeNotifyParams.setSystemMode(deviceIotTssBean.getSystemMode());
            deviceTSSV2ProvisioneeNotifyParams.setDeviceId(deviceIotTssBean.getDeviceId());
            deviceTSSV2ProvisioneeNotifyParams.setOwner("True");
            if ("IoT".equals(deviceIotTssBean.getSystemMode())) {
                String E = E();
                deviceTSSV2ProvisioneeNotifyParams.setFunctionType(E);
                deviceTSSV2ProvisioneeNotifyParams.setSsid(F(E, deviceIotTssBean.getOriDeviceMac()));
                TssResponse tssResponse = new TssResponse();
                tssResponse.setTimezone(D());
                deviceTSSV2ProvisioneeNotifyParams.setAttributes(TlvUtils.f29430a.a(tssResponse));
            } else {
                deviceTSSV2ProvisioneeNotifyParams.setFunctionType(this.f41984o);
                deviceTSSV2ProvisioneeNotifyParams.setSsid(deviceIotTssBean.getSsid());
            }
            arrayList.add(deviceTSSV2ProvisioneeNotifyParams);
        }
        return arrayList;
    }

    public List<String> A() {
        return this.f41987r;
    }

    public List<DeviceIotTssBean> B() {
        ArrayList arrayList = new ArrayList();
        for (DeviceIotTssBean next : this.f41985p) {
            if (this.f41986q.contains(next.getDeviceMac())) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    public List<IotClientBean> C() {
        return this.f41988s;
    }

    public void G(String str, List<DeviceIotTssBean> list) {
        this.f41984o = str;
        this.f41985p = list;
        if (str == null) {
            this.f41984o = "NETWORK_MAIN";
        }
        for (DeviceIotTssBean deviceMac : list) {
            this.f41982m.add(deviceMac.getDeviceMac());
        }
    }

    public boolean H() {
        return this.f41975f.B();
    }

    public boolean I() {
        return this.f41983n.isEmpty();
    }

    public void S(ImageView imageView, TssResourceBean tssResourceBean) {
        this.f41976g.a(imageView, tssResourceBean);
    }

    public void T(Context context, TssResourceBean tssResourceBean, d<Bitmap> dVar) {
        this.f41976g.e(context, tssResourceBean, dVar);
    }

    public void U() {
        this.f41978i.a(x()).map(new i2(this)).doOnError(new j2(this)).subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        this.f41979j.e();
        super.onCleared();
    }

    public void t() {
        V();
        U();
    }

    public void u() {
        this.f41979j.e();
        if (H()) {
            w();
        } else {
            v();
        }
    }

    public LiveData<Boolean> y() {
        return this.f41980k;
    }

    public List<DeviceIotTssBean> z() {
        ArrayList arrayList = new ArrayList();
        for (DeviceIotTssBean next : this.f41985p) {
            if (!this.f41986q.contains(next.getDeviceMac())) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }
}
