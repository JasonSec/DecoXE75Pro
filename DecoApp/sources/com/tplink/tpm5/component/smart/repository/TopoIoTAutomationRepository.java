package com.tplink.tpm5.component.smart.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.r0;
import com.tplink.apps.data.smartaction.model.automation.AutomationHistoryBean;
import com.tplink.apps.data.smartaction.model.automation.AutomationHistoryListBean;
import com.tplink.apps.data.smartaction.model.automation.AutomationListBean;
import com.tplink.apps.data.smartaction.model.automation.AutomationTaskBean;
import com.tplink.apps.data.smartaction.model.automation.AutomationTriggerBean;
import com.tplink.apps.data.smartaction.model.shortcut.ShortcutActionBean;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.smart.smartaction.automation.repository.r;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gm.l;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import p6.a;

@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010*\u001a\u00020(¢\u0006\u0004\b1\u00102J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016J\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00072\u0006\u0010\u0003\u001a\u00020\tH\u0016J\b\u0010\f\u001a\u00020\u000bH\u0016J\u000e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u0007H\u0016J\u000e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0016J\u001a\u0010\u0014\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u000f0\u00130\u0012H\u0016J\u000e\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0007H\u0016J\u000e\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u000fH\u0016J\b\u0010\u0018\u001a\u00020\u000bH\u0016J\u0010\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0002H\u0016J\u0010\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0006H\u0016J\u0010\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\tH\u0016J\u001e\u0010 \u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001d2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000fH\u0016J\u001e\u0010$\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020!2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0016J\u0016\u0010&\u001a\u00020\u00042\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00060\u000fH\u0016J\u001e\u0010'\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001d2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\t0\u000fH\u0016R\u0014\u0010*\u001a\u00020(8\u0002X\u0004¢\u0006\u0006\n\u0004\b\f\u0010)R#\u00100\u001a\n ,*\u0004\u0018\u00010+0+8BX\u0002¢\u0006\f\n\u0004\b\u0018\u0010-\u001a\u0004\b.\u0010/¨\u00063"}, d2 = {"Lcom/tplink/tpm5/component/smart/repository/TopoIoTAutomationRepository;", "Lp6/a;", "Lcom/tplink/apps/data/smartaction/model/shortcut/ShortcutActionBean;", "bean", "Lio/reactivex/a;", "l", "Lcom/tplink/apps/data/smartaction/model/automation/AutomationTaskBean;", "Lio/reactivex/z;", "n", "Lcom/tplink/apps/data/smartaction/model/automation/AutomationTriggerBean;", "q", "", "a", "Lcom/tplink/apps/data/smartaction/model/automation/AutomationHistoryListBean;", "g", "", "Lcom/tplink/apps/data/smartaction/model/automation/AutomationHistoryBean;", "p", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/apps/extensions/resource/k;", "e", "Lcom/tplink/apps/data/smartaction/model/automation/AutomationListBean;", "i", "o", "b", "actionBean", "m", "h", "c", "", "taskId", "actionList", "f", "", "removeAll", "historyList", "j", "list", "k", "d", "Lcom/tplink/libtpnetwork/mesh/context/c;", "Lcom/tplink/libtpnetwork/mesh/context/c;", "networkContext", "Lcom/tplink/tpm5/component/smart/smartaction/automation/repository/r;", "kotlin.jvm.PlatformType", "Lkotlin/p;", "C", "()Lcom/tplink/tpm5/component/smart/smartaction/automation/repository/r;", "meshAutomationRepository", "<init>", "(Lcom/tplink/libtpnetwork/mesh/context/c;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class TopoIoTAutomationRepository implements a {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final c f79163a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final p f79164b = r.a(new TopoIoTAutomationRepository$meshAutomationRepository$2(this));

    @Inject
    public TopoIoTAutomationRepository(@NotNull c cVar) {
        f0.p(cVar, "networkContext");
        this.f79163a = cVar;
    }

    /* access modifiers changed from: private */
    public static final k A(k kVar) {
        Object obj;
        if (!kVar.j()) {
            return k.f29754e.b(null, kVar.d());
        }
        k.a aVar = k.f29754e;
        List list = (List) kVar.c();
        if (list == null || (obj = f.u(list)) == null) {
            obj = new ArrayList();
        }
        return aVar.g(obj);
    }

    /* access modifiers changed from: private */
    public static final AutomationListBean B(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (AutomationListBean) lVar.invoke(obj);
    }

    private final r C() {
        return (r) this.f79164b.getValue();
    }

    /* access modifiers changed from: private */
    public static final AutomationTaskBean x(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (AutomationTaskBean) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final AutomationTriggerBean y(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (AutomationTriggerBean) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final AutomationHistoryListBean z(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (AutomationHistoryListBean) lVar.invoke(obj);
    }

    public int a() {
        return C().y();
    }

    public int b() {
        return C().E();
    }

    @NotNull
    public io.reactivex.a c(@NotNull AutomationTriggerBean automationTriggerBean) {
        f0.p(automationTriggerBean, "bean");
        io.reactivex.a Z = C().Z(f.g(automationTriggerBean));
        f0.o(Z, "meshAutomationRepository…hAutomationTriggerInfo())");
        return Z;
    }

    @NotNull
    public io.reactivex.a d(@NotNull String str, @NotNull List<? extends AutomationTriggerBean> list) {
        f0.p(str, "taskId");
        f0.p(list, "list");
        io.reactivex.a k02 = C().k0(str, f.h(list));
        f0.o(k02, "meshAutomationRepository…omationTriggerListInfo())");
        return k02;
    }

    @NotNull
    public LiveData<k<List<AutomationTaskBean>>> e() {
        LiveData<k<List<AutomationTaskBean>>> b10 = r0.b(C().B(), new d());
        f0.o(b10, "map(\n            meshAut…         }\n            })");
        return b10;
    }

    @NotNull
    public io.reactivex.a f(@NotNull String str, @NotNull List<? extends ShortcutActionBean> list) {
        f0.p(str, "taskId");
        f0.p(list, "actionList");
        io.reactivex.a h02 = C().h0(str, f.j(list));
        f0.o(h02, "meshAutomationRepository…OneClickActionBeanList())");
        return h02;
    }

    @NotNull
    public z<AutomationHistoryListBean> g() {
        z<R> map = C().z().map(new b(TopoIoTAutomationRepository$getAutomationHistory$1.f79167a));
        f0.o(map, "meshAutomationRepository…onHistoryInfo()\n        }");
        return map;
    }

    @NotNull
    public io.reactivex.a h(@NotNull AutomationTaskBean automationTaskBean) {
        f0.p(automationTaskBean, "bean");
        io.reactivex.a X = C().X(f.e(automationTaskBean));
        f0.o(X, "meshAutomationRepository…MeshAutomationTaskInfo())");
        return X;
    }

    @NotNull
    public z<AutomationListBean> i() {
        z<R> map = C().C().map(new a(TopoIoTAutomationRepository$getAutomationTask$1.f79168a));
        f0.o(map, "meshAutomationRepository…ationListBean()\n        }");
        return map;
    }

    @NotNull
    public io.reactivex.a j(boolean z10, @NotNull List<? extends AutomationHistoryBean> list) {
        f0.p(list, "historyList");
        io.reactivex.a i02 = C().i0(z10, f.b(list));
        f0.o(i02, "meshAutomationRepository…omationHistoryListInfo())");
        return i02;
    }

    @NotNull
    public io.reactivex.a k(@NotNull List<? extends AutomationTaskBean> list) {
        f0.p(list, "list");
        io.reactivex.a j02 = C().j0(f.f(list));
        f0.o(j02, "meshAutomationRepository…AutomationTaskInfoList())");
        return j02;
    }

    @NotNull
    public io.reactivex.a l(@NotNull ShortcutActionBean shortcutActionBean) {
        f0.p(shortcutActionBean, "bean");
        io.reactivex.a ignoreElements = C().u(f.i(shortcutActionBean)).ignoreElements();
        f0.o(ignoreElements, "meshAutomationRepository…nBean()).ignoreElements()");
        return ignoreElements;
    }

    @NotNull
    public io.reactivex.a m(@NotNull ShortcutActionBean shortcutActionBean) {
        f0.p(shortcutActionBean, "actionBean");
        io.reactivex.a W = C().W(f.i(shortcutActionBean));
        f0.o(W, "meshAutomationRepository…MeshOneClickActionBean())");
        return W;
    }

    @NotNull
    public z<AutomationTaskBean> n(@NotNull AutomationTaskBean automationTaskBean) {
        f0.p(automationTaskBean, "bean");
        z<R> map = C().v(f.e(automationTaskBean)).map(new e(TopoIoTAutomationRepository$addAutomationTask$1.f79165a));
        f0.o(map, "meshAutomationRepository…nTaskInfo()\n            }");
        return map;
    }

    @NotNull
    public List<AutomationTaskBean> o() {
        return f.u(C().D());
    }

    @NotNull
    public List<AutomationHistoryBean> p() {
        ArrayList arrayList = new ArrayList();
        for (com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.AutomationHistoryBean next : C().A()) {
            for (com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.AutomationTaskBean next2 : C().D()) {
                if (f0.g(next2.getTask_id(), next.getTask_id())) {
                    f0.o(next2, "automationBean");
                    if (!ExtensionsKt.d(next2)) {
                        arrayList.add(next.clone());
                    }
                }
            }
        }
        return f.p(arrayList);
    }

    @NotNull
    public z<AutomationTriggerBean> q(@NotNull AutomationTriggerBean automationTriggerBean) {
        f0.p(automationTriggerBean, "bean");
        z<R> map = C().w(f.g(automationTriggerBean)).map(new c(TopoIoTAutomationRepository$addAutomationTrigger$1.f79166a));
        f0.o(map, "meshAutomationRepository…onTriggerInfo()\n        }");
        return map;
    }
}
