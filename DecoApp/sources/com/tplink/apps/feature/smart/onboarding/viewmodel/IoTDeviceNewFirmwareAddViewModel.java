package com.tplink.apps.feature.smart.onboarding.viewmodel;

import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import com.tplink.apps.data.iot.client.model.EnumIotModuleType;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.data.iot.client.model.base.ScheduleBean;
import com.tplink.apps.data.iot.client.model.base.SystemLocationBean;
import com.tplink.apps.data.iot.client.model.base.TimeZoneBean;
import com.tplink.apps.extensions.livedata.SingleLiveEvent2;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingCriteria;
import com.tplink.apps.network.kasa.base.devices.TimeZoneInfo;
import com.tplink.apps.network.kasa.base.devices.common.TPTimeZone;
import dagger.hilt.android.lifecycle.HiltViewModel;
import io.reactivex.disposables.b;
import io.reactivex.z;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import k5.a;

@HiltViewModel
public class IoTDeviceNewFirmwareAddViewModel extends IoTOnboardingFlowBaseViewModel {

    /* renamed from: e  reason: collision with root package name */
    private a f41927e;

    /* renamed from: f  reason: collision with root package name */
    private Boolean f41928f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f41929g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f41930h;

    /* renamed from: i  reason: collision with root package name */
    private Double f41931i;

    /* renamed from: j  reason: collision with root package name */
    private Double f41932j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f41933k = true;

    /* renamed from: l  reason: collision with root package name */
    private final List<IotClientBean> f41934l = new ArrayList();

    /* renamed from: m  reason: collision with root package name */
    private final SingleLiveEvent2<Boolean> f41935m = new SingleLiveEvent2<>();

    /* renamed from: n  reason: collision with root package name */
    private final SingleLiveEvent2<Boolean> f41936n = new SingleLiveEvent2<>();

    /* renamed from: o  reason: collision with root package name */
    private b f41937o = null;

    @Inject
    public IoTDeviceNewFirmwareAddViewModel(m0 m0Var, a aVar) {
        super(m0Var);
        Double valueOf = Double.valueOf(0.0d);
        this.f41931i = valueOf;
        this.f41932j = valueOf;
        this.f41927e = aVar;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A(Throwable th2) throws Exception {
        this.f41935m.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B(List list) throws Exception {
        this.f41936n.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C(Throwable th2) throws Exception {
        this.f41936n.n(Boolean.FALSE);
    }

    private void E(Context context) {
        for (IotClientBean next : this.f41934l) {
            next.setSchedule(new ScheduleBean(new ScheduleBean.OverallBean(true)));
            SystemLocationBean.ClientLocationBean clientLocationBean = new SystemLocationBean.ClientLocationBean();
            clientLocationBean.setSupportInt(this.f41930h);
            if (this.f41930h) {
                clientLocationBean.setLongitudeInt((int) (this.f41932j.doubleValue() * 10000.0d));
                clientLocationBean.setLatitudeInt((int) (this.f41931i.doubleValue() * 10000.0d));
            } else {
                clientLocationBean.setLongitude(Double.valueOf(BigDecimal.valueOf(this.f41932j.doubleValue()).setScale(5, 1).doubleValue()));
                clientLocationBean.setLatitude(Double.valueOf(BigDecimal.valueOf(this.f41931i.doubleValue()).setScale(5, 1).doubleValue()));
            }
            next.setSystem(new SystemLocationBean(clientLocationBean));
            Calendar instance = Calendar.getInstance();
            next.setTime(new TimeZoneBean(new TimeZoneBean.TimeZoneInfoBean(Integer.valueOf(TPTimeZone.resolveFromStandardId(new TimeZoneInfo(context.getApplicationContext()).getTimezoneId()).getId()), Integer.valueOf(instance.get(1)), Integer.valueOf(instance.get(2) + 1), Integer.valueOf(instance.get(5)), Integer.valueOf(instance.get(11)), Integer.valueOf(instance.get(12)), Integer.valueOf(instance.get(13)))));
        }
    }

    private String t(IotClientBean iotClientBean) {
        String name = iotClientBean.getName();
        return TextUtils.isEmpty(name) ? com.tplink.apps.feature.smart.onboarding.view.utils.a.k(iotClientBean) : name;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y(Long l10) throws Exception {
        this.f41935m.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z() throws Exception {
        this.f41935m.n(Boolean.TRUE);
    }

    public void D() {
        for (IotClientBean next : this.f41934l) {
            next.setName(t(next));
        }
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        b bVar = this.f41937o;
        if (bVar != null && !bVar.isDisposed()) {
            this.f41937o.dispose();
        }
    }

    public void p(Context context) {
        if (this.f41929g) {
            this.f41937o = z.timer(5, TimeUnit.SECONDS).observeOn(io.reactivex.android.schedulers.a.c()).doOnNext(new x0(this)).subscribe();
            return;
        }
        this.f41927e.C(q(context)).N0(io.reactivex.schedulers.b.d()).r0(io.reactivex.android.schedulers.a.c()).M(new y0(this)).O(new z0(this)).J0();
    }

    public List<IotClientBean> q(Context context) {
        if (!this.f41933k) {
            E(context);
            D();
            return this.f41934l;
        } else if (this.f41928f == null) {
            return this.f41934l;
        } else {
            ArrayList arrayList = new ArrayList();
            for (IotClientBean next : this.f41934l) {
                if (next.getModule() == EnumIotModuleType.TAPO) {
                    next.setInherit(this.f41928f);
                }
                arrayList.add(next);
            }
            return arrayList;
        }
    }

    public LiveData<Boolean> r() {
        return this.f41935m;
    }

    public List<IotClientBean> s() {
        return this.f41934l;
    }

    public void u() {
        this.f41927e.g().doOnNext(new a1(this)).doOnError(new b1(this)).subscribe();
    }

    public LiveData<Boolean> v() {
        return this.f41936n;
    }

    public void w(IoTOnboardingCriteria ioTOnboardingCriteria) {
        if (ioTOnboardingCriteria.getDeviceLocationInfo() != null) {
            this.f41931i = ioTOnboardingCriteria.getDeviceLocationInfo().getLatitude();
            this.f41932j = ioTOnboardingCriteria.getDeviceLocationInfo().getLongitude();
        }
        if (this.f41931i == null) {
            this.f41931i = Double.valueOf(0.0d);
        }
        if (this.f41932j == null) {
            this.f41932j = Double.valueOf(0.0d);
        }
        this.f41928f = ioTOnboardingCriteria.isInherit();
        if (!(ioTOnboardingCriteria.getDeviceContext() == null || ioTOnboardingCriteria.getDeviceContext().isSupportIntLocation() == null)) {
            this.f41930h = ioTOnboardingCriteria.getDeviceContext().isSupportIntLocation().booleanValue();
        }
        this.f41933k = ioTOnboardingCriteria.getDeviceModel().isTapoDevice();
        if (!ioTOnboardingCriteria.getAddedIoTDeviceIdList().isEmpty()) {
            this.f41934l.clear();
            this.f41934l.addAll(ioTOnboardingCriteria.getAddedIoTDeviceIdList());
            this.f41929g = true;
            return;
        }
        this.f41934l.clear();
        this.f41934l.addAll(ioTOnboardingCriteria.getFoundDeviceIdList());
    }

    public boolean x() {
        return this.f41929g;
    }
}
