package com.tplink.apps.feature.smart.smartaction.action.viewmodel;

import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.apps.architecture.BaseSavedStateViewModel;
import com.tplink.apps.data.iot.client.model.EnumIotCategoryType;
import com.tplink.apps.data.iot.client.model.EnumIotModuleType;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.data.iot.client.model.base.IotLightBean;
import com.tplink.apps.data.iot.client.model.base.IotLightStripBean;
import com.tplink.apps.data.iot.client.model.base.LightingEffectBean;
import com.tplink.apps.data.iot.client.model.network.SimpleClientBean;
import com.tplink.apps.data.smartaction.model.automation.TriggerActionClientBean;
import com.tplink.apps.data.smartaction.model.shortcut.ShortcutActionBean;
import com.tplink.apps.design.c;
import com.tplink.apps.extensions.livedata.SingleLiveEvent2;
import com.tplink.apps.feature.smart.smartaction.base.bean.TempSmartBean;
import com.tplink.apps.feature.smart.smartaction.c;
import dagger.hilt.android.lifecycle.HiltViewModel;
import io.reactivex.z;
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
public class SmartActionViewModel extends BaseSavedStateViewModel {

    /* renamed from: m  reason: collision with root package name */
    private static final EnumIotCategoryType[] f42348m;

    /* renamed from: n  reason: collision with root package name */
    private static final EnumIotCategoryType[] f42349n;

    /* renamed from: o  reason: collision with root package name */
    public static final int f42350o = 5;

    /* renamed from: c  reason: collision with root package name */
    private b f42351c;

    /* renamed from: d  reason: collision with root package name */
    private a f42352d;

    /* renamed from: e  reason: collision with root package name */
    private p6.a f42353e;

    /* renamed from: f  reason: collision with root package name */
    private final Map<String, TempSmartBean> f42354f = new TreeMap();

    /* renamed from: g  reason: collision with root package name */
    private final Map<String, ShortcutActionBean> f42355g = new TreeMap();

    /* renamed from: h  reason: collision with root package name */
    private final List<ShortcutActionBean> f42356h = new ArrayList();

    /* renamed from: i  reason: collision with root package name */
    private final f0<Boolean> f42357i = new f0<>();

    /* renamed from: j  reason: collision with root package name */
    private final SingleLiveEvent2<List<TriggerActionClientBean>> f42358j = new SingleLiveEvent2<>();

    /* renamed from: k  reason: collision with root package name */
    private final SingleLiveEvent2<TempSmartBean> f42359k = new SingleLiveEvent2<>();

    /* renamed from: l  reason: collision with root package name */
    private final SingleLiveEvent2<Boolean> f42360l = new SingleLiveEvent2<>();

    static {
        EnumIotCategoryType enumIotCategoryType = EnumIotCategoryType.LIGHT;
        EnumIotCategoryType enumIotCategoryType2 = EnumIotCategoryType.LIGHT_STRIP;
        EnumIotCategoryType enumIotCategoryType3 = EnumIotCategoryType.LOCK;
        EnumIotCategoryType enumIotCategoryType4 = EnumIotCategoryType.SWITCH;
        EnumIotCategoryType enumIotCategoryType5 = EnumIotCategoryType.THERMOSTAT;
        EnumIotCategoryType enumIotCategoryType6 = EnumIotCategoryType.NETWORK_DEVICE;
        f42348m = new EnumIotCategoryType[]{enumIotCategoryType, enumIotCategoryType2, enumIotCategoryType3, enumIotCategoryType4, enumIotCategoryType5, enumIotCategoryType6, EnumIotCategoryType.NOTIFICATION};
        f42349n = new EnumIotCategoryType[]{enumIotCategoryType, enumIotCategoryType2, enumIotCategoryType3, enumIotCategoryType4, enumIotCategoryType5, enumIotCategoryType6};
    }

    @Inject
    public SmartActionViewModel(m0 m0Var, b bVar, a aVar, p6.a aVar2) {
        super(m0Var);
        this.f42351c = bVar;
        this.f42352d = aVar;
        this.f42353e = aVar2;
    }

    private boolean F(ShortcutActionBean shortcutActionBean) {
        for (ShortcutActionBean action_id : this.f42356h) {
            if (action_id.getAction_id().equals(shortcutActionBean.getAction_id())) {
                return true;
            }
        }
        return false;
    }

    private boolean I() {
        return this.f42351c.W() || this.f42351c.s() || this.f42351c.E() || this.f42351c.F() || this.f42351c.j0() || this.f42351c.z();
    }

    private boolean J() {
        return this.f42351c.F();
    }

    private boolean K() {
        return this.f42351c.F() || this.f42351c.s() || this.f42351c.E() || this.f42351c.z();
    }

    private boolean L() {
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q() throws Exception {
        this.f42357i.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R(Throwable th2) throws Exception {
        this.f42357i.n(Boolean.FALSE);
    }

    private String o(String str) {
        List<SimpleClientBean> b10 = this.f42351c.b();
        String str2 = "";
        if (!TextUtils.isEmpty(str) && b10 != null && !b10.isEmpty()) {
            for (SimpleClientBean next : b10) {
                if (str.equals(next.getMac())) {
                    String name = next.getName();
                    if (!TextUtils.isEmpty(name)) {
                        str2 = name;
                    }
                }
            }
        }
        return str2;
    }

    private int p(TriggerActionClientBean triggerActionClientBean) {
        IotClientBean b10;
        if (triggerActionClientBean == null || triggerActionClientBean.getCategory() == null || (b10 = this.f42352d.b(triggerActionClientBean.getIot_client_id(), triggerActionClientBean.getModule())) == null) {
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

    private int q(TriggerActionClientBean triggerActionClientBean) {
        IotClientBean b10;
        if (triggerActionClientBean == null || triggerActionClientBean.getCategory() == null || (b10 = this.f42352d.b(triggerActionClientBean.getIot_client_id(), triggerActionClientBean.getModule())) == null) {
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

    private String s(String str, EnumIotModuleType enumIotModuleType) {
        IotClientBean b10 = this.f42352d.b(str, enumIotModuleType);
        return b10 != null ? b10.getName() : "";
    }

    private int x(List<TriggerActionClientBean> list) {
        if (list == null || list.isEmpty()) {
            return 2700;
        }
        int q10 = q(list.get(0));
        for (int i10 = 1; i10 < list.size(); i10++) {
            int p10 = p(list.get(i10));
            if (q10 < p10) {
                q10 = p10;
            }
        }
        return q10;
    }

    public List<EnumIotCategoryType> A() {
        ArrayList arrayList = new ArrayList(Arrays.asList(f42349n));
        if (!I()) {
            arrayList.remove(EnumIotCategoryType.LIGHT);
        }
        if (!this.f42351c.Y()) {
            arrayList.remove(EnumIotCategoryType.LIGHT_STRIP);
        }
        if (!J()) {
            arrayList.remove(EnumIotCategoryType.LOCK);
        }
        if (!K()) {
            arrayList.remove(EnumIotCategoryType.SWITCH);
        }
        if (!L()) {
            arrayList.remove(EnumIotCategoryType.THERMOSTAT);
        }
        if (!M()) {
            arrayList.remove(EnumIotCategoryType.NETWORK_DEVICE);
        }
        return arrayList;
    }

    public List<TempSmartBean> B() {
        return new ArrayList(this.f42354f.values());
    }

    public List<ShortcutActionBean> C() {
        return this.f42356h;
    }

    public String D(Context context, EnumIotCategoryType enumIotCategoryType, String str, EnumIotModuleType enumIotModuleType, String str2) {
        int i10;
        if (enumIotCategoryType == EnumIotCategoryType.NETWORK_DEVICE) {
            String o10 = o(str);
            return !TextUtils.isEmpty(o10) ? o10 : str2;
        }
        if (enumIotCategoryType == EnumIotCategoryType.NOTIFICATION) {
            i10 = c.k.advanced_notifications;
        } else if (enumIotCategoryType == EnumIotCategoryType.SECURITY) {
            i10 = c.f.mp_iot_m6_automation_add_new_task_trigger_complete_security_title;
        } else {
            String s10 = s(str, enumIotModuleType);
            return !TextUtils.isEmpty(s10) ? s10 : str2;
        }
        return context.getString(i10);
    }

    public boolean E(EnumIotCategoryType enumIotCategoryType) {
        return l().contains(enumIotCategoryType);
    }

    public boolean G() {
        return this.f42351c.e();
    }

    public boolean H() {
        return this.f42351c.J();
    }

    public boolean M() {
        return this.f42351c.v();
    }

    public boolean N() {
        return this.f42351c.O();
    }

    public boolean O(EnumIotCategoryType enumIotCategoryType) {
        return A().contains(enumIotCategoryType);
    }

    public boolean P(TempSmartBean tempSmartBean) {
        if (EnumIotCategoryType.LIGHT.equals(tempSmartBean.getActionBean().getCategory())) {
            return true;
        }
        List<TriggerActionClientBean> iot_client_list = tempSmartBean.getActionBean().getIot_client_list();
        int w10 = w(iot_client_list);
        int x10 = x(iot_client_list);
        return x10 > 0 && w10 > x10;
    }

    public void S(String str) {
        if (this.f42355g.get(str) != null) {
            this.f42355g.remove(str);
        }
    }

    public void T() {
        this.f42360l.n(Boolean.TRUE);
    }

    public void U(TempSmartBean tempSmartBean) {
        this.f42359k.n(tempSmartBean);
    }

    public void V(List<TriggerActionClientBean> list) {
        this.f42358j.n(list);
    }

    public void W(ShortcutActionBean shortcutActionBean) {
        if (!F(shortcutActionBean)) {
            this.f42356h.add(shortcutActionBean);
        }
    }

    public void X(TempSmartBean tempSmartBean) {
        this.f42354f.put(tempSmartBean.getKey(), tempSmartBean);
        this.f42355g.put(tempSmartBean.getKey(), tempSmartBean.getActionBean());
    }

    public void Y(List<TempSmartBean> list) {
        this.f42354f.clear();
        for (TempSmartBean next : list) {
            this.f42354f.put(next.getKey(), next);
        }
    }

    public void i() {
        this.f42354f.clear();
        this.f42355g.clear();
        this.f42356h.clear();
    }

    public int j() {
        return this.f42353e.a();
    }

    public String k(Context context, ShortcutActionBean shortcutActionBean) {
        if (shortcutActionBean.getIot_client_list() != null) {
            if (shortcutActionBean.getIot_client_list().size() > 1) {
                return context.getString(c.f.mp_iot_smart_action_setting_multi_devices);
            }
            if (shortcutActionBean.getIot_client_list().size() == 1) {
                String iot_client_id = shortcutActionBean.getIot_client_list().get(0).getIot_client_id();
                EnumIotModuleType module = shortcutActionBean.getIot_client_list().get(0).getModule();
                String name = shortcutActionBean.getIot_client_list().get(0).getName();
                if (!TextUtils.isEmpty(name)) {
                    return name;
                }
                return D(context, shortcutActionBean.getCategory(), iot_client_id, module, shortcutActionBean.getAction_name());
            }
        }
        return "";
    }

    public List<EnumIotCategoryType> l() {
        ArrayList arrayList = new ArrayList(Arrays.asList(f42348m));
        if (!I()) {
            arrayList.remove(EnumIotCategoryType.LIGHT);
        }
        if (!this.f42351c.Y()) {
            arrayList.remove(EnumIotCategoryType.LIGHT_STRIP);
        }
        if (!J()) {
            arrayList.remove(EnumIotCategoryType.LOCK);
        }
        if (!K()) {
            arrayList.remove(EnumIotCategoryType.SWITCH);
        }
        if (!L()) {
            arrayList.remove(EnumIotCategoryType.THERMOSTAT);
        }
        if (!M()) {
            arrayList.remove(EnumIotCategoryType.NETWORK_DEVICE);
        }
        return arrayList;
    }

    public void m() {
        z.just(Boolean.TRUE).doOnComplete(new a(this)).doOnError(new b(this)).subscribe();
    }

    public LiveData<Boolean> n() {
        return this.f42357i;
    }

    public LiveData<List<TriggerActionClientBean>> r() {
        return this.f42358j;
    }

    public List<String> t(List<TempSmartBean> list) {
        ShortcutActionBean actionBean;
        ArrayList arrayList = new ArrayList();
        if (list != null && !list.isEmpty()) {
            Iterator<TempSmartBean> it2 = list.iterator();
            while (it2.hasNext() && (actionBean = it2.next().getActionBean()) != null) {
                List<TriggerActionClientBean> iot_client_list = actionBean.getIot_client_list();
                if (iot_client_list != null && !iot_client_list.isEmpty()) {
                    for (TriggerActionClientBean iot_client_id : iot_client_list) {
                        arrayList.add(iot_client_id.getIot_client_id());
                    }
                }
            }
            return arrayList;
        }
        return arrayList;
    }

    public LiveData<Boolean> u() {
        return this.f42360l;
    }

    public LiveData<TempSmartBean> v() {
        return this.f42359k;
    }

    public int w(List<TriggerActionClientBean> list) {
        if (list == null || list.isEmpty()) {
            return 6500;
        }
        int p10 = p(list.get(0));
        for (int i10 = 1; i10 < list.size(); i10++) {
            int p11 = p(list.get(i10));
            if (p10 > p11) {
                p10 = p11;
            }
        }
        return p10;
    }

    public List<LightingEffectBean> y(TempSmartBean tempSmartBean) {
        if (tempSmartBean == null) {
            return s8.a.d();
        }
        ShortcutActionBean actionBean = tempSmartBean.getActionBean();
        if (actionBean == null) {
            return s8.a.d();
        }
        List<TriggerActionClientBean> iot_client_list = actionBean.getIot_client_list();
        if (iot_client_list == null || iot_client_list.isEmpty()) {
            return s8.a.d();
        }
        for (TriggerActionClientBean module : iot_client_list) {
            if (EnumIotModuleType.TPRA.equals(module.getModule())) {
                return s8.a.a();
            }
        }
        return s8.a.d();
    }

    public List<ShortcutActionBean> z() {
        return new ArrayList(this.f42355g.values());
    }
}
