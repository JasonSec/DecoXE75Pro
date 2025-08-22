package com.tplink.apps.feature.smart.smartaction.automation.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import com.tplink.apps.architecture.BaseSavedStateViewModel;
import com.tplink.apps.data.smartaction.model.automation.AutomationHistoryBean;
import com.tplink.apps.data.smartaction.model.automation.AutomationHistoryListBean;
import com.tplink.apps.data.smartaction.model.automation.AutomationListBean;
import com.tplink.apps.data.smartaction.model.automation.AutomationTaskBean;
import com.tplink.apps.data.smartaction.model.automation.AutomationTriggerBean;
import com.tplink.apps.data.smartaction.model.shortcut.ShortcutActionBean;
import com.tplink.apps.extensions.livedata.SingleLiveEvent2;
import com.tplink.apps.feature.smart.smartaction.trigger.bean.SmartTriggerTimeBean;
import dagger.hilt.android.lifecycle.HiltViewModel;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import javax.inject.Inject;
import k5.b;
import p6.a;

@HiltViewModel
public class SmartAutomationViewModel extends BaseSavedStateViewModel {

    /* renamed from: p  reason: collision with root package name */
    public static final int f42449p = 25;

    /* renamed from: c  reason: collision with root package name */
    private a f42450c;

    /* renamed from: d  reason: collision with root package name */
    private b f42451d;

    /* renamed from: e  reason: collision with root package name */
    private final AutomationTaskBean f42452e = new AutomationTaskBean();

    /* renamed from: f  reason: collision with root package name */
    private final AutomationTaskBean f42453f = new AutomationTaskBean();

    /* renamed from: g  reason: collision with root package name */
    private final List<ShortcutActionBean> f42454g = new ArrayList();

    /* renamed from: h  reason: collision with root package name */
    private final List<AutomationTriggerBean> f42455h = new ArrayList();

    /* renamed from: i  reason: collision with root package name */
    private final SingleLiveEvent2<AutomationListBean> f42456i = new SingleLiveEvent2<>();

    /* renamed from: j  reason: collision with root package name */
    private final SingleLiveEvent2<Boolean> f42457j = new SingleLiveEvent2<>();

    /* renamed from: k  reason: collision with root package name */
    private final SingleLiveEvent2<Boolean> f42458k = new SingleLiveEvent2<>();

    /* renamed from: l  reason: collision with root package name */
    private final SingleLiveEvent2<AutomationHistoryListBean> f42459l = new SingleLiveEvent2<>();

    /* renamed from: m  reason: collision with root package name */
    private final SingleLiveEvent2<Boolean> f42460m = new SingleLiveEvent2<>();

    /* renamed from: n  reason: collision with root package name */
    public final SingleLiveEvent2<Boolean> f42461n = new SingleLiveEvent2<>();

    /* renamed from: o  reason: collision with root package name */
    private final SingleLiveEvent2<Boolean> f42462o = new SingleLiveEvent2<>();

    @Inject
    public SmartAutomationViewModel(m0 m0Var, a aVar, b bVar) {
        super(m0Var);
        this.f42450c = aVar;
        this.f42451d = bVar;
    }

    private boolean H(List<ShortcutActionBean> list, List<ShortcutActionBean> list2) {
        ArrayList arrayList = new ArrayList();
        for (ShortcutActionBean action_id : list) {
            arrayList.add(action_id.getAction_id());
        }
        for (ShortcutActionBean action_id2 : list2) {
            if (!arrayList.contains(action_id2.getAction_id())) {
                return false;
            }
        }
        return true;
    }

    private boolean I(List<AutomationTriggerBean> list, List<AutomationTriggerBean> list2) {
        ArrayList arrayList = new ArrayList();
        for (AutomationTriggerBean trigger_id : list) {
            arrayList.add(trigger_id.getTrigger_id());
        }
        for (AutomationTriggerBean trigger_id2 : list2) {
            if (!arrayList.contains(trigger_id2.getTrigger_id())) {
                return false;
            }
        }
        return true;
    }

    private boolean K() {
        return (this.f42453f.getTask_name().equals(this.f42452e.getTask_name()) && this.f42453f.is_enable() == this.f42452e.is_enable() && this.f42453f.getTask_mode().equals(this.f42452e.getTask_mode()) && this.f42453f.getFrom_time() == this.f42452e.getFrom_time() && this.f42453f.getTo_time() == this.f42452e.getTo_time() && this.f42453f.getRepeat_time() == this.f42452e.getRepeat_time()) ? false : true;
    }

    private boolean L(ShortcutActionBean shortcutActionBean) {
        for (ShortcutActionBean action_id : this.f42454g) {
            if (action_id.getAction_id().equals(shortcutActionBean.getAction_id())) {
                return true;
            }
        }
        return false;
    }

    private boolean M(AutomationTriggerBean automationTriggerBean) {
        for (AutomationTriggerBean trigger_id : this.f42455h) {
            if (trigger_id.getTrigger_id().equals(automationTriggerBean.getTrigger_id())) {
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P(Throwable th2) throws Exception {
        this.f42459l.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q(Throwable th2) throws Exception {
        this.f42456i.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R() throws Exception {
        this.f42457j.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S(Throwable th2) throws Exception {
        this.f42457j.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T() throws Exception {
        this.f42460m.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U(Throwable th2) throws Exception {
        this.f42460m.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V() throws Exception {
        this.f42458k.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W(Throwable th2) throws Exception {
        this.f42458k.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X(AutomationTaskBean automationTaskBean) throws Exception {
        this.f42462o.n(Boolean.TRUE);
        y();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y(Throwable th2) throws Exception {
        this.f42462o.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z() throws Exception {
        this.f42462o.n(Boolean.TRUE);
        y();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a0(Throwable th2) throws Exception {
        this.f42462o.n(Boolean.FALSE);
    }

    private void p0() {
        ArrayList<AutomationTriggerBean> arrayList = new ArrayList<>();
        ArrayList<AutomationTriggerBean> arrayList2 = new ArrayList<>();
        ArrayList<ShortcutActionBean> arrayList3 = new ArrayList<>();
        ArrayList<ShortcutActionBean> arrayList4 = new ArrayList<>();
        for (AutomationTriggerBean next : this.f42452e.getTrigger_list()) {
            next.setTask_id(this.f42452e.getTask_id());
            if (next.getTrigger_id() != null && !M(next)) {
                arrayList.add(next);
            } else if (next.getTrigger_id() == null) {
                arrayList2.add(next);
            }
        }
        for (ShortcutActionBean next2 : this.f42452e.getAction_list()) {
            next2.setTask_id(this.f42452e.getTask_id());
            if (next2.getAction_id() != null && !L(next2)) {
                arrayList3.add(next2);
            } else if (next2.getAction_id() == null) {
                arrayList4.add(next2);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        if (!this.f42455h.isEmpty()) {
            if (I(this.f42455h, this.f42453f.getTrigger_list()) && arrayList2.size() >= 1) {
                arrayList5.add(this.f42450c.q((AutomationTriggerBean) arrayList2.get(0)));
                arrayList2.remove(0);
            }
            arrayList5.add(this.f42450c.d(this.f42452e.getTask_id(), this.f42455h).d1());
        }
        if (!arrayList2.isEmpty()) {
            for (AutomationTriggerBean q10 : arrayList2) {
                arrayList5.add(this.f42450c.q(q10));
            }
        }
        if (!arrayList.isEmpty()) {
            for (AutomationTriggerBean c10 : arrayList) {
                arrayList5.add(this.f42450c.c(c10).d1());
            }
        }
        if (!this.f42454g.isEmpty()) {
            if (H(this.f42454g, this.f42453f.getAction_list()) && arrayList4.size() >= 1) {
                arrayList5.add(this.f42450c.l((ShortcutActionBean) arrayList4.get(0)).d1());
                arrayList4.remove(0);
            }
            arrayList5.add(this.f42450c.f(this.f42452e.getTask_id(), this.f42454g).d1());
        }
        if (!arrayList4.isEmpty()) {
            for (ShortcutActionBean l10 : arrayList4) {
                arrayList5.add(this.f42450c.l(l10).d1());
            }
        }
        if (!arrayList3.isEmpty()) {
            for (ShortcutActionBean m10 : arrayList3) {
                arrayList5.add(this.f42450c.m(m10).d1());
            }
        }
        if (K()) {
            this.f42453f.merge(this.f42452e);
            arrayList5.add(this.f42450c.h(this.f42453f).d1());
        }
        z.concat(arrayList5).doOnComplete(new g(this)).doOnError(new h(this)).subscribe();
    }

    public LiveData<Boolean> A() {
        return this.f42462o;
    }

    public LiveData<Boolean> B() {
        return this.f42461n;
    }

    public LiveData<Boolean> C() {
        return this.f42457j;
    }

    public AutomationTaskBean D() {
        return this.f42453f;
    }

    public LiveData<Boolean> E() {
        return this.f42460m;
    }

    public LiveData<Boolean> F() {
        return this.f42458k;
    }

    public AutomationTaskBean G() {
        return this.f42452e;
    }

    public boolean J() {
        return z().size() >= 25;
    }

    public boolean N() {
        return K() || !this.f42455h.isEmpty() || !this.f42452e.getTrigger_list().isEmpty() || !this.f42454g.isEmpty() || !this.f42452e.getAction_list().isEmpty() || this.f42453f.is_enable() != this.f42452e.is_enable();
    }

    public boolean O() {
        return this.f42451d.J();
    }

    public void b0(AutomationTaskBean automationTaskBean) {
        this.f42450c.h(automationTaskBean).L0(new m(this), new n(this));
    }

    public String c0(AutomationHistoryBean automationHistoryBean) {
        List<AutomationTaskBean> z10 = z();
        if (automationHistoryBean.getTaskId() == null) {
            return automationHistoryBean.getTaskName();
        }
        if (z10 != null && !z10.isEmpty()) {
            for (AutomationTaskBean next : z10) {
                if (next != null && next.getTask_id() != null && next.getTask_id().equals(automationHistoryBean.getTaskId())) {
                    return next.getTask_name();
                }
            }
        }
        return automationHistoryBean.getTaskName();
    }

    public void d0(boolean z10, List<AutomationHistoryBean> list) {
        if (list == null) {
            list = new ArrayList<>();
        }
        this.f42450c.j(z10, list).L0(new b(this), new c(this));
    }

    public void e0(List<AutomationTaskBean> list) {
        this.f42450c.k(list).L0(new k(this), new l(this));
    }

    public void f0() {
        this.f42461n.n(Boolean.TRUE);
    }

    public void g0(AutomationTaskBean automationTaskBean) {
        this.f42453f.merge(automationTaskBean);
        this.f42452e.merge(automationTaskBean);
        this.f42452e.setAction_list(new ArrayList());
        this.f42452e.setTrigger_list(new ArrayList());
    }

    public void h0(List<ShortcutActionBean> list) {
        this.f42454g.clear();
        this.f42454g.addAll(list);
    }

    public void i0(List<AutomationTriggerBean> list) {
        this.f42455h.clear();
        this.f42455h.addAll(list);
    }

    public void j0(List<ShortcutActionBean> list) {
        this.f42452e.setAction_list(list);
    }

    public void k0(String str) {
        this.f42452e.setTask_name(str);
    }

    public void l0(boolean z10) {
        this.f42452e.setIs_enable(z10);
    }

    public void m0(List<AutomationTriggerBean> list) {
        this.f42452e.setTrigger_list(list);
    }

    public void n0(SmartTriggerTimeBean smartTriggerTimeBean) {
        if (smartTriggerTimeBean != null) {
            this.f42452e.setTask_mode(smartTriggerTimeBean.getTaskMode());
            this.f42452e.setFrom_time(smartTriggerTimeBean.getFromTime());
            this.f42452e.setTo_time(smartTriggerTimeBean.getToTime());
            this.f42452e.setRepeat_time(smartTriggerTimeBean.getRepeatTime());
        }
    }

    public void o0(String str) {
        if (str.equals("automation_mode_create")) {
            if (this.f42452e.getTask_mode() == null) {
                this.f42452e.setTask_mode("all_day");
                this.f42452e.setRepeat_time(127);
            }
            this.f42452e.setIs_enable(true);
            this.f42450c.n(this.f42452e).doOnNext(new i(this)).doOnError(new j(this)).subscribe();
            return;
        }
        p0();
    }

    public void s() {
        this.f42453f.setIs_enable(false);
        this.f42453f.setRepeat_time(0);
        this.f42453f.setSubType("automation");
        this.f42453f.setAction_list(new ArrayList());
        this.f42453f.setTrigger_list(new ArrayList());
        this.f42453f.setTask_id((String) null);
        this.f42453f.setTask_mode((String) null);
        this.f42453f.setTask_name((String) null);
        this.f42453f.setTo_time(0);
        this.f42453f.setFrom_time(0);
        this.f42452e.setIs_enable(false);
        this.f42452e.setRepeat_time(0);
        this.f42452e.setSubType("automation");
        this.f42452e.setAction_list(new ArrayList());
        this.f42452e.setTrigger_list(new ArrayList());
        this.f42452e.setTask_id((String) null);
        this.f42452e.setTask_mode((String) null);
        this.f42452e.setTask_name((String) null);
        this.f42452e.setTo_time(0);
        this.f42452e.setFrom_time(0);
    }

    public void t() {
        this.f42452e.setTask_mode("all_day");
        this.f42452e.setFrom_time(0);
        this.f42452e.setTo_time(0);
        this.f42452e.setRepeat_time(127);
    }

    public void u() {
        z<AutomationHistoryListBean> g10 = this.f42450c.g();
        SingleLiveEvent2<AutomationHistoryListBean> singleLiveEvent2 = this.f42459l;
        Objects.requireNonNull(singleLiveEvent2);
        g10.doOnNext(new a(singleLiveEvent2)).doOnError(new f(this)).subscribe();
    }

    public List<AutomationHistoryBean> v() {
        return this.f42450c.p();
    }

    public LiveData<AutomationHistoryListBean> w() {
        return this.f42459l;
    }

    public LiveData<AutomationListBean> x() {
        return this.f42456i;
    }

    public void y() {
        z<AutomationListBean> i10 = this.f42450c.i();
        SingleLiveEvent2<AutomationListBean> singleLiveEvent2 = this.f42456i;
        Objects.requireNonNull(singleLiveEvent2);
        i10.doOnNext(new d(singleLiveEvent2)).doOnError(new e(this)).subscribe();
    }

    public List<AutomationTaskBean> z() {
        return this.f42450c.o();
    }
}
