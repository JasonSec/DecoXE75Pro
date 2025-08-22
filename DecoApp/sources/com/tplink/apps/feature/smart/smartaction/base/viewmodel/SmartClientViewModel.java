package com.tplink.apps.feature.smart.smartaction.base.viewmodel;

import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import com.tplink.apps.architecture.BaseSavedStateViewModel;
import com.tplink.apps.data.iot.client.model.EnumIotCategoryType;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.data.iot.client.model.base.IotLightBean;
import com.tplink.apps.data.iot.client.model.base.IotLightStripBean;
import com.tplink.apps.data.iot.client.model.base.IotSensorBean;
import com.tplink.apps.data.iot.client.model.base.IotSwitchBean;
import com.tplink.apps.data.iot.client.model.base.IotThermostatBean;
import com.tplink.apps.data.iot.client.model.iotdetail.SensorDetail;
import com.tplink.apps.data.iot.client.model.iotdetail.ThermostatDetail;
import com.tplink.apps.data.iot.client.model.network.SimpleClientBean;
import com.tplink.apps.data.smartaction.model.automation.AutomationShortCutErrorBean;
import com.tplink.apps.data.smartaction.model.automation.ClientSimpleModel;
import com.tplink.apps.data.smartaction.model.automation.TriggerActionClientBean;
import com.tplink.apps.extensions.livedata.SingleLiveEvent2;
import com.tplink.apps.feature.smart.smartaction.extension.IoTSmartActionExtensionsKt;
import dagger.hilt.android.lifecycle.HiltViewModel;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import javax.inject.Inject;
import k5.a;
import k5.b;

@HiltViewModel
public class SmartClientViewModel extends BaseSavedStateViewModel {

    /* renamed from: c  reason: collision with root package name */
    private a f42568c;

    /* renamed from: d  reason: collision with root package name */
    private b f42569d;

    /* renamed from: e  reason: collision with root package name */
    private final SingleLiveEvent2<List<IotClientBean>> f42570e = new SingleLiveEvent2<>();

    /* renamed from: f  reason: collision with root package name */
    private final SingleLiveEvent2<List<SimpleClientBean>> f42571f = new SingleLiveEvent2<>();

    @Inject
    public SmartClientViewModel(m0 m0Var, a aVar, b bVar) {
        super(m0Var);
        this.f42568c = aVar;
        this.f42569d = bVar;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N(Throwable th2) throws Exception {
        this.f42571f.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O(Throwable th2) throws Exception {
        this.f42570e.n(null);
    }

    private Map<String, SimpleClientBean> k() {
        List<SimpleClientBean> V = this.f42569d.h0() ? this.f42569d.V() : this.f42569d.j();
        HashMap hashMap = new HashMap();
        for (SimpleClientBean next : V) {
            hashMap.put(next.getMac(), next);
        }
        return hashMap;
    }

    private int o(TriggerActionClientBean triggerActionClientBean) {
        IotClientBean b10;
        if (triggerActionClientBean == null || triggerActionClientBean.getCategory() == null || (b10 = this.f42568c.b(triggerActionClientBean.getIot_client_id(), triggerActionClientBean.getModule())) == null) {
            return 6500;
        }
        if (triggerActionClientBean.getCategory() == EnumIotCategoryType.LIGHT_STRIP && (b10 instanceof IotLightStripBean)) {
            IotLightStripBean iotLightStripBean = (IotLightStripBean) b10;
            if (iotLightStripBean.getColor_temp_max() > 0) {
                return iotLightStripBean.getColor_temp_max();
            }
        }
        if (triggerActionClientBean.getCategory() == EnumIotCategoryType.LIGHT && (b10 instanceof IotLightBean)) {
            IotLightBean iotLightBean = (IotLightBean) b10;
            if (iotLightBean.getColor_temp_max() > 0) {
                return iotLightBean.getColor_temp_max();
            }
        }
        return 6500;
    }

    private int p(TriggerActionClientBean triggerActionClientBean) {
        IotClientBean b10;
        if (triggerActionClientBean == null || triggerActionClientBean.getCategory() == null || (b10 = this.f42568c.b(triggerActionClientBean.getIot_client_id(), triggerActionClientBean.getModule())) == null) {
            return 2700;
        }
        if (triggerActionClientBean.getCategory() == EnumIotCategoryType.LIGHT_STRIP && (b10 instanceof IotLightStripBean)) {
            IotLightStripBean iotLightStripBean = (IotLightStripBean) b10;
            if (iotLightStripBean.getColor_temp_min() > 0) {
                return iotLightStripBean.getColor_temp_min();
            }
        }
        if (triggerActionClientBean.getCategory() == EnumIotCategoryType.LIGHT && (b10 instanceof IotLightBean)) {
            IotLightBean iotLightBean = (IotLightBean) b10;
            if (iotLightBean.getColor_temp_min() > 0) {
                return iotLightBean.getColor_temp_min();
            }
        }
        return 2700;
    }

    private List<String> q(TriggerActionClientBean triggerActionClientBean) {
        IotClientBean b10;
        ThermostatDetail thermostatDetail;
        if (triggerActionClientBean == null || triggerActionClientBean.getCategory() == null || (b10 = this.f42568c.b(triggerActionClientBean.getIot_client_id(), triggerActionClientBean.getModule())) == null || triggerActionClientBean.getCategory() != EnumIotCategoryType.THERMOSTAT || !(b10 instanceof IotThermostatBean) || (thermostatDetail = ((IotThermostatBean) b10).getThermostatDetail()) == null) {
            return null;
        }
        return thermostatDetail.getHvac_mode_list();
    }

    private String r(TriggerActionClientBean triggerActionClientBean) {
        IotClientBean b10;
        ThermostatDetail thermostatDetail;
        SensorDetail sensorDetail;
        if (triggerActionClientBean == null || triggerActionClientBean.getCategory() == null || (b10 = this.f42568c.b(triggerActionClientBean.getIot_client_id(), triggerActionClientBean.getModule())) == null) {
            return "F";
        }
        if (triggerActionClientBean.getCategory() == EnumIotCategoryType.SENSOR) {
            if ((b10 instanceof IotSensorBean) && (sensorDetail = ((IotSensorBean) b10).getSensorDetail()) != null) {
                return sensorDetail.getTemp_scale();
            }
        } else if (triggerActionClientBean.getCategory() == EnumIotCategoryType.THERMOSTAT && (b10 instanceof IotThermostatBean) && (thermostatDetail = ((IotThermostatBean) b10).getThermostatDetail()) != null) {
            return thermostatDetail.getTemp_scale();
        }
        return "F";
    }

    public List<IotSwitchBean> A() {
        ArrayList arrayList = new ArrayList();
        for (IotClientBean next : this.f42568c.o()) {
            if (EnumIotCategoryType.SWITCH == next.getCategory()) {
                arrayList.add((IotSwitchBean) next);
            }
        }
        return arrayList;
    }

    public List<IotThermostatBean> B() {
        ArrayList arrayList = new ArrayList();
        for (IotClientBean next : this.f42568c.o()) {
            if (EnumIotCategoryType.THERMOSTAT == next.getCategory()) {
                arrayList.add((IotThermostatBean) next);
            }
        }
        return arrayList;
    }

    public int C(List<TriggerActionClientBean> list) {
        if (list == null || list.isEmpty()) {
            return 6500;
        }
        int o10 = o(list.get(0));
        for (int i10 = 1; i10 < list.size(); i10++) {
            int o11 = o(list.get(i10));
            if (o10 > o11) {
                o10 = o11;
            }
        }
        return o10;
    }

    public int D(List<TriggerActionClientBean> list) {
        if (list == null || list.isEmpty()) {
            return 2700;
        }
        int p10 = p(list.get(0));
        for (int i10 = 1; i10 < list.size(); i10++) {
            int o10 = o(list.get(i10));
            if (p10 < o10) {
                p10 = o10;
            }
        }
        return p10;
    }

    public List<IotLightBean> E() {
        ArrayList arrayList = new ArrayList();
        List<IotLightBean> v10 = v();
        if (v10 != null && !v10.isEmpty()) {
            arrayList.addAll(v10);
        }
        return arrayList;
    }

    public List<IotClientBean> F() {
        ArrayList arrayList = new ArrayList();
        List<IotClientBean> w10 = w();
        if (w10 != null && !w10.isEmpty()) {
            arrayList.addAll(w10);
        }
        return arrayList;
    }

    public List<IotClientBean> G() {
        ArrayList arrayList = new ArrayList();
        List<IotClientBean> x10 = x();
        if (x10 != null && !x10.isEmpty()) {
            arrayList.addAll(x10);
        }
        return arrayList;
    }

    public List<IotClientBean> H() {
        ArrayList arrayList = new ArrayList();
        List<IotClientBean> y10 = y();
        if (y10 != null && !y10.isEmpty()) {
            arrayList.addAll(y10);
        }
        return arrayList;
    }

    public List<IotSensorBean> I() {
        ArrayList arrayList = new ArrayList();
        List<IotSensorBean> z10 = z();
        if (z10 != null && !z10.isEmpty()) {
            arrayList.addAll(z10);
        }
        return arrayList;
    }

    public List<IotSwitchBean> J() {
        ArrayList arrayList = new ArrayList();
        List<IotSwitchBean> A = A();
        if (A != null && !A.isEmpty()) {
            arrayList.addAll(A);
        }
        return arrayList;
    }

    public List<IotThermostatBean> K() {
        ArrayList arrayList = new ArrayList();
        List<IotThermostatBean> B = B();
        if (B != null && B.isEmpty()) {
            arrayList.addAll(B);
        }
        return arrayList;
    }

    public String L(TriggerActionClientBean triggerActionClientBean) {
        String r10 = triggerActionClientBean != null ? r(triggerActionClientBean) : "F";
        return (TextUtils.isEmpty(r10) || !"C".equals(r10)) ? "F" : r10;
    }

    public boolean M() {
        return this.f42569d.J();
    }

    public String P(AutomationShortCutErrorBean automationShortCutErrorBean) {
        List<IotClientBean> j10 = j();
        if (automationShortCutErrorBean.getIot_client_id() == null || j10 == null || j10.isEmpty()) {
            return automationShortCutErrorBean.getIot_client_name();
        }
        for (IotClientBean next : j10) {
            if (next != null && next.getIot_client_id() != null && next.getIot_client_id().equals(automationShortCutErrorBean.getIot_client_id())) {
                return next.getName();
            }
        }
        return automationShortCutErrorBean.getIot_client_name();
    }

    public String Q(AutomationShortCutErrorBean automationShortCutErrorBean, Context context) {
        List<SimpleClientBean> i10 = i();
        if (automationShortCutErrorBean.getIot_client_id() == null || i10 == null || i10.isEmpty()) {
            return automationShortCutErrorBean.getIot_client_name();
        }
        for (SimpleClientBean next : i10) {
            if (next != null && next.getMac() != null && next.getMac().equals(automationShortCutErrorBean.getIot_client_id())) {
                return b7.a.b(context, next.getName(), next.getClientType());
            }
        }
        return automationShortCutErrorBean.getIot_client_name();
    }

    public List<SimpleClientBean> i() {
        return this.f42569d.b();
    }

    public List<IotClientBean> j() {
        return this.f42568c.o();
    }

    public void l() {
        z<List<SimpleClientBean>> a10 = this.f42569d.a();
        SingleLiveEvent2<List<SimpleClientBean>> singleLiveEvent2 = this.f42571f;
        Objects.requireNonNull(singleLiveEvent2);
        a10.doOnNext(new a(singleLiveEvent2)).doOnError(new b(this)).subscribe();
    }

    public LiveData<List<SimpleClientBean>> m() {
        return this.f42571f;
    }

    public ClientSimpleModel n(String str) {
        if (str == null) {
            return null;
        }
        List<SimpleClientBean> b10 = this.f42569d.b();
        List<IotClientBean> o10 = this.f42568c.o();
        for (SimpleClientBean next : b10) {
            if (str.equalsIgnoreCase(next.getMac())) {
                return IoTSmartActionExtensionsKt.e(next);
            }
        }
        for (IotClientBean next2 : o10) {
            if (str.equalsIgnoreCase(next2.getMac())) {
                return IoTSmartActionExtensionsKt.f(next2, this.f42569d.e0(), k(), this.f42569d.f0(), this.f42569d.h0(), next2.getLinked_device_info() != null && next2.getLinked_device_info().isWiredConnected(), this.f42569d.q());
            }
        }
        return null;
    }

    public List<String> s(List<TriggerActionClientBean> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null && !list.isEmpty()) {
            List<String> q10 = q(list.get(0));
            if (q10 != null) {
                arrayList.addAll(q10);
            }
            for (int i10 = 1; i10 < list.size(); i10++) {
                List<String> q11 = q(list.get(i10));
                if (q11 != null) {
                    arrayList.retainAll(q11);
                }
            }
        }
        return arrayList;
    }

    public void t() {
        z<List<IotClientBean>> g10 = this.f42568c.g();
        SingleLiveEvent2<List<IotClientBean>> singleLiveEvent2 = this.f42570e;
        Objects.requireNonNull(singleLiveEvent2);
        g10.doOnNext(new a(singleLiveEvent2)).doOnError(new c(this)).subscribe();
    }

    public LiveData<List<IotClientBean>> u() {
        return this.f42570e;
    }

    public List<IotLightBean> v() {
        ArrayList arrayList = new ArrayList();
        for (IotClientBean next : this.f42568c.o()) {
            if (EnumIotCategoryType.LIGHT == next.getCategory()) {
                arrayList.add((IotLightBean) next);
            }
        }
        return arrayList;
    }

    public List<IotClientBean> w() {
        ArrayList arrayList = new ArrayList();
        for (IotClientBean next : this.f42568c.o()) {
            if (EnumIotCategoryType.LIGHT_STRIP == next.getCategory()) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    public List<IotClientBean> x() {
        ArrayList arrayList = new ArrayList();
        for (IotClientBean next : this.f42568c.o()) {
            if (EnumIotCategoryType.LOCK == next.getCategory()) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    public List<IotClientBean> y() {
        ArrayList arrayList = new ArrayList();
        for (IotClientBean next : this.f42568c.o()) {
            if (EnumIotCategoryType.OCCUPANCY_TAG == next.getCategory()) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    public List<IotSensorBean> z() {
        ArrayList arrayList = new ArrayList();
        for (IotClientBean next : this.f42568c.o()) {
            if (EnumIotCategoryType.SENSOR == next.getCategory()) {
                arrayList.add((IotSensorBean) next);
            }
        }
        return arrayList;
    }
}
