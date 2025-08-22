package com.tplink.tpm5.component.smart.repository;

import androidx.lifecycle.LiveData;
import com.tplink.apps.data.smartaction.model.shortcut.ShortcutActionBean;
import com.tplink.apps.data.smartaction.model.shortcut.ShortcutHistoryBean;
import com.tplink.apps.data.smartaction.model.shortcut.ShortcutHistoryListBean;
import com.tplink.apps.data.smartaction.model.shortcut.ShortcutListBean;
import com.tplink.apps.data.smartaction.model.shortcut.ShortcutSceneBean;
import com.tplink.apps.data.smartaction.model.shortcut.ShortcutSetBean;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.OneClickHistoryBean;
import com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.OneClickSceneBean;
import com.tplink.tpm5.component.smart.smartaction.shortcut.repository.q;
import gm.l;
import io.reactivex.a;
import io.reactivex.z;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import p6.b;

@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010&\u001a\u00020$¢\u0006\u0004\b-\u0010.J\u0016\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u000e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\tH\u0016J\u000e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0004H\u0016J\u000e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\tH\u0016J\u000e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004H\u0016J\u000e\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0016J\u0010\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0002H\u0016J\u0010\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0006H\u0016J\u001e\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u00192\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00020\tH\u0016J\u001e\u0010\u001f\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u00122\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\r0\tH\u0016J\u0016\u0010!\u001a\u00020\u00152\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00190\tH\u0016J\u0016\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u00042\u0006\u0010\u001a\u001a\u00020\u0019H\u0016R\u0014\u0010&\u001a\u00020$8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010%R#\u0010,\u001a\n (*\u0004\u0018\u00010'0'8BX\u0002¢\u0006\f\n\u0004\b\u0018\u0010)\u001a\u0004\b*\u0010+¨\u0006/"}, d2 = {"Lcom/tplink/tpm5/component/smart/repository/TopoIoTShortcutRepository;", "Lp6/b;", "Lcom/tplink/apps/data/smartaction/model/shortcut/ShortcutActionBean;", "bean", "Lio/reactivex/z;", "l", "Lcom/tplink/apps/data/smartaction/model/shortcut/ShortcutSceneBean;", "shortcutBean", "j", "", "h", "Lcom/tplink/apps/data/smartaction/model/shortcut/ShortcutHistoryListBean;", "m", "Lcom/tplink/apps/data/smartaction/model/shortcut/ShortcutHistoryBean;", "g", "Lcom/tplink/apps/data/smartaction/model/shortcut/ShortcutListBean;", "c", "Landroidx/lifecycle/LiveData;", "", "a", "shortcutActionBean", "Lio/reactivex/a;", "f", "sceneBean", "b", "", "sceneId", "actionList", "i", "removeAll", "historyList", "d", "sceneList", "k", "Lcom/tplink/apps/data/smartaction/model/shortcut/ShortcutSetBean;", "e", "Lcom/tplink/libtpnetwork/mesh/context/c;", "Lcom/tplink/libtpnetwork/mesh/context/c;", "networkContext", "Lcom/tplink/tpm5/component/smart/smartaction/shortcut/repository/q;", "kotlin.jvm.PlatformType", "Lkotlin/p;", "v", "()Lcom/tplink/tpm5/component/smart/smartaction/shortcut/repository/q;", "meshShortcutRepository", "<init>", "(Lcom/tplink/libtpnetwork/mesh/context/c;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class TopoIoTShortcutRepository implements b {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final c f79194a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final p f79195b = r.a(new TopoIoTShortcutRepository$meshShortcutRepository$2(this));

    @Inject
    public TopoIoTShortcutRepository(@NotNull c cVar) {
        f0.p(cVar, "networkContext");
        this.f79194a = cVar;
    }

    /* access modifiers changed from: private */
    public static final ShortcutActionBean t(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (ShortcutActionBean) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final ShortcutSceneBean u(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (ShortcutSceneBean) lVar.invoke(obj);
    }

    private final q v() {
        return (q) this.f79195b.getValue();
    }

    /* access modifiers changed from: private */
    public static final ShortcutHistoryListBean w(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (ShortcutHistoryListBean) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final ShortcutListBean x(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (ShortcutListBean) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final ShortcutSetBean y(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (ShortcutSetBean) lVar.invoke(obj);
    }

    @NotNull
    public LiveData<Boolean> a() {
        LiveData<Boolean> A = v().A();
        f0.o(A, "meshShortcutRepository.g…ClickListResultLiveData()");
        return A;
    }

    @NotNull
    public a b(@NotNull ShortcutSceneBean shortcutSceneBean) {
        f0.p(shortcutSceneBean, "sceneBean");
        a T = v().T(m0.c(shortcutSceneBean));
        f0.o(T, "meshShortcutRepository.m…MeshOneClickScenceInfo())");
        return T;
    }

    @NotNull
    public z<ShortcutListBean> c() {
        z<R> map = v().z().map(new j0(TopoIoTShortcutRepository$getShortcutList$1.f79199a));
        f0.o(map, "meshShortcutRepository.g…rtcutListInfo()\n        }");
        return map;
    }

    @NotNull
    public a d(boolean z10, @NotNull List<? extends ShortcutHistoryBean> list) {
        f0.p(list, "historyList");
        a a02 = v().a0(z10, m0.e(list));
        f0.o(a02, "meshShortcutRepository.r…hortcutHistoryListInfo())");
        return a02;
    }

    @NotNull
    public z<ShortcutSetBean> e(@NotNull String str) {
        f0.p(str, "sceneId");
        z<R> map = v().e0(str).map(new i0(TopoIoTShortcutRepository$setShortcutScene$1.f79200a));
        f0.o(map, "meshShortcutRepository.s…ortcutSetInfo()\n        }");
        return map;
    }

    @NotNull
    public a f(@NotNull ShortcutActionBean shortcutActionBean) {
        f0.p(shortcutActionBean, "shortcutActionBean");
        a S = v().S(f.i(shortcutActionBean));
        f0.o(S, "meshShortcutRepository.m…MeshOneClickActionBean())");
        return S;
    }

    @NotNull
    public List<ShortcutHistoryBean> g() {
        List<OneClickHistoryBean> y10 = v().y();
        f0.o(y10, "meshShortcutRepository.getOneClickHistoryList()");
        return m0.l(y10);
    }

    @NotNull
    public List<ShortcutSceneBean> h() {
        List<OneClickSceneBean> w10 = v().w();
        f0.o(w10, "meshShortcutRepository.getOneClickBeanList()");
        return m0.j(w10);
    }

    @NotNull
    public a i(@NotNull String str, @NotNull List<? extends ShortcutActionBean> list) {
        f0.p(str, "sceneId");
        f0.p(list, "actionList");
        a Z = v().Z(str, f.j(list));
        f0.o(Z, "meshShortcutRepository.r…ctionBeanList()\n        )");
        return Z;
    }

    @NotNull
    public z<ShortcutSceneBean> j(@NotNull ShortcutSceneBean shortcutSceneBean) {
        f0.p(shortcutSceneBean, "shortcutBean");
        z<R> map = v().u(m0.c(shortcutSceneBean)).map(new k0(TopoIoTShortcutRepository$addShortcutScene$1.f79197a));
        f0.o(map, "meshShortcutRepository.a…ickScenceInfo()\n        }");
        return map;
    }

    @NotNull
    public a k(@NotNull List<String> list) {
        f0.p(list, "sceneList");
        a b02 = v().b0(list);
        f0.o(b02, "meshShortcutRepository.r…ClickSceneList(sceneList)");
        return b02;
    }

    @NotNull
    public z<ShortcutActionBean> l(@NotNull ShortcutActionBean shortcutActionBean) {
        f0.p(shortcutActionBean, "bean");
        z<R> map = v().t(f.i(shortcutActionBean)).map(new l0(TopoIoTShortcutRepository$addShortcutAction$1.f79196a));
        f0.o(map, "meshShortcutRepository.a…ickActionBean()\n        }");
        return map;
    }

    @NotNull
    public z<ShortcutHistoryListBean> m() {
        z<R> map = v().x().map(new h0(TopoIoTShortcutRepository$getShortcutHistory$1.f79198a));
        f0.o(map, "meshShortcutRepository.g…esultInfo()\n            }");
        return map;
    }
}
