package com.tplink.apps.feature.smart.smartaction.schedule.viewmodel;

import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.apps.architecture.BaseSavedStateViewModel;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.data.smartaction.model.automation.AutomationListBean;
import com.tplink.apps.data.smartaction.model.automation.AutomationTaskBean;
import com.tplink.apps.data.smartaction.model.automation.AutomationTriggerBean;
import com.tplink.apps.data.smartaction.model.shortcut.ShortcutActionBean;
import com.tplink.apps.design.c;
import com.tplink.apps.extensions.livedata.SingleLiveEvent2;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.feature.smart.smartaction.c;
import com.tplink.apps.feature.smart.smartaction.extension.IoTSmartActionExtensionsKt;
import dagger.hilt.android.lifecycle.HiltViewModel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import javax.inject.Inject;
import k5.b;
import p6.a;

@HiltViewModel
public class SmartClientScheduleViewModel extends BaseSavedStateViewModel {

    /* renamed from: c  reason: collision with root package name */
    private final a f42673c;

    /* renamed from: d  reason: collision with root package name */
    private b f42674d;

    /* renamed from: e  reason: collision with root package name */
    private final List<AutomationTaskBean> f42675e = new ArrayList();

    /* renamed from: f  reason: collision with root package name */
    private final d0<List<AutomationTaskBean>> f42676f;

    /* renamed from: g  reason: collision with root package name */
    private final d0<List<AutomationTaskBean>> f42677g;

    /* renamed from: h  reason: collision with root package name */
    private final SingleLiveEvent2<Boolean> f42678h;

    /* renamed from: i  reason: collision with root package name */
    private final f0<Boolean> f42679i;

    /* renamed from: j  reason: collision with root package name */
    private final f0<Boolean> f42680j;

    /* renamed from: k  reason: collision with root package name */
    private final f0<Void> f42681k;

    /* renamed from: l  reason: collision with root package name */
    private int f42682l;

    /* renamed from: m  reason: collision with root package name */
    private int f42683m;

    @Inject
    public SmartClientScheduleViewModel(m0 m0Var, a aVar, b bVar) {
        super(m0Var);
        d0<List<AutomationTaskBean>> d0Var = new d0<>();
        this.f42676f = d0Var;
        d0<List<AutomationTaskBean>> d0Var2 = new d0<>();
        this.f42677g = d0Var2;
        this.f42678h = new SingleLiveEvent2<>();
        this.f42679i = new f0<>();
        this.f42680j = new f0<>();
        this.f42681k = new f0<>();
        this.f42682l = -1;
        this.f42683m = 25;
        this.f42673c = aVar;
        this.f42674d = bVar;
        d0Var.r(aVar.e(), new e(this));
        d0Var2.r(aVar.e(), new f(this));
    }

    private void D(List<AutomationTaskBean> list) {
        if (list != null) {
            this.f42675e.clear();
            for (AutomationTaskBean next : list) {
                if (IoTSmartActionExtensionsKt.b(next)) {
                    this.f42675e.add(next);
                }
            }
        }
    }

    private List<AutomationTaskBean> J() {
        return this.f42673c.o();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S(io.reactivex.disposables.b bVar) throws Exception {
        this.f42678h.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T(AutomationTaskBean automationTaskBean) throws Exception {
        I();
        this.f42678h.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U(Throwable th2) throws Exception {
        this.f42678h.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V(AutomationListBean automationListBean) throws Exception {
        this.f42682l = automationListBean.getScheduleCountMax();
        this.f42683m = automationListBean.getAutomationCountMax();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W(io.reactivex.disposables.b bVar) throws Exception {
        this.f42680j.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X() throws Exception {
        this.f42680j.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y(Throwable th2) throws Exception {
        this.f42680j.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z(io.reactivex.disposables.b bVar) throws Exception {
        this.f42680j.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a0() throws Exception {
        this.f42680j.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b0(Throwable th2) throws Exception {
        this.f42680j.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c0() throws Exception {
        this.f42680j.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d0(Throwable th2) throws Exception {
        this.f42680j.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e0(io.reactivex.disposables.b bVar) throws Exception {
        this.f42680j.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f0(k kVar) {
        if (kVar != null && kVar.c() != null) {
            D((List) kVar.c());
            this.f42676f.n(this.f42675e);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g0(k kVar) {
        if (kVar != null) {
            this.f42677g.n((List) kVar.c());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h0(io.reactivex.disposables.b bVar) throws Exception {
        this.f42679i.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i0() throws Exception {
        this.f42679i.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j0(Throwable th2) throws Exception {
        this.f42679i.n(Boolean.FALSE);
    }

    private boolean z(IotClientBean iotClientBean, AutomationTaskBean automationTaskBean) {
        List<AutomationTriggerBean> trigger_list = automationTaskBean.getTrigger_list();
        if (trigger_list.isEmpty() || trigger_list.get(0).getIot_client_list().isEmpty()) {
            return false;
        }
        return Objects.equals(iotClientBean.getIot_client_id(), automationTaskBean.getTrigger_list().get(0).getIot_client_list().get(0).getIot_client_id());
    }

    public boolean A(int i10, int i11) {
        if (this.f42675e.isEmpty()) {
            return false;
        }
        for (AutomationTaskBean next : this.f42675e) {
            if (i10 == next.getFrom_time() && (next.getRepeat_time() & i11) != 0) {
                return true;
            }
        }
        return false;
    }

    public boolean B(int i10, int i11, AutomationTaskBean automationTaskBean) {
        if (this.f42675e.isEmpty()) {
            return false;
        }
        for (AutomationTaskBean next : this.f42675e) {
            if (i10 == next.getFrom_time() && (next.getRepeat_time() & i11) != 0 && !Objects.equals(next.getTask_id(), automationTaskBean.getTask_id())) {
                return true;
            }
        }
        return false;
    }

    public List<AutomationTaskBean> C(IotClientBean iotClientBean, List<AutomationTaskBean> list) {
        ArrayList arrayList = new ArrayList();
        if (!(list == null || iotClientBean == null)) {
            for (AutomationTaskBean next : list) {
                if (z(iotClientBean, next)) {
                    arrayList.add(next);
                }
            }
        }
        return arrayList;
    }

    public String E(Context context, int i10) {
        boolean z10;
        boolean z11;
        ArrayList<String> arrayList = new ArrayList<>();
        if ((i10 & 1) > 0) {
            arrayList.add(context.getString(c.k.parent_control_time_control_sunday));
            z10 = true;
        } else {
            z10 = false;
        }
        if ((i10 & 2) > 0) {
            arrayList.add(context.getString(c.k.parent_control_time_control_monday));
        }
        if ((i10 & 4) > 0) {
            arrayList.add(context.getString(c.k.parent_control_time_control_tuesday));
        }
        if ((i10 & 8) > 0) {
            arrayList.add(context.getString(c.k.parent_control_time_control_wednesday));
        }
        if ((i10 & 16) > 0) {
            arrayList.add(context.getString(c.k.parent_control_time_control_thursday));
        }
        if ((i10 & 32) > 0) {
            arrayList.add(context.getString(c.k.parent_control_time_control_friday));
        }
        if ((i10 & 64) > 0) {
            arrayList.add(context.getString(c.k.parent_control_time_control_saturday));
            z11 = true;
        } else {
            z11 = false;
        }
        if (arrayList.isEmpty()) {
            return "";
        }
        if (arrayList.size() == 7) {
            return context.getString(c.f.mp_iot_family_care_time_mode_daily);
        }
        if (arrayList.size() == 5 && !z10 && !z11) {
            return context.getString(c.f.mp_iot_smart_device_schedule_repeat_every_weekday);
        }
        if (arrayList.size() == 2 && z10 && z11) {
            return context.getString(c.f.mp_iot_smart_device_schedule_repeat_every_weekend);
        }
        StringBuilder sb2 = new StringBuilder();
        for (String append : arrayList) {
            sb2.append(append);
            sb2.append(", ");
        }
        sb2.deleteCharAt(sb2.length() - 2);
        return context.getString(c.f.mp_iot_common_every_week_day, new Object[]{sb2.toString()});
    }

    public LiveData<Boolean> F() {
        return this.f42678h;
    }

    public int G() {
        int i10 = this.f42683m;
        if (i10 <= 0) {
            return 25;
        }
        return i10;
    }

    public LiveData<List<AutomationTaskBean>> H() {
        return this.f42677g;
    }

    public void I() {
        this.f42673c.i().doOnNext(new a(this)).subscribe();
    }

    public LiveData<Boolean> K() {
        return this.f42680j;
    }

    public LiveData<Boolean> L() {
        return this.f42679i;
    }

    public int M() {
        int i10 = this.f42682l;
        if (i10 <= 0) {
            return 25;
        }
        return i10;
    }

    public List<AutomationTaskBean> N() {
        return this.f42675e;
    }

    public LiveData<List<AutomationTaskBean>> O() {
        return this.f42676f;
    }

    public boolean P() {
        return this.f42683m <= 0 ? J().size() >= 25 : J().size() >= this.f42683m;
    }

    public boolean Q() {
        return this.f42674d.J();
    }

    public boolean R() {
        return this.f42682l <= 0 ? J().size() + N().size() >= 25 : N().size() >= this.f42682l;
    }

    public void k0(ShortcutActionBean shortcutActionBean) {
        this.f42673c.m(shortcutActionBean).R(new m(this)).L0(new n(this), new o(this));
    }

    public void l0(AutomationTaskBean automationTaskBean) {
        this.f42673c.h(automationTaskBean).R(new p(this)).L0(new q(this), new r(this));
    }

    public void m0(AutomationTaskBean automationTaskBean, ShortcutActionBean shortcutActionBean) {
        io.reactivex.a.l0(this.f42673c.h(automationTaskBean), this.f42673c.m(shortcutActionBean)).R(new j(this)).M(new k(this)).O(new l(this)).J0();
    }

    public void n0(AutomationTaskBean automationTaskBean) {
        AutomationTaskBean clone = automationTaskBean.clone();
        clone.setIs_enable(!automationTaskBean.is_enable());
        l0(clone);
    }

    public void o0(AutomationTaskBean automationTaskBean) {
        this.f42673c.k(Collections.singletonList(automationTaskBean.clone())).R(new b(this)).L0(new c(this), new d(this));
    }

    public void p0(List<AutomationTaskBean> list) {
        if (list != null) {
            this.f42675e.clear();
            this.f42675e.addAll(list);
        }
    }

    public void y(AutomationTaskBean automationTaskBean) {
        this.f42673c.n(automationTaskBean).doOnSubscribe(new g(this)).doOnNext(new h(this)).doOnError(new i(this)).subscribe();
    }
}
