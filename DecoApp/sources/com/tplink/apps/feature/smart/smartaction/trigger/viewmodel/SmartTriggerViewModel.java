package com.tplink.apps.feature.smart.smartaction.trigger.viewmodel;

import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import com.tplink.apps.architecture.BaseSavedStateViewModel;
import com.tplink.apps.data.iot.client.model.EnumIotCategoryType;
import com.tplink.apps.data.iot.client.model.EnumIotModuleType;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.data.iot.client.model.network.SimpleClientBean;
import com.tplink.apps.data.smartaction.model.automation.AutomationTriggerBean;
import com.tplink.apps.data.smartaction.model.automation.TriggerActionClientBean;
import com.tplink.apps.design.c;
import com.tplink.apps.extensions.livedata.SingleLiveEvent2;
import com.tplink.apps.feature.smart.smartaction.base.bean.TempSmartBean;
import com.tplink.apps.feature.smart.smartaction.c;
import com.tplink.apps.feature.smart.smartaction.trigger.bean.SmartTriggerTimeBean;
import dagger.hilt.android.lifecycle.HiltViewModel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import javax.inject.Inject;
import k5.a;
import k5.b;

@HiltViewModel
public class SmartTriggerViewModel extends BaseSavedStateViewModel {

    /* renamed from: l  reason: collision with root package name */
    private static final EnumIotCategoryType[] f42924l = {EnumIotCategoryType.LIGHT, EnumIotCategoryType.LIGHT_STRIP, EnumIotCategoryType.LOCK, EnumIotCategoryType.SWITCH, EnumIotCategoryType.THERMOSTAT, EnumIotCategoryType.OCCUPANCY_TAG, EnumIotCategoryType.SENSOR, EnumIotCategoryType.NETWORK_DEVICE, EnumIotCategoryType.SECURITY, EnumIotCategoryType.TIME};

    /* renamed from: c  reason: collision with root package name */
    private b f42925c;

    /* renamed from: d  reason: collision with root package name */
    private a f42926d;

    /* renamed from: e  reason: collision with root package name */
    private p6.a f42927e;

    /* renamed from: f  reason: collision with root package name */
    private final Map<String, TempSmartBean> f42928f = new TreeMap();

    /* renamed from: g  reason: collision with root package name */
    private final Map<String, AutomationTriggerBean> f42929g = new TreeMap();

    /* renamed from: h  reason: collision with root package name */
    private final List<AutomationTriggerBean> f42930h = new ArrayList();

    /* renamed from: i  reason: collision with root package name */
    private SmartTriggerTimeBean f42931i;

    /* renamed from: j  reason: collision with root package name */
    private final SingleLiveEvent2<List<TriggerActionClientBean>> f42932j = new SingleLiveEvent2<>();

    /* renamed from: k  reason: collision with root package name */
    private final SingleLiveEvent2<Boolean> f42933k = new SingleLiveEvent2<>();

    @Inject
    public SmartTriggerViewModel(m0 m0Var, b bVar, a aVar, p6.a aVar2) {
        super(m0Var);
        this.f42925c = bVar;
        this.f42926d = aVar;
        this.f42927e = aVar2;
    }

    private boolean A() {
        return this.f42925c.F();
    }

    private boolean B() {
        return this.f42925c.F();
    }

    private boolean C() {
        return this.f42925c.F();
    }

    private boolean D() {
        return this.f42925c.F() || this.f42925c.s() || this.f42925c.E() || this.f42925c.z();
    }

    private boolean E() {
        return false;
    }

    private String k(String str, Context context) {
        List<SimpleClientBean> b10 = this.f42925c.b();
        String str2 = "";
        if (!TextUtils.isEmpty(str) && b10 != null && !b10.isEmpty()) {
            for (SimpleClientBean next : b10) {
                if (str.equals(next.getMac())) {
                    String b11 = b7.a.b(context.getApplicationContext(), next.getName(), next.getClientType());
                    if (!TextUtils.isEmpty(b11)) {
                        str2 = b11;
                    }
                }
            }
        }
        return str2;
    }

    private String m(String str, EnumIotModuleType enumIotModuleType) {
        IotClientBean b10 = this.f42926d.b(str, enumIotModuleType);
        return b10 != null ? b10.getName() : "";
    }

    private boolean x(AutomationTriggerBean automationTriggerBean) {
        for (AutomationTriggerBean trigger_id : this.f42930h) {
            if (trigger_id.getTrigger_id().equals(automationTriggerBean.getTrigger_id())) {
                return true;
            }
        }
        return false;
    }

    private boolean z() {
        return this.f42925c.W() || this.f42925c.s() || this.f42925c.E() || this.f42925c.F() || this.f42925c.j0() || this.f42925c.z();
    }

    public boolean F() {
        return this.f42925c.v();
    }

    public void G(String str) {
        if (this.f42929g.get(str) != null) {
            this.f42929g.remove(str);
        }
    }

    public void H(List<TriggerActionClientBean> list) {
        this.f42932j.n(list);
    }

    public void I() {
        this.f42933k.n(Boolean.TRUE);
    }

    public void J(AutomationTriggerBean automationTriggerBean) {
        if (!x(automationTriggerBean)) {
            this.f42930h.add(automationTriggerBean);
        }
    }

    public void K(TempSmartBean tempSmartBean) {
        if (tempSmartBean.getTimeBean() != null) {
            this.f42931i = tempSmartBean.getTimeBean();
        } else {
            this.f42929g.put(tempSmartBean.getKey(), tempSmartBean.getTriggerBean());
        }
        this.f42928f.put(tempSmartBean.getKey(), tempSmartBean);
    }

    public void L(List<TempSmartBean> list) {
        this.f42928f.clear();
        for (TempSmartBean next : list) {
            this.f42928f.put(next.getKey(), next);
        }
    }

    public void g() {
        this.f42928f.clear();
        this.f42929g.clear();
        this.f42930h.clear();
        this.f42931i = null;
    }

    public void h() {
        this.f42931i = null;
    }

    public List<EnumIotCategoryType> i() {
        ArrayList arrayList = new ArrayList(Arrays.asList(f42924l));
        if (!z()) {
            arrayList.remove(EnumIotCategoryType.LIGHT);
        }
        if (!this.f42925c.Y()) {
            arrayList.remove(EnumIotCategoryType.LIGHT_STRIP);
        }
        if (!A()) {
            arrayList.remove(EnumIotCategoryType.LOCK);
        }
        if (!D()) {
            arrayList.remove(EnumIotCategoryType.SWITCH);
        }
        if (!E()) {
            arrayList.remove(EnumIotCategoryType.THERMOSTAT);
        }
        if (!B()) {
            arrayList.remove(EnumIotCategoryType.OCCUPANCY_TAG);
        }
        if (!C()) {
            arrayList.remove(EnumIotCategoryType.SENSOR);
        }
        if (!this.f42925c.G()) {
            arrayList.remove(EnumIotCategoryType.SECURITY);
        }
        if (this.f42925c.h()) {
            arrayList.remove(EnumIotCategoryType.NETWORK_DEVICE);
        }
        return arrayList;
    }

    public List<EnumIotCategoryType> j(List<TempSmartBean> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null && list.size() > 0) {
            for (TempSmartBean next : list) {
                AutomationTriggerBean triggerBean = next.getTriggerBean();
                if (!(triggerBean == null || triggerBean.getCategory() == null || arrayList.contains(triggerBean.getCategory()))) {
                    arrayList.add(triggerBean.getCategory());
                }
                if (next.getTimeBean() != null) {
                    arrayList.add(EnumIotCategoryType.TIME);
                }
            }
        }
        return arrayList;
    }

    public LiveData<List<TriggerActionClientBean>> l() {
        return this.f42932j;
    }

    public List<String> n(List<TempSmartBean> list) {
        TempSmartBean next;
        List<TriggerActionClientBean> iot_client_list;
        ArrayList arrayList = new ArrayList();
        if (list != null && !list.isEmpty()) {
            Iterator<TempSmartBean> it2 = list.iterator();
            while (it2.hasNext() && (next = it2.next()) != null) {
                if (next.getTimeBean() == null && (iot_client_list = next.getTriggerBean().getIot_client_list()) != null && iot_client_list.size() > 0) {
                    for (TriggerActionClientBean iot_client_id : iot_client_list) {
                        arrayList.add(iot_client_id.getIot_client_id());
                    }
                }
            }
            return arrayList;
        }
        return arrayList;
    }

    public LiveData<Boolean> o() {
        return this.f42933k;
    }

    public int p() {
        return this.f42927e.b();
    }

    public List<AutomationTriggerBean> q() {
        return new ArrayList(this.f42929g.values());
    }

    public List<TempSmartBean> r() {
        return new ArrayList(this.f42928f.values());
    }

    public List<AutomationTriggerBean> s() {
        return this.f42930h;
    }

    public SmartTriggerTimeBean t() {
        return this.f42931i;
    }

    public String u(Context context, EnumIotCategoryType enumIotCategoryType, String str, EnumIotModuleType enumIotModuleType, String str2) {
        int i10;
        if (enumIotCategoryType == EnumIotCategoryType.NETWORK_DEVICE) {
            String k10 = k(str, context);
            return !TextUtils.isEmpty(k10) ? k10 : str2;
        }
        if (enumIotCategoryType == EnumIotCategoryType.NOTIFICATION) {
            i10 = c.k.advanced_notifications;
        } else if (enumIotCategoryType == EnumIotCategoryType.SECURITY) {
            i10 = c.f.mp_iot_m6_automation_add_new_task_trigger_complete_security_title;
        } else {
            String m10 = m(str, enumIotModuleType);
            return !TextUtils.isEmpty(m10) ? m10 : str2;
        }
        return context.getString(i10);
    }

    public String v(Context context, AutomationTriggerBean automationTriggerBean) {
        if (automationTriggerBean.getIot_client_list() != null) {
            if (automationTriggerBean.getIot_client_list().size() > 1) {
                return context.getString("and".equals(automationTriggerBean.getLogic_type()) ? c.f.mp_iot_smart_trigger_all_trigger_devices : c.f.mp_iot_smart_trigger_any_trigger_device);
            } else if (automationTriggerBean.getIot_client_list().size() == 1) {
                String iot_client_id = automationTriggerBean.getIot_client_list().get(0).getIot_client_id();
                EnumIotModuleType module = automationTriggerBean.getIot_client_list().get(0).getModule();
                String name = automationTriggerBean.getIot_client_list().get(0).getName();
                if (!TextUtils.isEmpty(name)) {
                    return name;
                }
                return u(context, automationTriggerBean.getCategory(), iot_client_id, module, automationTriggerBean.getTrigger_name());
            }
        }
        return "";
    }

    public boolean w(EnumIotCategoryType enumIotCategoryType) {
        return i().contains(enumIotCategoryType);
    }

    public boolean y() {
        return this.f42925c.J();
    }
}
