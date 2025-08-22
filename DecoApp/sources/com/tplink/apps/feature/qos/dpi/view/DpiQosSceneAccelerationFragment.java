package com.tplink.apps.feature.qos.dpi.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.x;
import com.tplink.apps.design.c;
import com.tplink.apps.extensions.livedata.SingleLiveEvent2;
import com.tplink.apps.feature.qos.dpi.adapter.DpiQosSceneAccelerationAdapter;
import com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo;
import com.tplink.apps.feature.qos.dpi.c;
import com.tplink.apps.feature.qos.dpi.view.DpiQosInitContainerFragment;
import com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosAppViewModel;
import com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosModifyViewModel;
import com.tplink.design.list.TPListSectionView;
import com.tplink.design.util.accessibility.g;
import gm.a;
import gm.l;
import java.util.ArrayList;
import java.util.List;
import k8.p;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;
import x2.b;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b%\u0010&J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0005H\u0002J\u0010\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0002J\u000e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002J$\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0014J\u0012\u0010\u0015\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0014R\u001b\u0010\u001b\u001a\u00020\u00168BX\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001b\u0010 \u001a\u00020\u001c8BX\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001e\u0010\u001fR\u0018\u0010$\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006'"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/view/DpiQosSceneAccelerationFragment;", "Lcom/tplink/apps/feature/qos/dpi/view/DpiQosBaseFragment;", "Lk8/p;", "", "sceneNum", "Lkotlin/d1;", "Y1", "Q1", "", "id", "U1", "", "Lcom/tplink/apps/feature/qos/dpi/bean/SceneModeAdapterInfo;", "O1", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "L1", "l1", "Lcom/tplink/apps/feature/qos/dpi/viewmodel/DpiQosAppViewModel;", "o", "Lkotlin/p;", "M1", "()Lcom/tplink/apps/feature/qos/dpi/viewmodel/DpiQosAppViewModel;", "mAppViewModel", "Lcom/tplink/apps/feature/qos/dpi/viewmodel/DpiQosModifyViewModel;", "p", "N1", "()Lcom/tplink/apps/feature/qos/dpi/viewmodel/DpiQosModifyViewModel;", "mModifyViewModel", "Lcom/tplink/apps/feature/qos/dpi/adapter/DpiQosSceneAccelerationAdapter;", "q", "Lcom/tplink/apps/feature/qos/dpi/adapter/DpiQosSceneAccelerationAdapter;", "mSceneAdapter", "<init>", "()V", "dpi_release"}, k = 1, mv = {1, 7, 1})
public final class DpiQosSceneAccelerationFragment extends DpiQosBaseFragment<p> {

    /* renamed from: r  reason: collision with root package name */
    private static c f38497r;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final kotlin.p f38498o = FragmentViewModelLazyKt.h(this, n0.d(DpiQosAppViewModel.class), new DpiQosSceneAccelerationFragment$special$$inlined$activityViewModels$default$1(this), new DpiQosSceneAccelerationFragment$special$$inlined$activityViewModels$default$2((a) null, this), new DpiQosSceneAccelerationFragment$special$$inlined$activityViewModels$default$3(this));
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private final kotlin.p f38499p = FragmentViewModelLazyKt.h(this, n0.d(DpiQosModifyViewModel.class), new DpiQosSceneAccelerationFragment$special$$inlined$activityViewModels$default$4(this), new DpiQosSceneAccelerationFragment$special$$inlined$activityViewModels$default$5((a) null, this), new DpiQosSceneAccelerationFragment$special$$inlined$activityViewModels$default$6(this));
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: q  reason: collision with root package name */
    public DpiQosSceneAccelerationAdapter f38500q;

    private final DpiQosAppViewModel M1() {
        return (DpiQosAppViewModel) this.f38498o.getValue();
    }

    private final DpiQosModifyViewModel N1() {
        return (DpiQosModifyViewModel) this.f38499p.getValue();
    }

    /* access modifiers changed from: private */
    public final List<SceneModeAdapterInfo> O1() {
        String str;
        String str2;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object next : t1().e0()) {
            if (f0.g(((com.tplink.apps.data.qos.dpi.model.c) next).A(), Boolean.TRUE)) {
                arrayList2.add(next);
            }
        }
        for (com.tplink.apps.data.qos.dpi.model.c cVar : CollectionsKt___CollectionsKt.l5(arrayList2)) {
            List<String> v10 = cVar.v();
            List<String> u10 = cVar.u();
            String x10 = cVar.x();
            String str3 = x10 == null ? "" : x10;
            String y10 = cVar.y();
            String w10 = cVar.w();
            if (f0.g(cVar.y(), "custom")) {
                str2 = cVar.getName();
                if (str2 == null) {
                    str = "";
                    Boolean A = cVar.A();
                    Boolean bool = Boolean.TRUE;
                    boolean g10 = f0.g(A, bool);
                    boolean g11 = f0.g(cVar.D(), bool);
                    boolean g12 = f0.g(cVar.C(), bool);
                    int E = M1().E(cVar);
                    SceneModeAdapterInfo sceneModeAdapterInfo = r3;
                    SceneModeAdapterInfo sceneModeAdapterInfo2 = new SceneModeAdapterInfo(str3, y10, w10, str, g10, g11, g12, E, v10, u10, M1().H(v10, u10), (String) null, 2048, (u) null);
                    arrayList.add(sceneModeAdapterInfo);
                }
            } else {
                str2 = getString(com.tplink.apps.feature.qos.dpi.bean.a.c(cVar.y()));
                f0.o(str2, "getString(sceneInfo.mode.getDefaultSceneName())");
            }
            str = str2;
            Boolean A2 = cVar.A();
            Boolean bool2 = Boolean.TRUE;
            boolean g102 = f0.g(A2, bool2);
            boolean g112 = f0.g(cVar.D(), bool2);
            boolean g122 = f0.g(cVar.C(), bool2);
            int E2 = M1().E(cVar);
            SceneModeAdapterInfo sceneModeAdapterInfo3 = sceneModeAdapterInfo2;
            SceneModeAdapterInfo sceneModeAdapterInfo22 = new SceneModeAdapterInfo(str3, y10, w10, str, g102, g112, g122, E2, v10, u10, M1().H(v10, u10), (String) null, 2048, (u) null);
            arrayList.add(sceneModeAdapterInfo3);
        }
        y.n0(arrayList, new o1(DpiQosSceneAccelerationFragment$getSceneList$2.f38501a));
        return arrayList;
    }

    /* access modifiers changed from: private */
    public static final int P1(gm.p pVar, Object obj, Object obj2) {
        f0.p(pVar, "$tmp0");
        return ((Number) pVar.invoke(obj, obj2)).intValue();
    }

    /* access modifiers changed from: private */
    public final void Q1() {
        List<SceneModeAdapterInfo> O1 = O1();
        Y1(O1.size());
        this.f38500q = new DpiQosSceneAccelerationAdapter(O1);
        ((p) N0()).f48580b.setAdapter(this.f38500q);
        DpiQosSceneAccelerationAdapter dpiQosSceneAccelerationAdapter = this.f38500q;
        if (dpiQosSceneAccelerationAdapter != null) {
            dpiQosSceneAccelerationAdapter.i(new l1(this));
        }
        DpiQosSceneAccelerationAdapter dpiQosSceneAccelerationAdapter2 = this.f38500q;
        if (dpiQosSceneAccelerationAdapter2 != null) {
            dpiQosSceneAccelerationAdapter2.g(new m1(this));
        }
        DpiQosSceneAccelerationAdapter dpiQosSceneAccelerationAdapter3 = this.f38500q;
        if (dpiQosSceneAccelerationAdapter3 != null) {
            dpiQosSceneAccelerationAdapter3.h(new n1(this));
        }
    }

    /* access modifiers changed from: private */
    public static final boolean R1(DpiQosSceneAccelerationFragment dpiQosSceneAccelerationFragment, View view) {
        f0.p(dpiQosSceneAccelerationFragment, "this$0");
        Object tag = view.getTag();
        f0.n(tag, "null cannot be cast to non-null type com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo");
        SceneModeAdapterInfo sceneModeAdapterInfo = (SceneModeAdapterInfo) tag;
        if (!f0.g(sceneModeAdapterInfo.getSceneMode(), "custom")) {
            return true;
        }
        dpiQosSceneAccelerationFragment.U1(sceneModeAdapterInfo.getId());
        return true;
    }

    /* access modifiers changed from: private */
    public static final void S1(DpiQosSceneAccelerationFragment dpiQosSceneAccelerationFragment, View view) {
        if (f38497r == null) {
            f38497r = new c();
        }
        if (!f38497r.b(d.b("com/tplink/apps/feature/qos/dpi/view/DpiQosSceneAccelerationFragment", "initView$lambda$4", new Object[]{view}))) {
            f0.p(dpiQosSceneAccelerationFragment, "this$0");
            if (view.getTag() == null) {
                dpiQosSceneAccelerationFragment.N1().z((SceneModeAdapterInfo) null);
                DpiQosInitContainerFragment b10 = DpiQosInitContainerFragment.a.b(DpiQosInitContainerFragment.E3, c.f.nav_scene_setting_graph, false, 2, (Object) null);
                FragmentManager childFragmentManager = dpiQosSceneAccelerationFragment.getChildFragmentManager();
                f0.o(childFragmentManager, "childFragmentManager");
                b10.show(childFragmentManager, DpiQosInitContainerFragment.class.getSimpleName());
                return;
            }
            Object tag = view.getTag();
            f0.n(tag, "null cannot be cast to non-null type com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo");
            SceneModeAdapterInfo sceneModeAdapterInfo = (SceneModeAdapterInfo) tag;
            dpiQosSceneAccelerationFragment.N1().z(sceneModeAdapterInfo);
            if (f0.g(sceneModeAdapterInfo.getSceneMode(), "custom")) {
                l8.a.b(dpiQosSceneAccelerationFragment, c.C0337c.fragment_scene_acceleration, c.C0337c.action_fragmentSceneAcceleration_to_fragmentCustomSceneInfo, (Bundle) null, 4, (Object) null);
                return;
            }
            l8.a.b(dpiQosSceneAccelerationFragment, c.C0337c.fragment_scene_acceleration, c.C0337c.action_fragmentSceneAcceleration_to_fragmentDefaultSceneInfo, (Bundle) null, 4, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public static final void T1(DpiQosSceneAccelerationFragment dpiQosSceneAccelerationFragment, View view) {
        if (f38497r == null) {
            f38497r = new sb.c();
        }
        if (!f38497r.b(d.b("com/tplink/apps/feature/qos/dpi/view/DpiQosSceneAccelerationFragment", "initView$lambda$5", new Object[]{view}))) {
            f0.p(dpiQosSceneAccelerationFragment, "this$0");
            dpiQosSceneAccelerationFragment.N1().z((SceneModeAdapterInfo) null);
            DpiQosInitContainerFragment b10 = DpiQosInitContainerFragment.a.b(DpiQosInitContainerFragment.E3, c.f.nav_qos_scene_init_graph, false, 2, (Object) null);
            FragmentManager childFragmentManager = dpiQosSceneAccelerationFragment.getChildFragmentManager();
            f0.o(childFragmentManager, "childFragmentManager");
            b10.show(childFragmentManager, DpiQosInitContainerFragment.class.getSimpleName());
        }
    }

    private final void U1(String str) {
        new b(requireContext(), c.l.ThemeOverlay_MP_Dialog_Error_Negative).J(c.g.qos_scene_delete_alert_title).r(c.k.common_delete, new s1(this, str)).B(c.k.common_cancel, (DialogInterface.OnClickListener) null).O();
    }

    /* access modifiers changed from: private */
    public static final void V1(DpiQosSceneAccelerationFragment dpiQosSceneAccelerationFragment, String str, DialogInterface dialogInterface, int i10) {
        f0.p(dpiQosSceneAccelerationFragment, "this$0");
        f0.p(str, "$id");
        dpiQosSceneAccelerationFragment.t1().F(str);
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public static final void W1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void X1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final void Y1(int i10) {
        if (i10 == 1) {
            ((p) N0()).f48581c.getTitle().setText(getString(c.g.qos_scene_count));
            return;
        }
        ((p) N0()).f48581c.getTitle().setText(getString(c.g.qos_scenes_count, String.valueOf(i10)));
    }

    /* access modifiers changed from: private */
    public static final void y1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: L1 */
    public p q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        p d10 = p.d(layoutInflater, viewGroup, false);
        f0.o(d10, "inflate(inflater, container, false)");
        d10.f48582d.f22378b.setTitle(c.g.qos_scenes);
        j1(d10.f48582d.f22378b);
        return d10;
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        TPListSectionView tPListSectionView = ((p) N0()).f48581c;
        f0.o(tPListSectionView, "viewBinding.sceneSubtitle");
        g.g(tPListSectionView).t();
        t1().l().j(getViewLifecycleOwner(), new p1(new DpiQosSceneAccelerationFragment$subscribeViewModel$1(this)));
        SingleLiveEvent2<Boolean> W = t1().W();
        x viewLifecycleOwner = getViewLifecycleOwner();
        f0.o(viewLifecycleOwner, "viewLifecycleOwner");
        W.j(viewLifecycleOwner, new q1(new DpiQosSceneAccelerationFragment$subscribeViewModel$2(this)));
        t1().m().j(getViewLifecycleOwner(), new r1(new DpiQosSceneAccelerationFragment$subscribeViewModel$3(this)));
        Q1();
    }
}
